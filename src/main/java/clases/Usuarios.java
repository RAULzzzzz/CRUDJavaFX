/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.sql.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import modelo.Estudiante; // Asegúrate de tener esta clase con getters/setters

public class Usuarios {

    public void mostrarSexoCombo(ComboBox<String> cbsexo) {
    Conexion conn = new Conexion();
    Connection conexion = conn.estableceConexion();

    cbsexo.getItems().clear();  // Limpiar lista
    cbsexo.setPromptText("Seleccione sexo");  // Texto guía

    String query = "SELECT * FROM sexo";

    try {
        Statement stmt = conexion.createStatement();
        ResultSet rs = stmt.executeQuery(query);

        while (rs.next()) {
            String sexo = rs.getString("sexo");
            int idSexo = rs.getInt("id");

            cbsexo.getItems().add(sexo);
            cbsexo.getProperties().put(sexo, idSexo);
        }

    } catch (SQLException e) {
        showAlert("Error", "Error al cargar sexos: " + e.getMessage());
    } finally {
        conn.cerrarConexion();
    }
}


    public void insertarEstudiante(String nombre, String apellidos, int fkSexo) {
        Conexion conn = new Conexion();
        Connection conexion = conn.estableceConexion();

        String sql = "INSERT INTO usuarios (nombre, apellidos, fksexo) VALUES (?, ?, ?)";

        try {
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.setString(2, apellidos);
            stmt.setInt(3, fkSexo);
            stmt.executeUpdate();
            showAlert("Éxito", "Estudiante registrado correctamente.");
        } catch (SQLException e) {
            showAlert("Error", "No se pudo registrar el estudiante: " + e.getMessage());
        } finally {
            conn.cerrarConexion();
        }
    }

    public ObservableList<Estudiante> obtenerEstudiantes() {
        ObservableList<Estudiante> lista = FXCollections.observableArrayList();
        Conexion conn = new Conexion();
        Connection conexion = conn.estableceConexion();

        String sql = "SELECT * FROM usuarios";

        try {
            Statement stmt = conexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Estudiante est = new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellidos"),
                    rs.getInt("fksexo")
                );
                lista.add(est);
            }

        } catch (SQLException e) {
            showAlert("Error", "No se pudieron obtener los estudiantes: " + e.getMessage());
        } finally {
            conn.cerrarConexion();
        }

        return lista;
    }

    public void editarEstudiante(int id, String nombre, String apellidos, int fkSexo) {
        Conexion conn = new Conexion();
        Connection conexion = conn.estableceConexion();

        String sql = "UPDATE usuarios SET nombre=?, apellidos=?, fksexo=? WHERE id=?";

        try {
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setString(1, nombre);
            stmt.setString(2, apellidos);
            stmt.setInt(3, fkSexo);
            stmt.setInt(4, id);
            stmt.executeUpdate();
            showAlert("Éxito", "Estudiante actualizado correctamente.");
        } catch (SQLException e) {
            showAlert("Error", "No se pudo actualizar: " + e.getMessage());
        } finally {
            conn.cerrarConexion();
        }
    }

    public void eliminarEstudiante(int id) {
        Conexion conn = new Conexion();
        Connection conexion = conn.estableceConexion();

        String sql = "DELETE FROM usuarios WHERE id=?";

        try {
            PreparedStatement stmt = conexion.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            showAlert("Éxito", "Estudiante eliminado correctamente.");
        } catch (SQLException e) {
            showAlert("Error", "No se pudo eliminar: " + e.getMessage());
        } finally {
            conn.cerrarConexion();
        }
    }

    private void showAlert(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}



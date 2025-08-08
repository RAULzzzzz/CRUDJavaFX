/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javafx.scene.control.Alert;

public class Conexion {
    private Connection conexion;

    public Connection estableceConexion() {
        try {
            String url = "jdbc:mysql://localhost:3306/bdusuarios?useSSL=false&serverTimezone=UTC";
            String usuario = "root";
            String contraseña = "123456";

            conexion = DriverManager.getConnection(url, usuario, contraseña);
        } catch (SQLException e) {
            mostrarError("Error de conexión: " + e.getMessage());
        }
        return conexion;
    }

    public void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            mostrarError("Error al cerrar conexión: " + e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error de Base de Datos");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

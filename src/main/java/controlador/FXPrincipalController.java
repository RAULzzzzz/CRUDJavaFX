package controlador;

import clases.Conexion;
import clases.Usuarios;
import modelo.Estudiante;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.beans.property.ReadOnlyStringWrapper;

public class FXPrincipalController implements Initializable {

    @FXML private ComboBox<String> cbsexo;
    @FXML private TextField txtId, txtNombre, txtApellidos;
    @FXML private Button btnAgregar, btnEditar, btnEliminar, btnConsultar;
    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, Integer> colId;
    @FXML private TableColumn<Estudiante, String> colNombre;
    @FXML private TableColumn<Estudiante, String> colApellidos;
    @FXML private TableColumn<Estudiante, String> colSexo;
    @FXML private Circle circleEstado;
    @FXML private Label lblEstado;

    Usuarios usuarios = new Usuarios();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        verificarConexionBD();
        usuarios.mostrarSexoCombo(cbsexo);
        configurarColumnasTabla();
        consultarEstudiantes();

        tablaEstudiantes.setOnMouseClicked(event -> {
            Estudiante seleccionado = tablaEstudiantes.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                txtId.setText(String.valueOf(seleccionado.getId()));
                txtNombre.setText(seleccionado.getNombre());
                txtApellidos.setText(seleccionado.getApellidos());

                // Seleccionar texto del sexo correspondiente
                for (String item : cbsexo.getItems()) {
                    if (cbsexo.getProperties().containsKey(item) &&
                        (int) cbsexo.getProperties().get(item) == seleccionado.getFkSexo()) {
                        cbsexo.setValue(item);
                        break;
                    }
                }
            }
        });
    }

    private void verificarConexionBD() {
        Conexion conexion = new Conexion();
        try {
            if (conexion.estableceConexion() != null) {
                circleEstado.setFill(Color.GREEN);
                lblEstado.setText("Conectado");
            } else {
                circleEstado.setFill(Color.RED);
                lblEstado.setText("Desconectado");
            }
            conexion.cerrarConexion();
        } catch (Exception e) {
            circleEstado.setFill(Color.RED);
            lblEstado.setText("Desconectado");
        }
    }

    private void configurarColumnasTabla() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));

        // Mostrar texto de sexo en lugar de número
        colSexo.setCellValueFactory(cellData -> {
            int fkSexo = cellData.getValue().getFkSexo();
           String textoSexo;
switch (fkSexo) {
    case 1:
        textoSexo = "Masculino";
        break;
    case 2:
        textoSexo = "Femenino";
        break;
    default:
        textoSexo = "Otro";
        break;
}

            return new ReadOnlyStringWrapper(textoSexo);
        });
    }

    @FXML
    private void agregarEstudiante() {
        String nombre = txtNombre.getText();
        String apellidos = txtApellidos.getText();
        String sexo = cbsexo.getValue();

        if (nombre.isEmpty() || apellidos.isEmpty() || sexo == null || sexo.equals("Seleccione sexo")) {
            mostrarAlerta("Completa todos los campos.");
            return;
        }

        int fkSexo = (int) cbsexo.getProperties().get(sexo);
        usuarios.insertarEstudiante(nombre, apellidos, fkSexo);
        consultarEstudiantes();
        limpiarCampos();
    }

    @FXML
    private void editarEstudiante() {
        if (txtId.getText().isEmpty()) {
            mostrarAlerta("Selecciona un estudiante para editar.");
            return;
        }

        int id = Integer.parseInt(txtId.getText());
        String nombre = txtNombre.getText();
        String apellidos = txtApellidos.getText();
        String sexo = cbsexo.getValue();

        if (nombre.isEmpty() || apellidos.isEmpty() || sexo == null || sexo.equals("Seleccione sexo")) {
            mostrarAlerta("Completa todos los campos.");
            return;
        }

        int fkSexo = (int) cbsexo.getProperties().get(sexo);
        usuarios.editarEstudiante(id, nombre, apellidos, fkSexo);
        consultarEstudiantes();
        limpiarCampos();
    }

    @FXML
    private void eliminarEstudiante() {
        if (txtId.getText().isEmpty()) {
            mostrarAlerta("Selecciona un estudiante para eliminar.");
            return;
        }

        int id = Integer.parseInt(txtId.getText());
        usuarios.eliminarEstudiante(id);
        consultarEstudiantes();
        limpiarCampos();
    }

    @FXML
    private void consultarEstudiantes() {
        ObservableList<Estudiante> lista = usuarios.obtenerEstudiantes();
        tablaEstudiantes.setItems(lista);
    }

    @FXML
    private void limpiarCampos() {
        txtId.clear();
        txtNombre.clear();
        txtApellidos.clear();
        cbsexo.getSelectionModel().selectFirst();
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}

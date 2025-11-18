package org.example.controller;

import javafx.stage.FileChooser;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.Main;
import org.example.model.Administrador;
import org.example.model.Entrenador;
import org.example.model.Gimnasio;
import org.example.model.Persona;
import org.example.model.Clase;

public class AdministradorController {

    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellidos;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtEspecialidad;
    @FXML private TextArea txtOut;
    @FXML private TextField txtIdClase;
    @FXML private TextField txtHoraInicio;
    @FXML private TextField txtHoraFin;
    @FXML private TextField txtCupo;
    @FXML private TextField txtIdEntrenadorClase;

    private Administrador administrador;
    private Gimnasio gimnasio;

    @FXML
    public void initialize() {
        gimnasio = Main.getGimnasio();

        administrador = new Administrador("A1", "Admin", "General", "0000", "admin@uq.com", gimnasio);
    }

    @FXML
    private void onRegistrarEntrenador() {

        String id = txtId.getText();
        String nombre = txtNombre.getText();
        String apellidos = txtApellidos.getText();
        String telefono = txtTelefono.getText();
        String correo = txtCorreo.getText();
        String especialidad = txtEspecialidad.getText();

        if (id.isEmpty() || nombre.isEmpty() || apellidos.isEmpty() || telefono.isEmpty() || correo.isEmpty() || especialidad.isEmpty()) {
            txtOut.setText("Error: complete todos los campos.");
            return;
        }

        for (Persona p : gimnasio.getListPersonas()) {
            if (p.getId().equals(id)) {
                txtOut.setText("Error: el ID ya existe.");
                return;
            }
        }

        if (!correo.contains("@") || !correo.contains(".")) {
            txtOut.setText("Error: correo inválido.");
            return;
        }

        Entrenador e = new Entrenador(id, nombre, apellidos, telefono, correo, especialidad);

        administrador.registrarEntrenador(e);

        txtOut.setText("Entrenador registrado.");

        limpiar();
    }

    @FXML
    private void onListarEntrenadores() {
        StringBuilder sb = new StringBuilder("Entrenadores:\n");

        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Entrenador) {
                sb.append(p.getNombre()).append(" ").append(p.getApellidos()).append("\n");
            }
        }

        txtOut.setText(sb.toString());
    }


    @FXML
    private void onEliminarEntrenador() {
        String id = txtId.getText();

        if (id.isEmpty()) {
            txtOut.setText("Error: debe ingresar el ID del entrenador a eliminar.");
            return;
        }

        Entrenador entrenador = null;
        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Entrenador && p.getId().equals(id)) {
                entrenador = (Entrenador) p;
                break;
            }
        }

        if (entrenador == null) {
            txtOut.setText("No existe un entrenador con ese ID.");
            return;
        }

        administrador.eliminarEntrenador(entrenador);

        txtOut.setText("Entrenador eliminado correctamente.");
    }


    @FXML
    private void onCrearClase() {

        String idClase = txtIdClase.getText();
        String horaInicio = txtHoraInicio.getText();
        String horaFin = txtHoraFin.getText();
        String cupoStr = txtCupo.getText();
        String idEntrenador = txtIdEntrenadorClase.getText();

        if (idClase.isEmpty() || horaInicio.isEmpty() || horaFin.isEmpty()
                || cupoStr.isEmpty() || idEntrenador.isEmpty()) {
            txtOut.setText("Error: complete todos los campos de la clase.");
            return;
        }

        int cupo;
        try {
            cupo = Integer.parseInt(cupoStr);
        } catch (NumberFormatException e) {
            txtOut.setText("Error: el cupo debe ser un número.");
            return;
        }

        Entrenador entrenador = null;
        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Entrenador && p.getId().equals(idEntrenador)) {
                entrenador = (Entrenador) p;
                break;
            }
        }

        if (entrenador == null) {
            txtOut.setText("Error: no se encontró un entrenador con ese ID.");
            return;
        }

        Clase clase = new Clase(cupo, horaFin, horaInicio, idClase, entrenador);
        administrador.crearClase(clase);

        txtOut.setText("Clase creada correctamente.");
    }

    @FXML
    private void onBack(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("menu.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            txtOut.setText("Error al volver al menú.");
        }
    }

    @FXML
    private void onListarClases() {
        StringBuilder sb = new StringBuilder("Clases registradas:\n");

        for (Clase c : gimnasio.getListClases()) {
            sb.append("ID: ").append(c.getId())
                    .append(" | Entrenador: ").append(c.getTheEntrenador().getNombre())
                    .append("\n");
        }

        txtOut.setText(sb.toString());
    }

    @FXML
    private void onReporteUsuariosActivos() {
        String contenido = administrador.generarReporteUsuariosActivos();
        txtOut.setText(contenido);   // mostrar en pantalla
        guardarComoTxt(contenido, "reporte_usuarios_activos");
    }

    @FXML
    private void onReporteClases() {
        String contenido = administrador.generarReporteClases();
        txtOut.setText(contenido);
        guardarComoTxt(contenido, "reporte_clases");
    }

    @FXML
    private void onReporteMembresias() {
        String contenido = administrador.generarReporteMembresiasPorVencer();
        txtOut.setText(contenido);
        guardarComoTxt(contenido, "reporte_membresias");
    }

    private void guardarComoTxt(String contenido, String nombreSugerido) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Guardar reporte");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Archivo de texto (*.txt)", "*.txt")
        );
        fileChooser.setInitialFileName(nombreSugerido + ".txt");

        Stage stage = (Stage) txtOut.getScene().getWindow();

        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(contenido);
                txtOut.setText("Reporte guardado en:\n" + file.getAbsolutePath());
            } catch (IOException e) {
                txtOut.setText("Error al guardar el archivo.");
            }
        }
    }

    private void limpiar() {
        txtId.clear();
        txtNombre.clear();
        txtApellidos.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        txtEspecialidad.clear();
    }
}
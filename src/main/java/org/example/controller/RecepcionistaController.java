package org.example.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.Main;
import org.example.model.*;

public class RecepcionistaController {

    @FXML private TextField txtId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellidos;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;
    @FXML private TextField txtEdad;
    @FXML private ComboBox<TipoUsuario> cmbTipoUsuario;
    @FXML private TextField txtIdUsuarioMembresia;
    @FXML private TextField txtCosto;
    @FXML private ComboBox<TipoMembresia> cmbTipoMembresia;
    @FXML private ComboBox<CategoriaMembresia> cmbCategoriaMembresia;
    @FXML private TextField txtFechaInicio;
    @FXML private TextField txtFechaVencimiento;
    @FXML private TextField txtIdUsuarioClase;
    @FXML private TextField txtIdClase;
    @FXML private TextArea txtOut;

    private Gimnasio gimnasio;
    private Recepcionista recepcionista;

    @FXML
    public void initialize() {
        gimnasio = Main.getGimnasio();

        recepcionista = new Recepcionista("R1", "Ana", "Pérez", "0000", "recep@uq.com", gimnasio);

        cmbTipoUsuario.getItems().addAll(TipoUsuario.values());
        cmbTipoMembresia.getItems().addAll(TipoMembresia.values());
        cmbCategoriaMembresia.getItems().addAll(CategoriaMembresia.values());
    }

    @FXML
    private void onRegistrarUsuario() {

        String id = txtId.getText();
        String nombre = txtNombre.getText();
        String apellidos = txtApellidos.getText();
        String telefono = txtTelefono.getText();
        String correo = txtCorreo.getText();
        String edadStr = txtEdad.getText();
        TipoUsuario tipoUsuario = cmbTipoUsuario.getValue();

        if (id.isEmpty() || nombre.isEmpty() || apellidos.isEmpty() ||
                telefono.isEmpty() || correo.isEmpty() || edadStr.isEmpty() ||
                tipoUsuario == null) {
            txtOut.setText("Error: complete todos los campos del usuario.");
            return;
        }

        for (Persona p : gimnasio.getListPersonas()) {
            if (p.getId().equals(id)) {
                txtOut.setText("Error: ya existe una persona con ese ID.");
                return;
            }
        }

        if (!correo.contains("@") || !correo.contains(".")) {
            txtOut.setText("Error: correo inválido.");
            return;
        }

        int edad;
        try {
            edad = Integer.parseInt(edadStr);
        } catch (NumberFormatException e) {
            txtOut.setText("Error: la edad debe ser un número.");
            return;
        }

        Usuario u = new Usuario(id, nombre, apellidos, telefono, correo, edad, null, null, tipoUsuario);

        recepcionista.registrarPersona(u);

        txtOut.setText("Usuario registrado correctamente.");
        limpiarUsuario();
    }

    @FXML
    private void onListarUsuarios() {
        StringBuilder sb = new StringBuilder("Usuarios registrados:\n\n");

        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Usuario) {
                Usuario u = (Usuario) p;
                sb.append(u.getId()).append(" - ")
                        .append(u.getNombre()).append(" ")
                        .append(u.getApellidos()).append(" (")
                        .append(u.getTipoUsuario()).append(")\n");
            }
        }
        txtOut.setText(sb.toString());
    }

    private void limpiarUsuario() {
        txtId.clear();
        txtNombre.clear();
        txtApellidos.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        txtEdad.clear();
        cmbTipoUsuario.getSelectionModel().clearSelection();
    }

    @FXML
    private void onAsignarMembresia() {

        String idUsuario = txtIdUsuarioMembresia.getText();
        String costoStr = txtCosto.getText();
        TipoMembresia tipoM = cmbTipoMembresia.getValue();
        CategoriaMembresia categoria = cmbCategoriaMembresia.getValue();
        String fechaInicio = txtFechaInicio.getText();
        String fechaVenc = txtFechaVencimiento.getText();

        if (idUsuario.isEmpty() || costoStr.isEmpty() ||
                tipoM == null || categoria == null ||
                fechaInicio.isEmpty() || fechaVenc.isEmpty()) {

            txtOut.setText("Error: complete todos los datos de la membresía.");
            return;
        }

        Usuario usuario = null;
        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Usuario && p.getId().equals(idUsuario)) {
                usuario = (Usuario) p;
                break;
            }
        }

        if (usuario == null) {
            txtOut.setText("Error: no se encontró un usuario con ese ID.");
            return;
        }

        double costo;
        try {
            costo = Double.parseDouble(costoStr);
        } catch (NumberFormatException e) {
            txtOut.setText("Error: el costo debe ser numérico.");
            return;
        }

        Membresia m = new Membresia(
                tipoM,
                usuario,
                fechaVenc,
                fechaInicio,
                EstadoMembresia.ACTIVA,
                costo,
                categoria
        );

        recepcionista.asignarMembresia(usuario, m);

        txtOut.setText("Membresía asignada.\nCosto final con descuento: " + m.getCosto());
    }

    @FXML
    private void onReservarClase() {
        String idUsuario = txtIdUsuarioClase.getText();
        String idClase = txtIdClase.getText();

        if (idUsuario.isEmpty() || idClase.isEmpty()) {
            txtOut.setText("Error: escriba ID de usuario e ID de clase.");
            return;
        }

        Usuario usuario = null;
        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Usuario && p.getId().equals(idUsuario)) {
                usuario = (Usuario) p;
                break;
            }
        }

        if (usuario == null) {
            txtOut.setText("Error: usuario no encontrado.");
            return;
        }

        Clase clase = null;
        for (Clase c : gimnasio.getListClases()) {
            if (c.getId().equals(idClase)) {
                clase = c;
                break;
            }
        }

        if (clase == null) {
            txtOut.setText("Error: clase no encontrada.");
            return;
        }

        boolean agregado = recepcionista.asignarClaseAUsuario(usuario, clase);

        if (agregado) {
            txtOut.setText("Reserva realizada correctamente.");
        } else {
            txtOut.setText("No se pudo reservar. La clase está llena.");
        }
    }

    @FXML
    private void onReporteUsuariosActivos() {
        String reporte = recepcionista.generarReporteUsuariosActivos();
        txtOut.setText(reporte);
    }

    @FXML
    private void onReporteClases() {
        String reporte = recepcionista.generarReporteClases();
        txtOut.setText(reporte);
    }

    @FXML
    private void onReporteMembresias() {
        String reporte = recepcionista.generarReporteMembresiasPorVencer();
        txtOut.setText(reporte);
    }


    @FXML
    private void onBack(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("menu.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            txtOut.setText("Error al volver al menú.");
        }
    }
}
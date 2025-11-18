package org.example.model;

public class Recepcionista extends Persona implements IReporte {

    private Gimnasio gimnasio;

    /**
     *
     * @param id
     * @param nombre
     * @param apellidos
     * @param telefono
     * @param correo
     * @param gimnasio
     */
    public Recepcionista(String id, String nombre, String apellidos, String telefono, String correo, Gimnasio gimnasio) {
        super(id, nombre, apellidos, telefono, correo);
        this.gimnasio = gimnasio;
    }

    public void registrarPersona(Persona p) {
        gimnasio.registrarPersona(p);
    }

    public void asignarMembresia(Usuario usuario, Membresia membresia) {
        double descuento = usuario.calcularDescuento();
        double total = membresia.getCosto() - (membresia.getCosto() * descuento);
        membresia.setCosto(total);
        usuario.setTheMembresia(membresia);
        membresia.setTheUsuario(usuario);
    }

    public boolean asignarClaseAUsuario(Usuario usuario, Clase clase) {
        if (clase.agregarAClase(usuario)) {
            usuario.setTheClase(clase);
            return true;
        }
        return false;
    }

    public Gimnasio getGimnasio() {
        return gimnasio;
    }

    public void setGimnasio(Gimnasio gimnasio) {
        this.gimnasio = gimnasio;
    }

    @Override
    public String mostrarInformacion() {
        return "Recepcionista " + getNombre() + " " + getApellidos();
    }

    @Override
    public String generarReporteUsuariosActivos() {
        StringBuilder sb = new StringBuilder();
        sb.append("USUARIOS ACTIVOS\n");
        sb.append("=================\n\n");

        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Usuario) {
                Usuario u = (Usuario) p;
                Membresia m = u.getTheMembresia();

                if (m != null && m.getEstadoMembresia() == EstadoMembresia.ACTIVA) {
                    sb.append("ID: ").append(u.getId()).append(" - ");
                    sb.append(u.getNombre()).append(" ").append(u.getApellidos()).append("\n");
                }
            }
        }
        return sb.toString();
    }

    @Override
    public String generarReporteClases() {
        StringBuilder sb = new StringBuilder();
        sb.append("CLASES DISPONIBLES\n");
        sb.append("===================\n\n");

        for (Clase c : gimnasio.getListClases()) {
            sb.append("Clase: ").append(c.getId()).append("\n");
            sb.append("Horario: ").append(c.getHoraInicio())
                    .append(" - ").append(c.getHoraFin()).append("\n\n");
        }

        return sb.toString();
    }

    @Override
    public String generarReporteMembresiasPorVencer() {
        StringBuilder sb = new StringBuilder();
        sb.append("MEMBRESÍAS ACTIVAS\n");
        sb.append("===================\n\n");

        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Usuario) {
                Usuario u = (Usuario) p;
                Membresia m = u.getTheMembresia();

                if (m != null && m.getEstadoMembresia() == EstadoMembresia.ACTIVA) {
                    sb.append(u.getNombre()).append(" ").append(u.getApellidos()).append("\n");
                    sb.append("Vence: ").append(m.getFechaVencimiento()).append("\n\n");
                }
            }
        }

        return sb.toString();
    }
}

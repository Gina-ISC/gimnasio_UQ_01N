package org.example.model;

public class Administrador extends Persona implements IReporte  {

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
    public Administrador(String id, String nombre, String apellidos, String telefono, String correo, Gimnasio gimnasio) {
        super(id, nombre, apellidos, telefono, correo);
        this.gimnasio = gimnasio;
    }

    public void registrarEntrenador(Entrenador e) {
        gimnasio.registrarPersona(e);
    }

    public void eliminarEntrenador(Entrenador e) {
        gimnasio.getListPersonas().remove(e);
    }

    public void crearClase(Clase c) {
        gimnasio.registrarClase(c);
        c.getTheEntrenador().agregarClase(c);
    }

    public Gimnasio getGimnasio() {
        return gimnasio;
    }

    public void setGimnasio(Gimnasio gimnasio) {
        this.gimnasio = gimnasio;
    }



    @Override
    public String mostrarInformacion() {
        return "Administrador " + getNombre() + " " + getApellidos();
    }

    @Override
    public String generarReporteUsuariosActivos() {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE DE USUARIOS ACTIVOS\n");
        sb.append("============================\n\n");

        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Usuario) {
                Usuario u = (Usuario) p;
                Membresia m = u.getTheMembresia();

                if (m != null && m.getEstadoMembresia() == EstadoMembresia.ACTIVA) {
                    sb.append("ID: ").append(u.getId()).append("\n");
                    sb.append("Nombre: ").append(u.getNombre()).append(" ").append(u.getApellidos()).append("\n");
                    sb.append("Tipo usuario: ").append(u.getTipoUsuario()).append("\n");
                    sb.append("Membresia: ").append(m.getCategoriaMembresia())
                            .append(" - ").append(m.getTipoMembresia()).append("\n");
                    sb.append("Vence: ").append(m.getFechaVencimiento()).append("\n");
                    sb.append("----------------------------------------\n");
                }
            }
        }

        return sb.toString();
    }

    @Override
    public String generarReporteClases() {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE DE CLASES\n");
        sb.append("=================\n\n");

        for (Clase c : gimnasio.getListClases()) {
            sb.append("ID Clase: ").append(c.getId()).append("\n");
            sb.append("Horario: ").append(c.getHoraInicio()).append(" - ").append(c.getHoraFin()).append("\n");
            sb.append("Cupo: ").append(c.getCupo()).append("\n");
            if (c.getTheEntrenador() != null) {
                sb.append("Entrenador: ")
                        .append(c.getTheEntrenador().getNombre())
                        .append(" ")
                        .append(c.getTheEntrenador().getApellidos())
                        .append("\n");
            }
            sb.append("----------------------------------------\n");
        }

        return sb.toString();
    }

    @Override
    public String generarReporteMembresiasPorVencer() {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORTE DE MEMBRESÍAS (ACTIVAS)\n");
        sb.append("================================\n\n");

        for (Persona p : gimnasio.getListPersonas()) {
            if (p instanceof Usuario) {
                Usuario u = (Usuario) p;
                Membresia m = u.getTheMembresia();

                if (m != null && m.getEstadoMembresia() == EstadoMembresia.ACTIVA) {
                    sb.append("ID Usuario: ").append(u.getId()).append("\n");
                    sb.append("Nombre: ").append(u.getNombre()).append(" ").append(u.getApellidos()).append("\n");
                    sb.append("Tipo usuario: ").append(u.getTipoUsuario()).append("\n");
                    sb.append("Membresía: ").append(m.getCategoriaMembresia())
                            .append(" - ").append(m.getTipoMembresia()).append("\n");
                    sb.append("Fecha vencimiento: ").append(m.getFechaVencimiento()).append("\n");
                    sb.append("----------------------------------------\n");
                }
            }
        }

        return sb.toString();
    }
}

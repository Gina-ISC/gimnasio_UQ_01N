package org.example.model;

public class Membresia {

    private double costo;
    private String fechaInicio, fechaVencimiento;
    private TipoMembresia tipoMembresia;
    private CategoriaMembresia categoriaMembresia;
    private EstadoMembresia estadoMembresia;
    private Usuario theUsuario;

    /**
     *
     * @param tipoMembresia
     * @param theUsuario
     * @param fechaVencimiento
     * @param fechaInicio
     * @param estadoMembresia
     * @param costo
     * @param categoriaMembresia
     */
    public Membresia(TipoMembresia tipoMembresia, Usuario theUsuario, String fechaVencimiento, String fechaInicio, EstadoMembresia estadoMembresia, double costo, CategoriaMembresia categoriaMembresia) {
        this.tipoMembresia = tipoMembresia;
        this.theUsuario = theUsuario;
        this.fechaVencimiento = fechaVencimiento;
        this.fechaInicio = fechaInicio;
        this.estadoMembresia = estadoMembresia;
        this.costo = costo;
        this.categoriaMembresia = categoriaMembresia;
    }



    public CategoriaMembresia getCategoriaMembresia() {
        return categoriaMembresia;
    }

    public void setCategoriaMembresia(CategoriaMembresia categoriaMembresia) {
        this.categoriaMembresia = categoriaMembresia;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public EstadoMembresia getEstadoMembresia() {
        return estadoMembresia;
    }

    public void setEstadoMembresia(EstadoMembresia estadoMembresia) {
        this.estadoMembresia = estadoMembresia;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public Usuario getTheUsuario() {
        return theUsuario;
    }

    public void setTheUsuario(Usuario theUsuario) {
        this.theUsuario = theUsuario;
    }

    public TipoMembresia getTipoMembresia() {
        return tipoMembresia;
    }

    public void setTipoMembresia(TipoMembresia tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }
}

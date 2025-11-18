package org.example.model;

public class Usuario extends Persona {

    private int edad;
    private TipoUsuario tipoUsuario;
    private Clase theClase;
    private Membresia theMembresia;


    public Usuario(String id, String nombre, String apellidos, String telefono, String correo, int edad, Clase theClase, Membresia theMembresia, TipoUsuario tipoUsuario) {
        super(id, nombre, apellidos, telefono, correo);
        this.edad = edad;
        this.theClase = theClase;
        this.theMembresia = theMembresia;
        this.tipoUsuario = tipoUsuario;
    }

    public double calcularDescuento() {
        double descuento = 0;
        switch (tipoUsuario) {
            case ESTUDIANTE:
                descuento = 0.15;
                break;
            case TRABAJADOR:
                descuento = 0.10;
                break;
            case EXTERNO:
                descuento = 0.0;
                break;
        }
        return  descuento;
    }


    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Clase getTheClase() {
        return theClase;
    }

    public void setTheClase(Clase theClase) {
        this.theClase = theClase;
    }

    public Membresia getTheMembresia() {
        return theMembresia;
    }

    public void setTheMembresia(Membresia theMembresia) {
        this.theMembresia = theMembresia;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }



    @Override
    public String mostrarInformacion() {
        return "Usuario " + getNombre() + " " + getApellidos() + "/n" + "Tipo de usuario : " + getTipoUsuario();
    }
}

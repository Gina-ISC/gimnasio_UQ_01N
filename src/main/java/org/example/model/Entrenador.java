package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Entrenador extends Persona {

    private String especialidad;
    private List<Clase> listClases;

    /**
     *
     * @param id
     * @param nombre
     * @param apellidos
     * @param telefono
     * @param correo
     * @param especialidad
     */
    public Entrenador(String id, String nombre, String apellidos, String telefono, String correo, String especialidad) {
        super(id, nombre, apellidos, telefono, correo);
        this.especialidad = especialidad;
        this.listClases = new ArrayList<>();
    }

    public void agregarClase(Clase clase) {
        listClases.add(clase);
    }



    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public List<Clase> getListClases() {
        return listClases;
    }

    public void setListClases(List<Clase> listClases) {
        this.listClases = listClases;
    }



    @Override
    public String mostrarInformacion() {
        return "Entrenador " + getNombre() + " " + getApellidos() + "/n" + "Especialidad: " + especialidad ;
    }
}

package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Gimnasio {

    private String nit, nombre, direccion, telefono, correo;
    private List<Persona> listPersonas;
    private List<Clase> listClases;

    /**
     *
     * @param nit
     * @param nombre
     * @param direccion
     * @param telefono
     * @param correo
     */
    public Gimnasio(String nit, String nombre, String direccion, String telefono, String correo) {
        this.nit = nit;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.listClases = new ArrayList<>();
        this.listPersonas = new ArrayList<>();
    }

    public void registrarPersona(Persona persona) {
        listPersonas.add(persona);
    }

    public void registrarClase(Clase clase) {
        listClases.add(clase);
    }

    public Persona buscarPersona(String id) {
        Persona persona = null;
        for (Persona p : listPersonas) {
            if (p.getId().equals(id)) {
                persona = p;
            }
        }
        return persona;
    }

    public List<Persona> listarUsuarios() {
        List<Persona> listUsuarios = new ArrayList<>();

        for (Persona p : listPersonas) {
            if (p instanceof Usuario) {
                listUsuarios.add((p));
            }
        }
        return listUsuarios;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<Persona> getListPersonas() {
        return listPersonas;
    }

    public void setListPersonas(List<Persona> listPersonas) {
        this.listPersonas = listPersonas;
    }

    public List<Clase> getListClases() {
        return listClases;
    }

    public void setListClases(List<Clase> listClases) {
        this.listClases = listClases;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}

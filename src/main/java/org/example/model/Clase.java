package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Clase {

    private String id, horaInicio, horaFin;
    private int cupo;
    private Entrenador theEntrenador;
    private List<Usuario> listUsuarios;

    /**
     *
     * @param cupo
     * @param horaFin
     * @param horaInicio
     * @param id
     * @param theEntrenador
     */
    public Clase(int cupo, String horaFin, String horaInicio, String id, Entrenador theEntrenador) {
        this.cupo = cupo;
        this.horaFin = horaFin;
        this.horaInicio = horaInicio;
        this.id = id;
        this.theEntrenador = theEntrenador;
        this.listUsuarios = new ArrayList<>();
    }


    public boolean agregarAClase(Usuario usuario) {
        boolean agregar = false;
        if (listUsuarios.size() < cupo) {
            listUsuarios.add(usuario);
            agregar = true;
        }
        return agregar;
    }



    public int getCupo() {
        return cupo;
    }

    public void setCupo(int cupo) {
        this.cupo = cupo;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Usuario> getListUsuarios() {
        return listUsuarios;
    }

    public void setListUsuarios(List<Usuario> listUsuarios) {
        this.listUsuarios = listUsuarios;
    }

    public Entrenador getTheEntrenador() {
        return theEntrenador;
    }

    public void setTheEntrenador(Entrenador theEntrenador) {
        this.theEntrenador = theEntrenador;
    }
}

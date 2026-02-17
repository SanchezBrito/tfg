package com.example.proyecto_tfg_alex;

public class Solicitud {

    public int id;
    public String solicitante;
    public String ayudante;
    public String mensaje;
    public String estado;

    public Solicitud(int id,
                     String solicitante,
                     String ayudante,
                     String mensaje,
                     String estado) {

        this.id = id;
        this.solicitante = solicitante;
        this.ayudante = ayudante;
        this.mensaje = mensaje;
        this.estado = estado;
    }
}

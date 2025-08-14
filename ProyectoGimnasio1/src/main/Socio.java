/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Eryan
 */
//La clase Socio representa a un miembro de una organización o club.
//Cada socio tiene un identificador, un nombre y un estado de actividad.
public class Socio {
    // Identificador único del socio (por ejemplo, número de membresía)
    private String id;
    // Nombre completo del socio
    private String nombre;
     // Indica si el socio está activo (true) o inactivo (false)
    private boolean activo;

    //Constructor de la clase Socio.
    //Permite crear un nuevo socio con su ID, nombre y estado de actividad.
    public Socio(String id, String nombre, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.activo = activo;
    }

    //Devuelve el ID del socio.
    public String getId() {
        return id;
    }

    //Devuelve el nombre del socio.
    public String getNombre() {
        return nombre;
    }

    //Verifica si el socio está activo.
    public boolean isActivo() {
        return activo;
    }

    //Permite cambiar el estado de actividad del socio./
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
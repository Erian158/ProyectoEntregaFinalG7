/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Eryan
 */
public class Cabina {

    // Atributo que contiene los horarios disponibles para reservar la cabina
    private String[] horarios = {
        "9:00 AM", "10:00 AM", "11:00 AM", "12:00 PM",
        "1:00 PM", "2:00 PM", "3:00 PM", "4:00 PM",
        "5:00 PM"
    };

    // Arreglo paralelo a 'horarios' que almacena el ID del socio que reservó cada horario
    // Si es null, significa que el horario está libre
    private String[] reservas;

    // Constructor: inicializa el arreglo de reservas con la misma longitud que los horarios
    public Cabina() {
        reservas = new String[horarios.length];
    }

    // Getter que devuelve la lista de horarios disponibles
    public String[] getHorarios() {
        return horarios;
    }

    // Getter que devuelve el estado actual de las reservas
    public String[] getReservas() {
        return reservas;
    }

    // Método para reservar una hora específica
    public boolean reservarHora(int indice, String idSocio) {
        // Si el horario está libre (no ha sido reservado)
        if (reservas[indice] == null) {
            reservas[indice] = idSocio; // Se asigna el ID del socio
            return true; // Reserva exitosa
        }
        return false; // Ya estaba reservada
    }

    // Método para liberar una hora previamente reservada
    public boolean liberarHora(int indice) {
        // Si el horario está actualmente reservado
        if (reservas[indice] != null) {
            reservas[indice] = null; // Se libera la reserva
            return true;
        }
        return false; // Ya estaba libre
    }

    // Retorna el ID del socio que reservó una hora específica
    public String getSocio(int indice) {
        return reservas[indice];
    }

    // Verifica si una hora específica está reservada
    public boolean estaReservado(int indice) {
        return reservas[indice] != null;
    }
}
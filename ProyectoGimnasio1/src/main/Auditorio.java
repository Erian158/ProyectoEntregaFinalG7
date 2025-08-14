/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Eryan
 */
public class Auditorio {
    
    // Atributo que define los horarios fijos de las sesiones disponibles en el auditorio
    private final String[] sesiones = {"10:00 AM", "3:00 PM"};

    // Matriz de inscritos: cada fila representa una sesión y tiene hasta 30 espacios para IDs de socios
    private final String[][] inscritos = new String[2][30];

    // Arreglo que lleva la cuenta de cuántos socios hay inscritos en cada sesión (índice 0 y 1)
    private final int[] contadores = {0, 0}; // Inicialmente no hay inscritos

    // Getter para obtener los horarios de las sesiones
    public String[] getSesiones() {
        return sesiones;
    }

    // Método para inscribir un socio a una sesión específica
    public boolean inscribir(int sesion, String idSocio) {
        // Verifica si aún hay cupos disponibles en la sesión (máximo 30)
        if (contadores[sesion] < 30) {
            // Agrega el ID del socio en la fila correspondiente y aumenta el contador
            inscritos[sesion][contadores[sesion]++] = idSocio;
            return true; // Inscripción exitosa
        }
        return false; // No hay cupos disponibles
    }

    // Método que retorna todos los socios inscritos en una sesión específica
    public String[] getInscritos(int sesion) {
        return inscritos[sesion];
    }

    // Método que retorna cuántos cupos aún están disponibles en una sesión específica
    public int getDisponibles(int sesion) {
        return 30 - contadores[sesion];
    }
}
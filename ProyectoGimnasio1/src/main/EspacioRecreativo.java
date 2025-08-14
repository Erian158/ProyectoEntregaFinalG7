/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Eryan
 */
//Clase que representa un espacio recreativo del gimnasio.
//Puede tener varias unidades (por ejemplo, 2 canchas) y cada unidad tiene cupos para varios socios.

public class EspacioRecreativo {
    // Nombre del espacio (ej: "Cancha de fútbol")
    private String nombre;
    // Número de unidades disponibles (ej: 2 canchas)
    private int cantidad;   
    // número de espacios disponibles (ej: 2 canchas)
    private int capacidadPorUnidad;
    // Matriz de reservas: [unidad][cupos]
    private String[][] reservas; // [espacio][cupos]

    //Constructor del espacio recreativo.
    public EspacioRecreativo(String nombre, int cantidad, int capacidadPorUnidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.capacidadPorUnidad = capacidadPorUnidad;
        // Inicializa la matriz de reservas con el tamaño adecuado
        this.reservas = new String[cantidad][capacidadPorUnidad];
    }

    // MÉTODOS GETTERS
    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getCapacidadPorUnidad() {
        return capacidadPorUnidad;
    }
    
    // MÉTODOS DE RESERVA
    //Intenta reservar un cupo en una unidad específica del espacio.
    public boolean reservar(int unidad, String idSocio) {
        for (int i = 0; i < capacidadPorUnidad; i++) {
            if (reservas[unidad][i] == null) { // Si el cupo está libre
                reservas[unidad][i] = idSocio; // Se asigna el ID del socio
                return true;
            }
        }
        return false; // No hay cupos disponibles
    }

    //Libera un cupo reservado por un socio en una unidad específica.
    public boolean liberar(int unidad, String idSocio) {
        for (int i = 0; i < capacidadPorUnidad; i++) {
            if (idSociosIguales(reservas[unidad][i], idSocio)) {
                reservas[unidad][i] = null; // Se libera el cupo
                return true;
            }
        }
        return false; // No se encontró el cupo del socio
    }

    //Devuelve el arreglo de reservas de una unidad específica.
    public String[] getReservasDeUnidad(int unidad) {
        return reservas[unidad];
    }

    //Compara dos IDs de socios para ver si son iguales.
    //Se usa para evitar errores si alguno es null.
    private boolean idSociosIguales(String a, String b) {
        return a != null && a.equals(b);
    }
}
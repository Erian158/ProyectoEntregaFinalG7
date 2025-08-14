/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Eryan
 */
//La clase SalaPesas representa una sala de pesas con capacidad limitada.
//Permite registrar la entrada y salida de socios usando sus IDs.
public class SalaPesas {
    // Capacidad máxima de la sala (número de socios permitidos al mismo tiempo)
    private final int capacidadMaxima = 50;
    // Arreglo que guarda los IDs de los socios que están actualmente dentro
    private final String[] sociosDentro = new String[capacidadMaxima];
    // Contador de socios que están dentro en este momento
    private int contador = 0;

    //Intenta ingresar un socio a la sala.
    //Si hay espacio disponible, agrega el ID al arreglo y aumenta el contador.
    public boolean ingresar(String idSocio) {
        if (contador >= capacidadMaxima) return false;

        // Buscar una posición libre en el arreglo
        for (int i = 0; i < capacidadMaxima; i++) {
            if (sociosDentro[i] == null) {
                sociosDentro[i] = idSocio;
                contador++;
                return true;
            }
        }
        return false;// No se encontró espacio (esto no debería pasar si el contador está bien)
    }

    
    //Registra la salida de un socio de la sala.}
    //Busca el ID en el arreglo y lo elimina si está presente.
    public boolean salir(String idSocio) {
        for (int i = 0; i < capacidadMaxima; i++) {
            if (idSociosIguales(sociosDentro[i], idSocio)) {
                sociosDentro[i] = null;
                contador--;
                return true;
            }
        }
        return false; // El socio no estaba dentro
    }


    //Devuelve el número actual de socios dentro de la sala.
    public int getOcupacionActual() {
        return contador;
    }
   
    //Devuelve el arreglo completo de socios dentro de la sala.
    //Las posiciones vacías estarán como null.
    public String[] getSociosDentro() {
        return sociosDentro;
    }

 
    //Compara dos IDs de socios para ver si son iguales.
    //Evita errores si alguno de los valores es null.
    private boolean idSociosIguales(String a, String b) {
        return a != null && a.equals(b);
    }
}
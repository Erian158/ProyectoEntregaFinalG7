/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import javax.swing.*;
import java.awt.*;

/**
 * Esta clase representa el panel visual del parqueo del gimnasio.
 * Permite visualizar los 3 niveles del parqueo y reservar o liberar espacios.
 * Cada botón representa un espacio, y se actualiza dinámicamente según el estado.
 */
public class PanelParqueo extends JPanel {

    // Se crea una instancia del objeto Parqueo (contiene la lógica del parqueo)
    private final Parqueo parqueo = new Parqueo();

    // Referencia a la app principal para poder cambiar de paneles y acceder a datos
    private final GimnasioApp app;

    /**
     * Constructor del panel de parqueo.
     * Recibe la aplicación principal para poder comunicarse con el resto del sistema.

     */
    public PanelParqueo(GimnasioApp app) {
        this.app = app;

        // Layout general de la ventana: BorderLayout (dividido en Norte, Centro y Sur)
        setLayout(new BorderLayout());

        // Etiqueta del título en la parte superior
        JLabel titulo = new JLabel("Visualización del Parqueo", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH); // La agregamos en la parte superior

        // Contenedor que tendrá los 3 niveles del parqueo uno al lado del otro
        JPanel contenedorNiveles = new JPanel(new GridLayout(1, 3, 10, 10));

        // Agregamos los 3 niveles usando el método crearPanelNivel
        contenedorNiveles.add(crearPanelNivel(1));
        contenedorNiveles.add(crearPanelNivel(2));
        contenedorNiveles.add(crearPanelNivel(3));

        // Colocamos el contenedor en el centro del panel principal
        add(contenedorNiveles, BorderLayout.CENTER);

        // Botón para volver al menú principal (abajo)
        JButton volver = new JButton("Volver al Menú");

        // Acción del botón: cambia al panel del menú principal
        volver.addActionListener(e -> app.cambiarPanel(new PanelMenuPrincipal(app)));
        add(volver, BorderLayout.SOUTH);
    }

    /**
     * Este método genera un panel con la representación visual de un nivel del parqueo.
     * Cada espacio se representa como un botón que puede cambiar de color y estado.
     */
    private JPanel crearPanelNivel(int nivel) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Título del borde del panel: "Nivel G1", "Nivel G2", etc.
        panel.setBorder(BorderFactory.createTitledBorder("Nivel G" + nivel));

        // Obtenemos las matrices de espacios y los IDs reservados
        char[][] matriz = parqueo.getNivel(nivel);       // Letras: 'L', 'O', 'E', etc.
        String[][] ids = parqueo.getNivelIds(nivel);     // IDs de los socios

        // Creamos un panel con GridLayout según filas y columnas de la matriz
        JPanel grid = new JPanel(new GridLayout(matriz.length, matriz[0].length));

        // Recorremos toda la matriz para crear los botones visuales
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                // Creamos un botón con el tipo de espacio (L, O, E, etc.)
                JButton btn = new JButton(String.valueOf(matriz[i][j]));

                // Guardamos las coordenadas actuales para usarlas dentro del botón
                int fila = i, columna = j;

                // Coloreamos el botón según el tipo de espacio
                btn.setBackground(colorPorTipo(matriz[i][j]));
                btn.setOpaque(true); // Hace que el color de fondo sea visible
                btn.setForeground(Color.WHITE); // Color del texto (letras blancas)

                // Acción cuando el usuario hace clic en un espacio
                btn.addActionListener(e -> {
                    // Pedimos el ID del socio que va a reservar o liberar
                    String idSocio = JOptionPane.showInputDialog("ID del socio:");

                    // Si no se ingresó nada, se cancela la acción
                    if (idSocio == null || idSocio.isEmpty()) return;

                    // Si el espacio está libre, intentamos reservarlo
                    if (matriz[fila][columna] == 'L') {
                        parqueo.reservarEspacio(nivel, fila, columna, idSocio);

                    // Si está ocupado, preguntamos si quiere liberarlo
                    } else if (matriz[fila][columna] == 'O') {
                        int confirmar = JOptionPane.showConfirmDialog(this, "Liberar este espacio?");
                        if (confirmar == JOptionPane.YES_OPTION) {
                            parqueo.liberarEspacio(nivel, fila, columna);
                        }

                    // Si es un espacio especial, no se permite modificar
                    } else {
                        JOptionPane.showMessageDialog(this, "Espacio especial o ya reservado.");
                    }

                    // Actualizamos visualmente el botón con el nuevo estado
                    btn.setText(String.valueOf(matriz[fila][columna]));
                    btn.setBackground(colorPorTipo(matriz[fila][columna]));
                });

                // Agregamos el botón al grid
                grid.add(btn);
            }
        }

        // Añadimos el grid completo al panel del nivel
        panel.add(grid, BorderLayout.CENTER);
        return panel;
    }

    /**
     * Asigna colores distintos según el tipo de espacio del parqueo.

     */
    private Color colorPorTipo(char tipo) {
        return switch (tipo) {
            case 'L' -> Color.GREEN.darker();      // Verde oscuro para espacios libres
            case 'O' -> Color.RED.darker();        // Rojo oscuro para ocupados
            case 'E' -> Color.BLUE.darker();       // Azul oscuro para espacios especiales
            case 'D' -> Color.MAGENTA.darker();    // Magenta para discapacitados
            default -> Color.GRAY;                 // Gris por defecto (desconocido)
        };
    }
}
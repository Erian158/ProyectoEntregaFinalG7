/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Eryan
 */
// Clase que representa un panel de interfaz gráfica para el manejo del auditorio
public class PanelAuditorio extends JPanel {

    // Se crea una instancia del modelo Auditorio (gestión de datos)
    private final Auditorio auditorio = new Auditorio();

    // Referencia a la clase principal de la app (para cambiar de paneles)
    private final GimnasioApp app;

    // Constructor
    public PanelAuditorio(GimnasioApp app) {
        this.app = app;

        // Se define el diseño del panel principal
        setLayout(new BorderLayout());

        // Título centrado
        JLabel titulo = new JLabel("Auditorio Fitness - Charlas", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        add(titulo, BorderLayout.NORTH);

        // Panel que contendrá los botones de las sesiones
        JPanel panelSesiones = new JPanel(new GridLayout(2, 1, 10, 10));
        String[] horarios = auditorio.getSesiones(); // Horarios: "10:00 AM", "3:00 PM"

        // Crea un botón por cada sesión
        for (int i = 0; i < horarios.length; i++) {
            int sesion = i;

            // Botón con horario y cupos disponibles
            JButton btn = new JButton(horarios[i] + " (Disponibles: " + auditorio.getDisponibles(i) + ")");
            btn.setFont(new Font("Arial", Font.PLAIN, 16));
            btn.setBackground(Color.CYAN.darker());
            btn.setOpaque(true);
            btn.setForeground(Color.BLACK);

            // Al hacer clic, se muestra el menú de opciones (inscribir o ver)
            btn.addActionListener(e -> mostrarOpciones(sesion));

            panelSesiones.add(btn);
        }

        // Se agregan los botones de sesiones al centro del panel
        add(panelSesiones, BorderLayout.CENTER);

        // Botón para volver al menú principal
        JButton volver = new JButton("Volver al Menú");
        volver.addActionListener(e -> app.cambiarPanel(new PanelMenuPrincipal(app)));
        add(volver, BorderLayout.SOUTH);
    }

    // Método que muestra opciones para una sesión seleccionada
    private void mostrarOpciones(int sesion) {
        String[] opciones = {"Inscribir socio", "Ver inscritos"};
        
        int opcion = JOptionPane.showOptionDialog(
            this,
            "Sesión: " + (sesion == 0 ? "10:00 AM" : "3:00 PM"),
            "Opciones",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones[0]
        );

        // Dependiendo de la opción elegida, ejecuta la acción correspondiente
        switch (opcion) {
            case 0 -> inscribirSocio(sesion);
            case 1 -> verInscritos(sesion);
        }

        // Refresca el panel completo para actualizar los cupos disponibles
        removeAll();
        add(new PanelAuditorio(app));
        revalidate();
        repaint();
    }

    // Muestra un input para inscribir a un socio por su ID
    private void inscribirSocio(int sesion) {
        String id = JOptionPane.showInputDialog("Ingrese ID del socio:");
        if (id != null && !id.isEmpty()) {
            if (auditorio.inscribir(sesion, id)) {
                JOptionPane.showMessageDialog(this, "Inscripción exitosa.");
            } else {
                JOptionPane.showMessageDialog(this, "Sesión llena.");
            }
        }
    }

    // Muestra los inscritos actuales en la sesión seleccionada
    private void verInscritos(int sesion) {
        String[] inscritos = auditorio.getInscritos(sesion);
        StringBuilder sb = new StringBuilder("Inscritos en la sesión:\n");

        for (String id : inscritos) {
            if (id != null) sb.append("- ").append(id).append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }
}
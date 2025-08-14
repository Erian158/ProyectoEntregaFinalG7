/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import javax.swing.*;

/**
 * Esta clase representa el panel de la "Sala de Pesas" dentro del gimnasio.
 * Permite al usuario: - Registrar la entrada de un socio - Registrar su salida
 * - Ver quiénes están actualmente adentro - Volver al menú principal
 *
 * Hereda de JPanel, porque es un componente visual (una pantalla dentro de la
 * app).
 */
public class GimnasioApp extends JFrame {

    // Aqui estamos llamandioi los arreglos de las clases correspondientes
    //Módulos del sistema, instanciados como variables públicas para que los paneles los puedan usar
    public Parqueo parqueo = new Parqueo();
    public ClaseGrupal[] clases = new ClaseGrupal[6];
    public Cabina[] cabinas = new Cabina[3];
    public Auditorio auditorio = new Auditorio();
    public SalaPesas salaPesas = new SalaPesas();
    public EspacioRecreativo[] espaciosRecreativos = new EspacioRecreativo[5];

    // Esta es una pequeña base de datos de socios cargada directamente en el código
    // Aquí se definen 5 socios de prueba, con su ID, nombre y si están activos o no
    public Socio[] socios = {
        new Socio("S001", "Daniela Gómez", true),
        new Socio("S002", "Ana Laura Mora", true),
        new Socio("S003", "Samuel Salazar", false), // este socio va a estar inactivo
        new Socio("S004", "María Vargas", true),
        new Socio("S005", "Erian Santamaria", true)
    };

    public GimnasioApp() {
        setTitle("Sistema de Gestión - Gimnasio Corporativo");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setContentPane(new PanelMenuPrincipal(this));
    }

    public void cambiarPanel(JPanel nuevoPanel) {
          // Cambia el contenido visible de la ventana
        setContentPane(nuevoPanel);
        // Fuerza que se actualice la ventana visualmente
        revalidate();
        repaint();
    }

    
    
    //Aqui vamos a encontrar el main 
    //Es el punto de entrada principal del programa.
    //Este método es lo primero que Java ejecuta al correr el proyecto.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GimnasioApp().setVisible(true);
        });
    }
    
    
//Busca un socio por su ID en la lista de socios registrados
//Valida si un socio está activo.
//Se usa para determinar si puede hacer uso de los servicios del gimnasio.
    public Socio buscarSocioPorId(String id) {
        for (Socio s : socios) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

  //Busca un socio por su ID en la lista de socios registrados
//Valida si un socio está activo.
    public boolean socioActivo(String id) {
        Socio s = buscarSocioPorId(id);
        return s != null && s.isActivo();
    }
}

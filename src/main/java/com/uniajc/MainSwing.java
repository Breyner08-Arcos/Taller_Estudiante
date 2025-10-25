package com.uniajc;

import com.uniajc.controlador.ControladorDocente;
import com.uniajc.controlador.ControladorDocenteSwing;
import com.uniajc.controlador.ControladorEstudiante;
import com.uniajc.controlador.ControladorEstudianteSwing;
import com.uniajc.modelo.Docente;
import com.uniajc.modelo.Estudiante;
import com.uniajc.vista.VistaDocente;
import com.uniajc.vista.VistaEstudiante;
import com.uniajc.vista.swing.VistaDocenteSwing;
import com.uniajc.vista.swing.VistaEstudianteSwing;
import javax.swing.*;
import java.awt.*;

public class MainSwing {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainSwing::mostrarMenu);
    }

    private static void mostrarMenu() {
        // Crear menú principal
        JFrame menuFrame = new JFrame("Sistema de Gestión Académica");
        menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuFrame.setSize(300, 150);
        menuFrame.setLayout(new GridLayout(3, 1, 10, 10));
        menuFrame.setLocationRelativeTo(null);

        JLabel titleLabel = new JLabel("Seleccione el módulo a utilizar:", SwingConstants.CENTER);
        JButton btnEstudiantes = new JButton("Gestión de Estudiantes");
        JButton btnDocentes = new JButton("Gestión de Docentes");

        btnEstudiantes.addActionListener(e -> {
            try {
                // Inicializar componentes para Estudiantes
                Estudiante modeloEstudiante = new Estudiante();
                VistaEstudiante vistaConsolaEstudiante = new VistaEstudiante();
                VistaEstudianteSwing vistaSwingEstudiante = new VistaEstudianteSwing();
                ControladorEstudiante controladorEstudiante = new ControladorEstudiante(modeloEstudiante, vistaConsolaEstudiante);
                new ControladorEstudianteSwing(vistaSwingEstudiante, controladorEstudiante);
                
                vistaSwingEstudiante.setLocationRelativeTo(null);
                vistaSwingEstudiante.setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(menuFrame, 
                    "Error al iniciar el módulo de estudiantes: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDocentes.addActionListener(e -> {
            try {
                // Inicializar componentes para Docentes
                Docente modeloDocente = new Docente();
                VistaDocente vistaConsolaDocente = new VistaDocente();
                VistaDocenteSwing vistaSwingDocente = new VistaDocenteSwing();
                ControladorDocente controladorDocente = new ControladorDocente(modeloDocente, vistaConsolaDocente);
                new ControladorDocenteSwing(vistaSwingDocente, controladorDocente);
                
                vistaSwingDocente.setLocationRelativeTo(null);
                vistaSwingDocente.setVisible(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(menuFrame,
                    "Error al iniciar el módulo de docentes: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        });

        // Añadir componentes al menú
        menuFrame.add(titleLabel);
        menuFrame.add(btnEstudiantes);
        menuFrame.add(btnDocentes);

        // Mostrar el menú
        menuFrame.setVisible(true);
    }
}
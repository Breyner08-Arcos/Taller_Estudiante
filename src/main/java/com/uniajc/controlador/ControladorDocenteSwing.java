package com.uniajc.controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

import com.uniajc.modelo.Docente;
import com.uniajc.vista.swing.VistaDocenteSwing;

/**
 * Controlador Swing que actúa como puente entre la vista Swing y el controlador de negocio.
 */
public class ControladorDocenteSwing implements ActionListener {

    private final VistaDocenteSwing vista;
    private final ControladorDocente controladorNegocio;

    public ControladorDocenteSwing(VistaDocenteSwing vista, ControladorDocente controladorNegocio) {
        this.vista = vista;
        this.controladorNegocio = controladorNegocio;
        // Registrar controlador en la vista
        this.vista.setControlador(this);
        // Inicializar tabla con datos
        actualizarTabla();
    }

    private void actualizarTabla() {
        List<Docente> docentes = controladorNegocio.listarTodosLosDocentes();
        vista.setTablaData(docentes);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        try {
            switch (cmd) {
                case "Agregar":
                    agregar();
                    break;
                case "Actualizar":
                    actualizar();
                    break;
                case "Eliminar":
                    eliminar();
                    break;
                case "Refrescar":
                    actualizarTabla();
                    break;
                case "Limpiar":
                    vista.limpiarCampos();
                    break;
                case "Buscar por ID":
                    buscarPorId();
                    break;
                case "Buscar por Nombre":
                    buscarPorNombre();
                    break;
                default:
                    // Comando no reconocido
            }
        } catch (Exception ex) {
            vista.showError("Error: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void agregar() {
        String nombre = vista.getNombre();
        String especialidad = vista.getEspecialidad();
        String correo = vista.getCorreo();

        // Validaciones básicas
        if (nombre.trim().isEmpty()) {
            vista.showError("El nombre no puede estar vacío");
            return;
        }
        if (especialidad.trim().isEmpty()) {
            vista.showError("La especialidad no puede estar vacía");
            return;
        }
        if (correo.trim().isEmpty()) {
            vista.showError("El correo no puede estar vacío");
            return;
        }

        Docente d = new Docente(nombre, especialidad, correo);
        controladorNegocio.crearDocente(d);
        actualizarTabla();
        vista.limpiarCampos();
        vista.showInfo("Docente agregado correctamente");
    }

    private void actualizar() {
        int id = vista.getSelectedRowId();
        if (id == -1) {
            vista.showError("Seleccione una fila en la tabla para actualizar");
            return;
        }

        String nombre = vista.getNombre();
        String especialidad = vista.getEspecialidad();
        String correo = vista.getCorreo();

        // Validaciones básicas
        if (nombre.trim().isEmpty()) {
            vista.showError("El nombre no puede estar vacío");
            return;
        }
        if (especialidad.trim().isEmpty()) {
            vista.showError("La especialidad no puede estar vacía");
            return;
        }
        if (correo.trim().isEmpty()) {
            vista.showError("El correo no puede estar vacío");
            return;
        }

        Docente d = controladorNegocio.consultarDocentePorId(id);
        if (d == null) {
            vista.showError("No se encontró docente con id: " + id);
            return;
        }

        d.setNombre(nombre);
        d.setEspecialidad(especialidad);
        d.setCorreo(correo);
        controladorNegocio.actualizarDocente(d);
        actualizarTabla();
        vista.showInfo("Docente actualizado correctamente");
    }

    private void eliminar() {
        int id = vista.getSelectedRowId();
        if (id == -1) {
            vista.showError("Seleccione una fila en la tabla para eliminar");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
            vista,
            "¿Está seguro de eliminar el docente seleccionado?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            controladorNegocio.eliminarDocente(id);
            actualizarTabla();
            vista.showInfo("Docente eliminado correctamente");
        }
    }

    private void buscarPorId() {
        String idText = vista.getBusquedaId();
        try {
            int id = Integer.parseInt(idText);
            Docente d = controladorNegocio.consultarDocentePorId(id);
            if (d != null) {
                vista.setTablaData(java.util.Arrays.asList(d));
            } else {
                vista.showInfo("No se encontró ningún docente con el ID: " + id);
            }
        } catch (NumberFormatException ex) {
            vista.showError("El ID debe ser un número válido");
        }
    }

    private void buscarPorNombre() {
        String nombre = vista.getBusquedaNombre();
        if (nombre.trim().isEmpty()) {
            vista.showError("Ingrese un nombre para buscar");
            return;
        }

        List<Docente> todos = controladorNegocio.listarTodosLosDocentes();
        List<Docente> filtrados = new java.util.ArrayList<>();
        for (Docente d : todos) {
            if (d.getNombre() != null && d.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                filtrados.add(d);
            }
        }

        if (filtrados.isEmpty()) {
            vista.showInfo("No se encontraron docentes con el nombre: " + nombre);
        }
        vista.setTablaData(filtrados);
    }
}
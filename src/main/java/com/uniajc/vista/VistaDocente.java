package com.uniajc.vista;

import java.util.List;
import com.uniajc.modelo.Docente;

/**
 * Vista para mostrar los detalles de los docentes en consola.
 */
public class VistaDocente {

    /**
     * Muestra en consola los detalles de un docente específico.
     * 
     * @param id El ID del docente
     * @param nombre El nombre del docente
     * @param especialidad La especialidad del docente
     * @param correo El correo del docente
     */
    public void mostrarDetallesDocente(int id, String nombre, String especialidad, String correo) {
        System.out.println("=== Detalles del Docente ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Correo: " + correo);
        System.out.println("---------------------------");
    }

    /**
     * Muestra en consola los detalles de una lista de docentes.
     * 
     * @param docentes Lista de docentes a mostrar.
     */
    public void mostrarListaDocentes(List<Docente> docentes) {
        System.out.println("=== Lista de Docentes ===");
        
        for (Docente docente : docentes) {
            System.out.println("ID: " + docente.getId());
            System.out.println("Nombre: " + docente.getNombre());
            System.out.println("Especialidad: " + docente.getEspecialidad());
            System.out.println("Correo: " + docente.getCorreo());
            System.out.println("---------------------------");
        }
    }

    /**
     * Muestra un mensaje de éxito para la creación de un docente.
     * 
     * @param docente El docente creado
     */
    public void mostrarMensajeCreacion(Docente docente) {
        System.out.println("Docente creado exitosamente:");
        mostrarDetallesDocente(docente.getId(), docente.getNombre(), 
                             docente.getEspecialidad(), docente.getCorreo());
    }

    /**
     * Muestra un mensaje de éxito para la actualización de un docente.
     * 
     * @param docente El docente actualizado
     */
    public void mostrarMensajeActualizacion(Docente docente) {
        System.out.println("Docente actualizado exitosamente:");
        mostrarDetallesDocente(docente.getId(), docente.getNombre(), 
                             docente.getEspecialidad(), docente.getCorreo());
    }

    /**
     * Muestra un mensaje de éxito para la eliminación de un docente.
     * 
     * @param id El ID del docente eliminado
     */
    public void mostrarMensajeEliminacion(int id) {
        System.out.println("Docente con ID " + id + " eliminado exitosamente.");
    }

    /**
     * Muestra un mensaje cuando no se encuentra un docente.
     * 
     * @param id El ID del docente buscado
     */
    public void mostrarMensajeNoEncontrado(int id) {
        System.out.println("No se encontró ningún docente con ID: " + id);
    }

    /**
     * Muestra un mensaje de error.
     * 
     * @param mensaje El mensaje de error a mostrar
     */
    public void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }
}
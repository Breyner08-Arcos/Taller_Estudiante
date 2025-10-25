package com.uniajc.controlador;

import java.util.List;
import com.uniajc.modelo.Docente;
import com.uniajc.vista.VistaDocente;

/**
 * Controlador para gestionar la lógica entre el modelo Docente y la vista
 * VistaDocente.
 * Permite crear, actualizar, eliminar, consultar y mostrar docentes.
 */
public class ControladorDocente {
    // Instancia del modelo
    private Docente docente;
    // Instancia de la vista
    private VistaDocente vista;

    /**
     * Constructor del controlador.
     * 
     * @param docente Modelo de docente a gestionar.
     * @param vista   Vista para mostrar los datos.
     */
    public ControladorDocente(Docente docente, VistaDocente vista) {
        this.docente = docente;
        this.vista = vista;
    }

    // Métodos para actualizar y obtener los atributos del docente
    public void actualizarId(int id) {
        docente.setId(id);
    }

    public int obtenerId() {
        return docente.getId();
    }

    public void actualizarNombre(String nombre) {
        docente.setNombre(nombre);
    }

    public String obtenerNombre() {
        return docente.getNombre();
    }

    public void actualizarEspecialidad(String especialidad) {
        docente.setEspecialidad(especialidad);
    }

    public String obtenerEspecialidad() {
        return docente.getEspecialidad();
    }

    public void actualizarCorreo(String correo) {
        docente.setCorreo(correo);
    }

    public String obtenerCorreo() {
        return docente.getCorreo();
    }

    /**
     * Inserta un nuevo docente en la base de datos.
     * 
     * @param docente El docente a crear.
     */
    public void crearDocente(Docente docente) {
        Docente.insertarDocente(docente);
        System.out.println("Docente creado: " + docente.getNombre() + 
                         ", Especialidad: " + docente.getEspecialidad() +
                         ", Correo: " + docente.getCorreo());
    }

    /**
     * Actualiza los datos de un docente existente.
     * 
     * @param docente El docente con id y nuevos datos.
     */
    public void actualizarDocente(Docente docente) {
        Docente.updateDocente(docente);
        System.out.println("Docente actualizado: " + docente.getNombre() + 
                         ", Especialidad: " + docente.getEspecialidad() +
                         ", Correo: " + docente.getCorreo());
    }

    /**
     * Elimina un docente de la base de datos.
     * 
     * @param id El id del docente a eliminar.
     */
    public void eliminarDocente(int id) {
        Docente.deleteDocente(id);
        System.out.println("Docente eliminado con ID: " + id);
    }

    /**
     * Consulta un docente por su id.
     * 
     * @param id El id del docente a buscar.
     * @return El docente encontrado o null si no existe.
     */
    public Docente consultarDocentePorId(int id) {
        return Docente.getDocente(id);
    }

    /**
     * Obtiene la lista de todos los docentes registrados.
     * 
     * @return Lista de docentes.
     */
    public List<Docente> listarTodosLosDocentes() {
        return Docente.listarDocentes();
    }

    /**
     * Actualiza la vista con los datos del docente actual.
     */
    public void actualizarVista() {
        vista.mostrarDetallesDocente(docente.getId(), 
                                   docente.getNombre(),
                                   docente.getEspecialidad(),
                                   docente.getCorreo());
    }
}
package com.uniajc.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import com.uniajc.db.ConexionDatabase;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa a un docente y contiene métodos para interactuar con
 * la base de datos.
 * Permite insertar, actualizar, eliminar, consultar y listar docentes.
 */
public class Docente {

    private int id;
    private String nombre;
    private String especialidad;
    private String correo;

    public Docente() {
    }

    public Docente(String nombre, String especialidad, String correo) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.correo = correo;
    }

    public Docente(int id, String nombre, String especialidad, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.correo = correo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Inserta un nuevo docente en la base de datos.
     * 
     * @param docente El docente a insertar (sin id).
     */
    public static void insertarDocente(Docente docente) {
        String sql = "INSERT INTO docente (nombre, especialidad, correo) VALUES (?, ?, ?)";
        try {
            Connection conexion = ConexionDatabase.getConnection();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql);
            preparedStatement.setString(1, docente.getNombre());
            preparedStatement.setString(2, docente.getEspecialidad());
            preparedStatement.setString(3, docente.getCorreo());
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Actualiza los datos de un docente existente en la base de datos.
     * 
     * @param docente El docente con id y nuevos datos.
     */
    public static void updateDocente(Docente docente) {
        String sql = "UPDATE docente SET nombre = ?, especialidad = ?, correo = ? WHERE id = ?";
        try {
            Connection conexion = ConexionDatabase.getConnection();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql);
            preparedStatement.setString(1, docente.getNombre());
            preparedStatement.setString(2, docente.getEspecialidad());
            preparedStatement.setString(3, docente.getCorreo());
            preparedStatement.setInt(4, docente.getId());
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Elimina un docente de la base de datos.
     * 
     * @param id El id del docente a eliminar.
     */
    public static void deleteDocente(int id) {
        String sql = "DELETE FROM docente WHERE id = ?";
        try {
            Connection conexion = ConexionDatabase.getConnection();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Obtiene un docente específico de la base de datos.
     * 
     * @param id El id del docente a consultar.
     * @return El docente encontrado o null si no existe.
     */
    public static Docente getDocente(int id) {
        String sql = "SELECT * FROM docente WHERE id = ?";
        try {
            Connection conexion = ConexionDatabase.getConnection();
            PreparedStatement preparedStatement = conexion.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                return new Docente(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("especialidad"),
                    rs.getString("correo")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Obtiene una lista de todos los docentes en la base de datos.
     * 
     * @return Lista de docentes.
     */
    public static List<Docente> listarDocentes() {
        List<Docente> docentes = new ArrayList<>();
        String sql = "SELECT * FROM docente";
        try {
            Connection conexion = ConexionDatabase.getConnection();
            Statement statement = conexion.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()) {
                docentes.add(new Docente(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("especialidad"),
                    rs.getString("correo")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return docentes;
    }
}
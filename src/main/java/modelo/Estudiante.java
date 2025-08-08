/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Raul
 */
public class Estudiante {
    private int id;
    private String nombre;
    private String apellidos;
    private int fkSexo;

    // Constructor
    public Estudiante(int id, String nombre, String apellidos, int fkSexo) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.fkSexo = fkSexo;
    }

    // Getters y Setters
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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public int getFkSexo() {
        return fkSexo;
    }

    public void setFkSexo(int fkSexo) {
        this.fkSexo = fkSexo;
    }
}


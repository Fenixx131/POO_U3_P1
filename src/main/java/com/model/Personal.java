/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.model;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author PC
 */
public class Personal {
    protected int idPersona;
    protected String nombre;
    protected String apellido;
    protected String correo;
    protected String fecha;
    protected String sexo;
    
    public Personal(){
    
}

    /**
     * @return the idPersona
     */
    public int getIdPersona() {
        return idPersona;
    }

    /**
     * @param idPersona the idPersona to set
     */
    public void setIdPersona(int idPersona) {
        this.idPersona = idPersona;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the apellido
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * @param apellido the apellido to set
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * @return the correo
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * @param correo the correo to set
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * @return the fecha
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * @param fecha the fecha to set
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * @return the sexo
     */
    public String getSexo() {
        return sexo;
    }

    /**
     * @param sexo the sexo to set
     */
    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Personal{" + "idPersona=" + idPersona + ", nombre=" + nombre + ", apellido=" + apellido + ", correo=" + correo + ", fecha=" + fecha + ", sexo=" + sexo + '}';
    }
    
    public int calcularEdad(){
        int edad = 0;
        LocalDate f_nacimiento = LocalDate.of(Integer.valueOf(fecha.substring(0, 4)),
                                              Integer.valueOf(fecha.substring(5, 7)),
                                              Integer.valueOf(fecha.substring(8, 10)));
        LocalDate f_actual = LocalDate.now();
        Period periodo = Period.between(f_nacimiento, f_actual);
        edad = periodo.getYears();
        return edad;
    }
}

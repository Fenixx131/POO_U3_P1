/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.data;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.model.Personal;
import java.sql.Date;

/**
 *
 * @author PC
 */
public class PersonalDAO {
    Conexion miConexion = new Conexion();
    
    public List<Personal> consulta(){
        List<Personal> lista = new ArrayList<>();
        String sql = "select * from personal ORDER BY idPersona";
        
        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Personal persona = new Personal();
                persona.setIdPersona(rs.getInt("idPersona"));
                persona.setNombre(rs.getString("nombre"));
                persona.setApellido(rs.getString("apellido"));
                persona.setCorreo(rs.getString("correo"));
                persona.setFecha(rs.getString("f_nac"));
                persona.setSexo(rs.getString("sexo"));
                
                lista.add(persona);
            }
        }catch(SQLException ex){
            System.out.println("Excepcion " + ex.toString());
        }
        return lista;
    }
    
    public void  guardar(Personal persona){
        
        String sql = "insert into personal(nombre, apellido, correo, f_nac, sexo)" 
                                                           + "values(?,?,?,?,?);";
                      
        try{
            
            Connection con = miConexion.conectar(); //
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getCorreo());
            ps.setDate(4, Date.valueOf(persona.getFecha()));
            ps.setString(5, persona.getSexo());
            
            ps.executeUpdate();
            
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
        }
    }
    
    public void eliminar(int id){
        String sql = "delete from personal where idPersona = ?";
        
        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ps.executeUpdate();
        }catch(SQLException ex){
            System.out.println("Exception: " + ex.toString());
        }
    }
    
    public void actualizar(Personal Persona){
        String sql = "update personal set nombre = 'luis', apellido = 'perez', correo = 'luis222@gmail.com', "
                                                   + "f_nac = '2026-08-10', sexo = 'H' where idPersona = 5";
        try{
            Connection con = miConexion.conectar();
               PreparedStatement ps = con.prepareStatement(sql);
               ps.setString(1, Persona.getNombre());
               ps.setString(2, Persona.getApellido());
               ps.setString(3, Persona.getCorreo());
               ps.setDate(4, Date.valueOf(Persona.getFecha()));
               ps.setString(5, Persona.getSexo());
               ps.setInt(6, Persona.getIdPersona());
        }catch(SQLException ex){
            System.out.println("Exception:" + ex.toString());
        }
    }
}

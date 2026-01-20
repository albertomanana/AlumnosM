/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BBDD;

import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author Alberto
 */
public class DAOAlumno {
 // Constructor
    public DAOAlumno() {
    } public void altaAlumno(Alumno a) throws SQLException {
        conexion conector = new conexion();
        String sql = "INSERT INTO empleados (Nombre, Apellido1, salario) VALUES (?, ?, ?)";

        PreparedStatement pstmt = conector.conectar().prepareStatement(sql);
        pstmt.setString(1, a.getNombre());
        pstmt.setString(2, a.getApellidos());
//        pstmt.getDouble(3, a.get.Edad()); -------> ERROR

        pstmt.executeUpdate();
        pstmt.close();
        conector.close();
    }

    void Alumno(Alumno a) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

    public ArrayList<Alumno> getAll(){
        ArrayList<Alumno> listaAlumnos= new ArrayList();
        conexion conector = new conexion
        Statement stmt = conector.getConn().createStatement();
        String sql = "SELECT *FROM alumnos_fp";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next())
    
    }
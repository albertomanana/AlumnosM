/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.alumnosm;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Alberto
 */
public class AlumnosM {

    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://localhost:3306/estudiantes?serverTimezone=UTC";
            String user = "root";
            String pass = "";
            
            Connection conn = DriverManager.getConnection(url, user, pass);
            Statement stmt = conn.createStatement();
            
            ResultSet rs = stmt.executeQuery("SELECT * FROM alumnos");
            
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nombre"));
            }
            
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.out.println("ex.get");
            System.getLogger(AlumnosM.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}

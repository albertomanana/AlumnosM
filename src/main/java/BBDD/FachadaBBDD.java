/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BBDD;

import java.sql.SQLException;

/**
 *
 * @author Alberto
 */
public class FachadaBBDD {
    DAOAlumno f = new DAOAlumno();
            
    public void altaAlumno(Alumno a)throws SQLException{
        f.Alumno(a);
    
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelasnew;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author Hype GLK
 */
public class ClassKoneksi {
    
    private Connection mysqlconfig;
    public Connection configDB(){
        try {
           String url = "jdbc:mysql://localhost:3306/crudoop_202457201003";
           String user = "root";
           String pass = "";
           mysqlconfig = DriverManager.getConnection(url,user,pass);
        } catch (SQLException SQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + SQLException.getMessage());
        }
        return mysqlconfig;
    }       
}

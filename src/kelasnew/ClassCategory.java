/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelasnew;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author Hype GLK
 */
public class ClassCategory extends ClassKoneksi{
    
    private int categoryId;
    private String categoryName;
    
    private final Connection cn;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    public ClassCategory () {
        cn = super.configDB();
    }
    
    

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void tambahC() {
        try {
        query = "INSERT INTO category VALUES (?, ?)";
        ps = cn.prepareStatement(query);
        ps.setInt(1, categoryId);
        ps.setString(2, categoryName);
        ps.executeUpdate();

        JOptionPane.showMessageDialog(null, "Data berhasil ditambah!!");
    } catch (SQLException sQLException) {
        JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
    }
    }

    public void ubahC() {

        try {
            query = "UPDATE category SET categoryName = ? WHERE categoryId = ?";

            ps = cn.prepareStatement(query);
            ps.setString(1, this.categoryName);
            ps.setInt(2, this.categoryId);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil diubah!!!");

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public void hapusC() {

        try {
            query = "DELETE FROM category WHERE categoryId = ?";

            ps = cn.prepareStatement(query);
            ps.setInt(1, this.categoryId);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!!");

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public ResultSet tampilData() {

        try {
            query = "SELECT * FROM category";

            st = cn.createStatement();
            rs = st.executeQuery(query);

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }

    public ResultSet dataComboBox() {
        try {
            query = "SELECT categoryName FROM category";

            st = cn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }

    public ResultSet konversi() {
        try {
            query = "SELECT categoryId FROM category WHERE categoryName = ?";

            ps = cn.prepareStatement(query);
            ps.setString(1, this.categoryName);

            rs = ps.executeQuery();
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }
    
    public ResultSet autoID(){
        try {
            query = "SELECT MAX(categoryId) AS ID FROM category ORDER BY categoryId DESC LIMIT 1";
            
            st = cn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
        return rs;
    }

}

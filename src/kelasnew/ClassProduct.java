/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kelasnew;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
/**
 *
 * @author Hype GLK
 */
public class ClassProduct extends ClassKoneksi {
    
    
    private int productId, productCategory, productPrice;
    private String productName, productDescriptoin;
    
    
    private final Connection cn;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
     public ClassProduct() {
        cn = super.configDB();
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(int productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescriptoin() {
        return productDescriptoin;
    }

    public void setProductDescriptoin(String productDescriptoin) {
        this.productDescriptoin = productDescriptoin;
    }
    
    public void tambahP() {
       try {
            query = "INSERT INTO product VALUES (?, ?, ?, ? ,?)";
            
            ps = cn.prepareStatement(query);
            ps.setInt(1, productId);
            ps.setString(2, productName);
            ps.setInt(3, productCategory);
            ps.setString(4, productDescriptoin);
            ps.setInt(5, productPrice);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data berhasil ditambah!");
            
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }
    
    public void hapusP() {
        query = "DELETE FROM product WHERE productId =?";
        try {
            ps = cn.prepareStatement(query);
            ps.setInt(1, productId);
            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal dihapus!");
        }
    }
    
    public void ubahP() {
        try {
            query = "UPDATE product SET productName = ?, productCategory = ?, productDescription = ?, productPrice = ? WHERE productId = ?";
            
            ps = cn.prepareStatement(query);
            ps.setString(1, this.productName);
            ps.setInt(2, this.productCategory);
            ps.setString(3, this.productDescriptoin);
            ps.setInt(4, this.productPrice);
            ps.setInt(5, this.productId);
            ps.executeUpdate();
            ps.close();
            
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
            
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }
    public ResultSet tampilP(){
        query = "SELECT product.productId, product.productName, category.categoryName, product.productDescription, product.productPrice FROM product JOIN category ON product.productCategory = category.categoryId";
        try {
            st = cn.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal ditampilkan");
        }
        return rs;
    }
    
     public ResultSet autoId(){
       try {
           query = "SELECT productId AS ID FROM product ORDER BY productId DESC LIMIT 1";
           
           st = cn.createStatement();
           rs = st.executeQuery(query);
       } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
       }
       return rs;
   }
    
}

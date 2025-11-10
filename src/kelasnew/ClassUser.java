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
public class ClassUser extends ClassKoneksi {
    public ClassUser() {
        Koneksi = super.configDB();
    }
    private String userName, userEmail, userPassword, userFullName;
    private int userStatus;
    private final Connection Koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public int getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(int userStatus) {
        this.userStatus = userStatus;
    }

    public void tambahUser() {
        query = "INSERT INTO user VALUES(?,?,MD5(?),?,?)";
        try {
            ps = Koneksi.prepareStatement(query);
            ps.setString(1, userName);
            ps.setString(2, userEmail);
            ps.setString(3, userPassword);
            ps.setString(4, userFullName);
            ps.setInt(5, userStatus);
            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal ditambahkan!");
        }
    }

    public void hapusUser() {
        query = "DELETE FROM user WHERE userName =?";
        try {
            ps = Koneksi.prepareStatement(query);
            ps.setString(1, userName);
            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal dihapus!");
        }
    }

    public void ubahUser() {
        query = "UPDATE user SET userEmail=?, userPassword=MD5(?), userFullName=?, userStatus=? WHERE userName=?";
        try {
            ps = Koneksi.prepareStatement(query);
            ps.setString(1, this.userEmail);
            ps.setString(2, this.userPassword);
            ps.setString(3, this.userFullName);
            ps.setInt(4, this.userStatus);
            ps.setString(5, this.userName);
            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(null, "Data berhasil diubah!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal diubah!");
        }
    }

    public ResultSet tampilUser() {
        query = "SELECT * FROM user";
        try {
            st = Koneksi.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal ditampilkan");
        }
        return rs;
    }

    public void login() {
        query = "SELECT * FROM user WHERE userName = ? AND userPassword = MD5(?)";

        try {
            ps = Koneksi.prepareStatement(query);
            ps.setString(1, userName);
            ps.setString(2, userPassword);

            rs = ps.executeQuery();
            if (rs.next()) {
                ClassSesion.setUserName(rs.getString("userName"));
                ClassSesion.setEmail(rs.getString("userEmail"));
                ClassSesion.setNama(rs.getString("userFullName"));
                ClassSesion.setStatus("Aktif");
            } else {
                ClassSesion.setStatus("non aktif");
                JOptionPane.showMessageDialog(null, "Login gagal");
            }

        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Error : " + sQLException.getMessage());
        }
    }

    public void logout() {
        ClassSesion.setUserName("");
        ClassSesion.setEmail("");
        ClassSesion.setNama("");
        ClassSesion.setStatus("");
    }
}
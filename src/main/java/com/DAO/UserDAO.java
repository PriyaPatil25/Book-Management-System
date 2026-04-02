package com.DAO;

import java.sql.*;

import com.Model.UserBean;

public class UserDAO {

    private static Connection con;
    private static PreparedStatement ps;
    private static ResultSet rs;

    private static Connection conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sample", "root", "priyanka25");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }

    // REGISTER
    public static int Register(UserBean u) {
        conn();
        int r = 0;

        try {
            ps = con.prepareStatement(
                "INSERT INTO users(username,email,password) VALUES(?,?,?)");

            ps.setString(1, u.getMyname());
            ps.setString(2, u.getMyemail());
            ps.setString(3, u.getMypass());

            r = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return r;
    }

    //  LOGIN
    public static UserBean login(String email, String password) {
        conn();
        UserBean u = null;

        try {
            ps = con.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?");

            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            rs = ps.executeQuery();

            if (rs.next()) {
                u = new UserBean();
                u.setId(rs.getInt("id"));
                u.setMyname(rs.getString("username"));
                u.setMyemail(rs.getString("email"));
                u.setMypass(rs.getString("password"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return u;
    }

    //  SEARCH USER BY ID
    public static UserBean getUserById(int id) {
        conn();
        UserBean u = null;

        try {
            ps = con.prepareStatement("SELECT * FROM users WHERE id=?");
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                u = new UserBean();
                u.setId(rs.getInt("id"));
                u.setMyname(rs.getString("username"));
                u.setMyemail(rs.getString("email"));
                u.setMypass(rs.getString("password"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return u;
    }
}
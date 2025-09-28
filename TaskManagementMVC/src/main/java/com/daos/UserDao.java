package com.daos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.beans.User;

public class UserDao {
    public User validate(String username, String password) {
        User u = null;
        try {
            Connection con = DBConnector.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setRole(rs.getString("role"));
            }
        } catch (Exception e) 
        { e.printStackTrace(); 
        }
        return u;
    }
    public List<User> getAllStudents() {
        List<User> list = new ArrayList<>();
        try {
            Connection con = DBConnector.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE role='student'");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setRole(rs.getString("role"));
                list.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}

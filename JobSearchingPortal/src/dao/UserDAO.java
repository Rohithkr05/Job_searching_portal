package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;
import model.User;

public class UserDAO {

    // ==========================================
    // REGISTER USER
    // ==========================================

    public boolean registerUser(User user) {

        String sql =
                "INSERT INTO users " +
                "(name, email, password, role) " +
                "VALUES (?, ?, ?, ?)";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    user.getName()
            );

            ps.setString(
                    2,
                    user.getEmail()
            );

            ps.setString(
                    3,
                    user.getPassword()
            );

            ps.setString(
                    4,
                    user.getRole()
            );

            int result =
                    ps.executeUpdate();

            if (result > 0) {

                System.out.println(
                        "Registration Successful!"
                );

                return true;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    // ==========================================
    // LOGIN USER
    // ==========================================

    public User loginUser(
            String email,
            String password) {

        String sql =
                "SELECT * FROM users " +
                "WHERE email = ? " +
                "AND password = ?";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    email
            );

            ps.setString(
                    2,
                    password
            );

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                User user =
                        new User();

                user.setUserId(
                        rs.getInt("user_id")
                );

                user.setName(
                        rs.getString("name")
                );

                user.setEmail(
                        rs.getString("email")
                );

                user.setPassword(
                        rs.getString("password")
                );

                user.setRole(
                        rs.getString("role")
                );

                return user;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }


    // ==========================================
    // UPDATE USER PROFILE
    // ==========================================

    public boolean updateProfile(
            int userId,
            String name,
            String email,
            String password) {

        String sql =
                "UPDATE users " +
                "SET name = ?, " +
                "email = ?, " +
                "password = ? " +
                "WHERE user_id = ?";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(
                    1,
                    name
            );

            ps.setString(
                    2,
                    email
            );

            ps.setString(
                    3,
                    password
            );

            ps.setInt(
                    4,
                    userId
            );

            int result =
                    ps.executeUpdate();

            if (result > 0) {

                return true;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}
package com.academy.dao;

import com.academy.model.Student;
import com.academy.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public void insert(Student s) throws SQLException {
        String sql = "INSERT INTO student (full_name, email, age, course) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getFullName());
            ps.setString(2, s.getEmail());
            ps.setInt(3, s.getAge());
            ps.setString(4, s.getCourse());
            ps.executeUpdate();
        }
    }

    public List<Student> search(String keyword) throws SQLException {
        String sql = "SELECT student_id, full_name, email, age, course FROM student "
                + "WHERE full_name LIKE ? ESCAPE '!' OR course LIKE ? ESCAPE '!' "
                + "ORDER BY student_id";
        // Treat %, _ and ! typed by the user as ordinary characters
        String pattern = "%" + keyword.replace("!", "!!").replace("%", "!%").replace("_", "!_") + "%";
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Student(rs.getInt(1), rs.getString(2), rs.getString(3),
                            rs.getInt(4), rs.getString(5)));
                }
            }
        }
        return list;
    }
}

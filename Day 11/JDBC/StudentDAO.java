package com.academy.dao;

import com.academy.model.Student;
import com.academy.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    private static final String INSERT_SQL =
            "INSERT INTO students (student_id, full_name, email, phone, age, course_id) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL =
            "SELECT student_id, full_name, email, phone, age, course_id FROM students ORDER BY student_id";
    private static final String SELECT_BY_ID_SQL =
            "SELECT student_id, full_name, email, phone, age, course_id FROM students WHERE student_id = ?";
    private static final String UPDATE_SQL =
            "UPDATE students SET full_name = ?, email = ?, phone = ?, age = ?, course_id = ? WHERE student_id = ?";
    private static final String DELETE_SQL =
            "DELETE FROM students WHERE student_id = ?";

    public boolean addStudent(Student s) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {
            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getFullName());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getPhone());
            ps.setInt(5, s.getAge());
            ps.setInt(6, s.getCourseId());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    public Student findById(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null; // not found
    }

    public boolean updateStudent(Student s) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, s.getFullName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setInt(4, s.getAge());
            ps.setInt(5, s.getCourseId());
            ps.setInt(6, s.getStudentId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("full_name"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getInt("age"),
                rs.getInt("course_id"));
    }
}

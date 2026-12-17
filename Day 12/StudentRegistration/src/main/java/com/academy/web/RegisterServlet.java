package com.academy.web;

import com.academy.dao.StudentDAO;
import com.academy.model.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/register.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = clean(req.getParameter("fullName"));
        String email = clean(req.getParameter("email"));
        String ageText = clean(req.getParameter("age"));
        String course = clean(req.getParameter("course"));

        if (name.isEmpty() || email.isEmpty() || ageText.isEmpty() || course.isEmpty()) {
            fail(req, res, "All fields are required.");
            return;
        }
        if (name.length() > 100 || email.length() > 150 || course.length() > 80) {
            fail(req, res, "Name, email or course is too long.");
            return;
        }
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            fail(req, res, "Enter a valid email address.");
            return;
        }
        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            fail(req, res, "Age must be a whole number.");
            return;
        }
        if (age < 16 || age > 100) {
            fail(req, res, "Age must be between 16 and 100.");
            return;
        }

        try {
            dao.insert(new Student(0, name, email, age, course));
            // Redirect after POST so a refresh does not save the record twice
            res.sendRedirect(req.getContextPath() + "/students?success=1");
        } catch (SQLIntegrityConstraintViolationException e) {
            fail(req, res, "A student with this email is already registered.");
        } catch (SQLException e) {
            log("Insert failed", e);
            fail(req, res, "Database error. The student was not saved. Please try again.");
        }
    }

    private static String clean(String s) {
        return s == null ? "" : s.trim();
    }

    private void fail(HttpServletRequest req, HttpServletResponse res, String message)
            throws ServletException, IOException {
        req.setAttribute("error", message);
        req.getRequestDispatcher("/register.jsp").forward(req, res);
    }
}

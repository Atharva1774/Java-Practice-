package com.academy.web;

import com.academy.dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {
    private final StudentDAO dao = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String keyword = req.getParameter("keyword");
        keyword = keyword == null ? "" : keyword.trim();
        req.setAttribute("keyword", keyword);
        try {
            // An empty keyword matches every student
            req.setAttribute("students", dao.search(keyword));
        } catch (SQLException e) {
            log("List failed", e);
            req.setAttribute("error", "Database error. Could not load the student list.");
        }
        req.getRequestDispatcher("/students.jsp").forward(req, res);
    }
}

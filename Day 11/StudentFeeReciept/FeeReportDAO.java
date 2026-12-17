package com.academy.dao;

import com.academy.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FeeReportDAO {

    // ---------- Result rows ----------
    public static class FeeSummary {
        public final int studentId;
        public final String fullName;
        public final String courseName;
        public final BigDecimal courseFee;
        public final BigDecimal totalPaid;
        public final BigDecimal balance;

        FeeSummary(int studentId, String fullName, String courseName,
                   BigDecimal courseFee, BigDecimal totalPaid, BigDecimal balance) {
            this.studentId = studentId;
            this.fullName = fullName;
            this.courseName = courseName;
            this.courseFee = courseFee;
            this.totalPaid = totalPaid;
            this.balance = balance;
        }

        public String getStatus() {
            if (totalPaid.signum() == 0) return "Pending";          // zero payments
            if (balance.signum() <= 0)   return "Paid";
            return "Partially Paid";
        }
    }

    public static class ModeTotal {
        public final String paymentMode;
        public final int paymentCount;
        public final BigDecimal totalCollected;

        ModeTotal(String paymentMode, int paymentCount, BigDecimal totalCollected) {
            this.paymentMode = paymentMode;
            this.paymentCount = paymentCount;
            this.totalCollected = totalCollected;
        }
    }

    // ---------- SQL ----------
    // LEFT JOIN on fee_payments keeps students with zero payments (SUM becomes NULL -> 0)
    private static final String SUMMARY_SELECT =
            "SELECT s.student_id, s.full_name, "
          + "COALESCE(c.course_name, 'N/A') AS course_name, "
          + "COALESCE(c.course_fee, 0) AS course_fee, "
          + "COALESCE(SUM(p.amount), 0) AS total_paid, "
          + "COALESCE(c.course_fee, 0) - COALESCE(SUM(p.amount), 0) AS balance "
          + "FROM students s "
          + "LEFT JOIN courses c ON s.course_id = c.course_id "
          + "LEFT JOIN fee_payments p ON p.student_id = s.student_id ";

    private static final String SUMMARY_GROUP =
            "GROUP BY s.student_id, s.full_name, c.course_name, c.course_fee ";

    private static final String ALL_SQL = SUMMARY_SELECT + SUMMARY_GROUP + "ORDER BY s.student_id";

    private static final String ONE_SQL = SUMMARY_SELECT + "WHERE s.student_id = ? " + SUMMARY_GROUP;

    private static final String MODE_SQL =
            "SELECT payment_mode, COUNT(*) AS payment_count, SUM(amount) AS total_collected "
          + "FROM fee_payments GROUP BY payment_mode "
          + "ORDER BY total_collected DESC, payment_mode";

    // ---------- Report 1: student-wise total paid and balance ----------
    public List<FeeSummary> getStudentFeeSummary() throws SQLException {
        List<FeeSummary> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(ALL_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapSummary(rs));
            }
        }
        return list;
    }

    // ---------- Search the report by student ID ----------
    public FeeSummary findStudentFeeSummary(int studentId) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(ONE_SQL)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapSummary(rs);
                }
            }
        }
        return null; // student not found
    }

    // ---------- Report 2: total collection by payment mode ----------
    public List<ModeTotal> getCollectionByPaymentMode() throws SQLException {
        List<ModeTotal> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(MODE_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new ModeTotal(
                        rs.getString("payment_mode"),
                        rs.getInt("payment_count"),
                        rs.getBigDecimal("total_collected")));
            }
        }
        return list;
    }

    private FeeSummary mapSummary(ResultSet rs) throws SQLException {
        return new FeeSummary(
                rs.getInt("student_id"),
                rs.getString("full_name"),
                rs.getString("course_name"),
                rs.getBigDecimal("course_fee"),
                rs.getBigDecimal("total_paid"),
                rs.getBigDecimal("balance"));
    }
}

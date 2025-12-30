package com.parking.servlet;

import com.parking.parkingslotsystem.util.DBUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private static final int TOTAL_SLOTS = 40;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int occupied = 0;

        try (Connection con = DBUtil.getConnection()) {

            String sql = "SELECT COUNT(*) FROM parking_slots WHERE status='OCCUPIED'";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                occupied = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        int available = TOTAL_SLOTS - occupied;

        request.setAttribute("totalSlots", TOTAL_SLOTS);
        request.setAttribute("occupiedSlots", occupied);
        request.setAttribute("availableSlots", available);

        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}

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

@WebServlet("/book-slot")
public class BookSlotServlet extends HttpServlet {

    private static final int MAX_SLOTS = 40;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String vehicleNumber = request.getParameter("vehicleNumber");
        String vehicleType = request.getParameter("vehicleType");

        try (Connection con = DBUtil.getConnection()) {

            // 1️⃣ Count OCCUPIED slots
            String countSql =
                    "SELECT COUNT(*) FROM parking_slots WHERE status = 'OCCUPIED'";
            PreparedStatement countPs = con.prepareStatement(countSql);
            ResultSet countRs = countPs.executeQuery();
            countRs.next();
            int occupiedCount = countRs.getInt(1);

            // 2️⃣ If parking is full
            if (occupiedCount >= MAX_SLOTS) {
                request.setAttribute(
                        "error",
                        "❌ Parking Full. No slots available."
                );
                request.getRequestDispatcher("book-slot.jsp")
                        .forward(request, response);
                return;
            }

            // 3️⃣ Find first AVAILABLE slot
            int slotNumber;

            String freeSlotSql =
                    "SELECT slot_number FROM parking_slots " +
                            "WHERE status = 'AVAILABLE' " +
                            "ORDER BY slot_number LIMIT 1";

            PreparedStatement freePs =
                    con.prepareStatement(freeSlotSql);
            ResultSet freeRs = freePs.executeQuery();

            if (freeRs.next()) {
                // Reuse released slot
                slotNumber = freeRs.getInt("slot_number");

                String updateSql =
                        "UPDATE parking_slots SET status = 'OCCUPIED' WHERE slot_number = ?";
                PreparedStatement updatePs =
                        con.prepareStatement(updateSql);
                updatePs.setInt(1, slotNumber);
                updatePs.executeUpdate();

                response.sendRedirect("occupied-slots");
                return;
            }

            // 4️⃣ No free slot → assign next sequential slot
            String maxSlotSql =
                    "SELECT COALESCE(MAX(slot_number), 0) FROM parking_slots";
            PreparedStatement maxPs =
                    con.prepareStatement(maxSlotSql);
            ResultSet maxRs = maxPs.executeQuery();
            maxRs.next();
            slotNumber = maxRs.getInt(1) + 1;

            // 5️⃣ Insert new booking
            String insertSql = """
                INSERT INTO parking_slots
                (name, phone, vehicle_number, vehicle_type, slot_number, status)
                VALUES (?, ?, ?, ?, ?, 'OCCUPIED')
            """;

            PreparedStatement ps = con.prepareStatement(insertSql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, vehicleNumber);
            ps.setString(4, vehicleType);
            ps.setInt(5, slotNumber);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new ServletException(e);
        }

        response.sendRedirect("occupied-slots");
    }
}

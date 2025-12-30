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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/occupied-slots")
public class OccupiedSlotsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Map<String, Object>> slots = new ArrayList<>();

        try (Connection con = DBUtil.getConnection()) {

            // ✅ ORDER slots properly by slot number
            String sql =
                    "SELECT * FROM parking_slots " +
                            "WHERE status = 'OCCUPIED' " +
                            "ORDER BY slot_number ASC";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> slot = new HashMap<>();
                slot.put("id", rs.getInt("id"));
                slot.put("name", rs.getString("name"));
                slot.put("phone", rs.getString("phone"));
                slot.put("vehicleNumber", rs.getString("vehicle_number"));
                slot.put("vehicleType", rs.getString("vehicle_type"));
                slot.put("slotNumber", rs.getInt("slot_number"));
                slot.put("status", rs.getString("status"));
                slot.put("createdAt", rs.getTimestamp("created_at"));

                slots.add(slot);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.setAttribute("slots", slots);
        request.getRequestDispatcher("occupied-slots.jsp").forward(request, response);
    }
}

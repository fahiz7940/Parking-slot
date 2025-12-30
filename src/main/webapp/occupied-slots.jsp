<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <title>Occupied Parking Slots</title>
</head>
<body>

<h2>Occupied Parking Slots</h2>
<hr>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Phone</th>
        <th>Vehicle Number</th>
        <th>Vehicle Type</th>
        <th>Slot</th>
        <th>Status</th>
        <th>Booked At</th>
        <th>Action</th>
    </tr>

    <%
        List<Map<String, Object>> slots =
                (List<Map<String, Object>>) request.getAttribute("slots");

        if (slots == null || slots.isEmpty()) {
    %>
    <tr>
        <td colspan="9">No occupied slots found</td>
    </tr>
    <%
    } else {
        for (Map<String, Object> slot : slots) {
    %>
    <tr>
        <td><%= slot.get("id") %></td>
        <td><%= slot.get("name") %></td>
        <td><%= slot.get("phone") %></td>
        <td><%= slot.get("vehicleNumber") %></td>
        <td><%= slot.get("vehicleType") %></td>
        <td><%= slot.get("slotNumber") %></td>
        <td><%= slot.get("status") %></td>
        <td><%= slot.get("createdAt") %></td>

        <td>
            <% if ("OCCUPIED".equals(slot.get("status"))) { %>
            <form action="release-slot" method="post" style="margin:0;">
                <input type="hidden" name="id" value="<%= slot.get("id") %>">
                <button type="submit">Release</button>
            </form>
            <% } else { %>
            -
            <% } %>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

<br>
<a href="dashboard">← Back to Dashboard</a>

</body>
</html>

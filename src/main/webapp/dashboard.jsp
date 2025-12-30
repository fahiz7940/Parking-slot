<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Parking Dashboard</title>
</head>
<body>

<h1>Parking Slot Allocation System</h1>
<hr>

<h3>Dashboard</h3>

<p><b>Total Slots:</b> <%= request.getAttribute("totalSlots") %></p>
<p><b>Occupied Slots:</b> <%= request.getAttribute("occupiedSlots") %></p>
<p><b>Available Slots:</b> <%= request.getAttribute("availableSlots") %></p>

<hr>

<a href="book-slot.jsp">Book a Slot</a><br><br>
<a href="occupied-slots">View Occupied Slots</a>

</body>
</html>

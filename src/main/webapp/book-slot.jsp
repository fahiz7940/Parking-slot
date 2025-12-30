<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Parking Slot</title>
</head>
<body>

<h2>Book a Parking Slot</h2>

<hr>
<% if (request.getAttribute("error") != null) { %>
<p style="color:red;">
    <%= request.getAttribute("error") %>
</p>
<% } %>


<form action="book-slot" method="post">

    <label>Name:</label><br>
    <input type="text" name="name" required><br><br>

    <label>Phone Number:</label><br>
    <input type="text" name="phone" required><br><br>

    <label>Vehicle Number:</label><br>
    <input type="text" name="vehicleNumber" required><br><br>

    <label>Vehicle Type:</label><br>
    <select name="vehicleType" required>
        <option value="">Select</option>
        <option value="Car">Car</option>
        <option value="Bike">Bike</option>
    </select><br><br>

    <button type="submit">Book Slot</button>

</form>

<br>
<a href="dashboard">Back to Dashboard</a>

</body>
</html>

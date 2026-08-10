<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

    <meta charset="UTF-8">

    <title>Electricity Billing System</title>

    <link rel="stylesheet"
          href="css/style.css">

</head>

<body>

<div class="container">

    <h1>Electricity Billing System</h1>

    <p class="subtitle">
        Electricity Bill Generation Portal
    </p>

    <%
        String error = (String) request.getAttribute("error");

        if (error != null) {
    %>

        <div class="error">
            <%= error %>
        </div>

    <%
        }
    %>


    <form action="BillServlet"
          method="post">

        <label for="name">
            Customer Name
        </label>

        <input
            type="text"
            id="name"
            name="name"
            placeholder="Enter customer name"
            required
        >


        <label for="address">
            Address
        </label>

        <textarea
            id="address"
            name="address"
            placeholder="Enter customer address"
            rows="3"
            required
        ></textarea>


        <label for="units">
            Units Consumed
        </label>

        <input
            type="number"
            id="units"
            name="units"
            min="0"
            step="0.01"
            placeholder="Enter units consumed"
            required
        >


        <button type="submit">
            Generate Bill
        </button>

    </form>


    <%
        Object totalObject = request.getAttribute("total");

        if (totalObject != null) {

            double total =
                ((Number) totalObject).doubleValue();

            Object nameObject =
                request.getAttribute("name");

            Object unitsObject =
                request.getAttribute("units");

            Object rateObject =
                request.getAttribute("rate");
    %>

        <div class="result">

            <h2>Bill Generated Successfully</h2>

            <p>
                <strong>Customer:</strong>
                <%= nameObject %>
            </p>

            <p>
                <strong>Units Consumed:</strong>
                <%= unitsObject %>
            </p>

            <p>
                <strong>Rate Per Unit:</strong>
                ₹<%= String.format("%.2f",
                    ((Number) rateObject).doubleValue()) %>
            </p>

            <div class="total">

                Total Amount:
                ₹<%= String.format("%.2f", total) %>

            </div>

        </div>

    <%
        }
    %>


    <a class="view-link"
       href="viewBills">

        View All Bills

    </a>

</div>

</body>

</html>
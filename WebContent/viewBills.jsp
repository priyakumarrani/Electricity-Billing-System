<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>

<%@ page import="com.billingsystem.BillServlet.Bill" %>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>All Electricity Bills</title>

    <link rel="stylesheet"
          href="css/style.css">

</head>

<body>

<div class="container wide">

    <h1>All Electricity Bills</h1>


    <%
        String error =
            (String) request.getAttribute("error");

        if (error != null) {
    %>

        <div class="error">
            <%= error %>
        </div>

    <%
        }
    %>


    <%
        List<Bill> bills =
            (List<Bill>) request.getAttribute("bills");

        if (bills != null && !bills.isEmpty()) {
    %>

        <table>

            <thead>

                <tr>

                    <th>ID</th>

                    <th>Customer Name</th>

                    <th>Address</th>

                    <th>Units</th>

                    <th>Total Amount</th>

                    <th>Date</th>

                </tr>

            </thead>

            <tbody>

            <%
                for (Bill bill : bills) {
            %>

                <tr>

                    <td>
                        <%= bill.getId() %>
                    </td>

                    <td>
                        <%= bill.getCustomerName() %>
                    </td>

                    <td>
                        <%= bill.getAddress() %>
                    </td>

                    <td>
                        <%= String.format(
                            "%.2f",
                            bill.getUnits()
                        ) %>
                    </td>

                    <td>
                        ₹<%= String.format(
                            "%.2f",
                            bill.getTotalAmount()
                        ) %>
                    </td>

                    <td>
                        <%= bill.getCreatedAt() %>
                    </td>

                </tr>

            <%
                }
            %>

            </tbody>

        </table>

    <%
        } else {
    %>

        <div class="no-data">

            <h3>No bills found</h3>

            <p>
                No electricity bills have been generated yet.
            </p>

        </div>

    <%
        }
    %>


    <a class="view-link"
       href="index.jsp">

        ← Back to Bill Generation

    </a>

</div>

</body>

</html>
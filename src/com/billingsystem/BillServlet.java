package com.billingsystem;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
//new one
public class BillServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final double RATE_PER_UNIT = 7.50;

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
                           throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String address = request.getParameter("address");
        String unitsInput = request.getParameter("units");

        // Validate customer name
        if (name == null || name.trim().isEmpty()) {
            request.setAttribute("error", "Customer name is required.");
            forwardToIndex(request, response);
            return;
        }

        // Validate address
        if (address == null || address.trim().isEmpty()) {
            request.setAttribute("error", "Address is required.");
            forwardToIndex(request, response);
            return;
        }

        double units;

        try {
            units = Double.parseDouble(unitsInput);

            if (units < 0) {
                request.setAttribute("error", "Units cannot be negative.");
                forwardToIndex(request, response);
                return;
            }

        } catch (NumberFormatException e) {
            request.setAttribute("error", "Please enter a valid units value.");
            forwardToIndex(request, response);
            return;
        }

        // Calculate bill
        double totalAmount = units * RATE_PER_UNIT;

        String sql = "INSERT INTO bills " +
                     "(customer_name, address, units, total_amount) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBUtil.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name.trim());
            statement.setString(2, address.trim());
            statement.setDouble(3, units);
            statement.setDouble(4, totalAmount);

            statement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();

            request.setAttribute(
                "error",
                "Unable to save bill. Please check the database connection."
            );

            forwardToIndex(request, response);
            return;
        }

        // Send result to JSP
        request.setAttribute("name", name);
        request.setAttribute("units", units);
        request.setAttribute("rate", RATE_PER_UNIT);
        request.setAttribute("total", totalAmount);

        forwardToIndex(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String path = request.getServletPath();

        if ("/viewBills".equals(path)) {

            List<Bill> bills = new ArrayList<>();

            String sql = "SELECT id, customer_name, address, units, " +
                         "total_amount, created_at " +
                         "FROM bills ORDER BY id DESC";

            try (Connection connection = DBUtil.getConnection();
                 PreparedStatement statement =
                     connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    Bill bill = new Bill();

                    bill.setId(resultSet.getInt("id"));
                    bill.setCustomerName(
                        resultSet.getString("customer_name")
                    );
                    bill.setAddress(
                        resultSet.getString("address")
                    );
                    bill.setUnits(
                        resultSet.getDouble("units")
                    );
                    bill.setTotalAmount(
                        resultSet.getDouble("total_amount")
                    );
                    bill.setCreatedAt(
                        resultSet.getTimestamp("created_at")
                    );

                    bills.add(bill);
                }

            } catch (SQLException e) {
                e.printStackTrace();

                request.setAttribute(
                    "error",
                    "Unable to retrieve bills from database."
                );
            }

            request.setAttribute("bills", bills);

            RequestDispatcher dispatcher =
                request.getRequestDispatcher("/viewBills.jsp");

            dispatcher.forward(request, response);

        } else {

            forwardToIndex(request, response);
        }
    }

    private void forwardToIndex(HttpServletRequest request,
                                HttpServletResponse response)
                                throws ServletException, IOException {

        RequestDispatcher dispatcher =
            request.getRequestDispatcher("/index.jsp");

        dispatcher.forward(request, response);
    }

    // Inner class for storing bill information
    public static class Bill {

        private int id;
        private String customerName;
        private String address;
        private double units;
        private double totalAmount;
        private java.sql.Timestamp createdAt;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public double getUnits() {
            return units;
        }

        public void setUnits(double units) {
            this.units = units;
        }

        public double getTotalAmount() {
            return totalAmount;
        }

        public void setTotalAmount(double totalAmount) {
            this.totalAmount = totalAmount;
        }

        public java.sql.Timestamp getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(java.sql.Timestamp createdAt) {
            this.createdAt = createdAt;
        }
    }
}
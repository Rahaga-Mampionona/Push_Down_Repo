package com.rahaga;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataRetriever {


    /*Question 1*/
    public List<InvoiceTotal> findInvoiceTotals() throws Exception {

        String sql = """
            SELECT i.id,
                   i.customer_name,
                   i.status,
                   SUM(il.quantity * il.unit_price) AS total
            FROM invoice i
            JOIN invoice_line il ON i.id = il.invoice_id
            GROUP BY i.id
            ORDER BY i.id
            """;

        List<InvoiceTotal> results = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                results.add(new InvoiceTotal(
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        InvoiceStatus.valueOf(rs.getString("status")),
                        rs.getBigDecimal("total")
                ));
            }
        }
        return results;
    }

    /*Question 2*/
    public List<InvoiceTotal> findConfirmedAndPaidInvoiceTotals() throws Exception {

        String sql = """
            SELECT i.id,
                   i.customer_name,
                   i.status,
                   SUM(il.quantity * il.unit_price) AS total
            FROM invoice i
            JOIN invoice_line il ON i.id = il.invoice_id
            WHERE i.status IN ('CONFIRMED','PAID')
            GROUP BY i.id
            ORDER BY i.id
            """;

        List<InvoiceTotal> results = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                results.add(new InvoiceTotal(
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        InvoiceStatus.valueOf(rs.getString("status")),
                        rs.getBigDecimal("total")
                ));
            }
        }
        return results;
    }

    /*Question 3*/
    public InvoiceStatusTotals computeStatusTotals() throws Exception {

        String sql = """
            SELECT
            SUM(CASE WHEN i.status='PAID'
                THEN il.quantity*il.unit_price ELSE 0 END) AS total_paid,

            SUM(CASE WHEN i.status='CONFIRMED'
                THEN il.quantity*il.unit_price ELSE 0 END) AS total_confirmed,

            SUM(CASE WHEN i.status='DRAFT'
                THEN il.quantity*il.unit_price ELSE 0 END) AS total_draft
            FROM invoice i
            JOIN invoice_line il ON i.id = il.invoice_id
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return new InvoiceStatusTotals(
                        rs.getBigDecimal("total_paid"),
                        rs.getBigDecimal("total_confirmed"),
                        rs.getBigDecimal("total_draft")
                );
            }
        }

        return null;
    }

    /*Question 4*/
    public Double computeWeightedTurnover() throws Exception {

        String sql = """
            SELECT SUM(
                CASE
                    WHEN i.status='PAID'
                        THEN il.quantity*il.unit_price * 1
                    WHEN i.status='CONFIRMED'
                        THEN il.quantity*il.unit_price * 0.5
                    ELSE 0
                END
            ) AS total
            FROM invoice i
            JOIN invoice_line il ON i.id = il.invoice_id
            """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("total");
            }
        }

        return 0.0;
    }

}

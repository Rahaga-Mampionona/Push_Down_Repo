package com.rahaga;

import java.math.BigDecimal;

public class InvoiceTotal {

    private Integer id;
    private String customerName;
    private InvoiceStatus status;
    private BigDecimal total;

    public InvoiceTotal(Integer id, String customerName,
                        InvoiceStatus status,
                        BigDecimal total) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
        this.total = total;
    }

    @Override
    public String toString() {
        return id + " | " + customerName +
                " | " + status +
                " | " + total;
    }
}

package com.rahaga;

import java.math.BigDecimal;

public class InvoiceStatusTotals {

    private BigDecimal totalPaid;
    private BigDecimal totalConfirmed;
    private BigDecimal totalDraft;

    public InvoiceStatusTotals(BigDecimal paid,
                               BigDecimal confirmed,
                               BigDecimal draft) {
        this.totalPaid = paid;
        this.totalConfirmed = confirmed;
        this.totalDraft = draft;
    }

    @Override
    public String toString() {
        return "total_paid = " + totalPaid +
                "\ntotal_confirmed = " + totalConfirmed +
                "\ntotal_draft = " + totalDraft;
    }
}

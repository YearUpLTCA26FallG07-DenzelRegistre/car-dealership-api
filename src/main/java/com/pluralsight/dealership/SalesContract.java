package com.pluralsight.dealership;

import java.math.BigDecimal;

public class SalesContract extends Contract{
    private BigDecimal recordingFee;
    private boolean finance;
    private BigDecimal totalPrice;


    public SalesContract(String date, String email, String name, String vehicleSold, BigDecimal recordingFee, boolean finance, BigDecimal totalPrice) {
        super(date, email, name, vehicleSold);
        this.recordingFee = recordingFee;
        this.finance = finance;
        this.totalPrice = totalPrice;
    }

    @Override
    public BigDecimal getTotalPrice() {
        return null;
    }

    @Override
    public BigDecimal getMonthlyPayment() {
        return null;
    }
}


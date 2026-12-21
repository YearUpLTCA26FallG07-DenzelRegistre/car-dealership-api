package com.pluralsight.dealership;

import java.math.BigDecimal;

public class LeaseContract extends Contract{

    private BigDecimal endingValue ;
    private BigDecimal leaseFee;

    public LeaseContract(String date, String email, String name, String vehicleSold) {
        super(date, email, name, vehicleSold);
    }

    public BigDecimal getEndingValue() {
        return endingValue;
    }

    public void setEndingValue(BigDecimal endingValue) {
        this.endingValue = endingValue;
    }

    public BigDecimal getLeaseFee() {
        return leaseFee;
    }

    public void setLeaseFee(BigDecimal leaseFee) {
        this.leaseFee = leaseFee;
    }
}

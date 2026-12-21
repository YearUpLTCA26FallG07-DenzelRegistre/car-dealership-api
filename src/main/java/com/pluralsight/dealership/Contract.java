package com.pluralsight.dealership;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Contract {
    private String date;
    private String vehicleSold;
    private String name;
    private String email;


    public Contract( String date, String email, String name, String vehicleSold) {

        this.date = date;
        this.email = email;
        this.name = name;
        this.vehicleSold = vehicleSold;
    }




    public String getDate() {
        return date;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getVehicleSold() {
        return vehicleSold;
    }

    public BigDecimal getTotalPrice() {
        return null;
    }

    public BigDecimal getMonthlyPayment() {
        return null;
    }
}
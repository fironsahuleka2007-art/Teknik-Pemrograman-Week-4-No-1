/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week4;

/**
 *
 * @author firon
 */
public class Commission extends Hourly {

    private double totalSales;
    private final double commissionRate;

    public Commission(String name, String address, String phone,
                      String ssn, double rate, double commissionRate) {

        super(name, address, phone, ssn, rate);
        this.commissionRate = commissionRate;
        totalSales = 0;
    }

    public void addSales(double totalSales) {
        this.totalSales += totalSales;
    }

    @Override
    public double pay() {

        double payment = super.pay();
        payment += totalSales * commissionRate;

        totalSales = 0;

        return payment;
    }

    @Override
    public String toString() {
        String result = super.toString();
        result += "\nTotal Sales: " + totalSales;
        return result;
    }
}
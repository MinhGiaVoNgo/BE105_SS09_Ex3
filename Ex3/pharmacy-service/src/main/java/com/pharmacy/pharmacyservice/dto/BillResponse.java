package com.pharmacy.pharmacyservice.dto;

public class BillResponse {

    private double subtotal;
    private double vatRate;
    private double vatAmount;
    private double totalAmount;

    public BillResponse() {
    }

    public BillResponse(double subtotal, double vatRate, double vatAmount, double totalAmount) {
        this.subtotal = subtotal;
        this.vatRate = vatRate;
        this.vatAmount = vatAmount;
        this.totalAmount = totalAmount;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getVatRate() {
        return vatRate;
    }

    public void setVatRate(double vatRate) {
        this.vatRate = vatRate;
    }

    public double getVatAmount() {
        return vatAmount;
    }

    public void setVatAmount(double vatAmount) {
        this.vatAmount = vatAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}

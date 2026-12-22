package com.pharmacy.pharmacyservice.dto;

import java.util.List;

public class BillRequest {

    private Double subtotal;
    private List<BillItem> items;

    public BillRequest() {
    }

    public BillRequest(Double subtotal, List<BillItem> items) {
        this.subtotal = subtotal;
        this.items = items;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public List<BillItem> getItems() {
        return items;
    }

    public void setItems(List<BillItem> items) {
        this.items = items;
    }

    public static class BillItem {
        private String medicineName;
        private int quantity;
        private double unitPrice;

        public BillItem() {
        }

        public BillItem(String medicineName, int quantity, double unitPrice) {
            this.medicineName = medicineName;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
        }

        public String getMedicineName() {
            return medicineName;
        }

        public void setMedicineName(String medicineName) {
            this.medicineName = medicineName;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getUnitPrice() {
            return unitPrice;
        }

        public void setUnitPrice(double unitPrice) {
            this.unitPrice = unitPrice;
        }
    }
}

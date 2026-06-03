package com.java.spring.bean;

public class Order {
    private int id;
    private int totalAmount;
    private int shippingCharges;
    private String customerName;

    private Product product;

    public Order(int id, int totalAmount, int shippingCharges, String customerName, Product product) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.shippingCharges = shippingCharges;
        this.customerName = customerName;
        this.product = product;
    }

    public Order(Product product) {
        this.product = product;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getShippingCharges() {
        return shippingCharges;
    }

    public void setShippingCharges(int shippingCharges) {
        this.shippingCharges = shippingCharges;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", totalAmount=" + totalAmount +
                ", shippingCharges=" + shippingCharges +
                ", customerName='" + customerName + '\'' +
                ", product=" + product +
                '}';
    }
}

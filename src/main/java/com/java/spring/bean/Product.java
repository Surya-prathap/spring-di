package com.java.spring.bean;

public class Product {
    private int id;
    private String name;
    private int maxRetailPrice;

    public Product() {
    }

    public Product(int id, String name, int maxRetailPrice) {
        this.id = id;
        this.name = name;
        this.maxRetailPrice = maxRetailPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMaxRetailPrice() {
        return maxRetailPrice;
    }

    public void setMaxRetailPrice(int maxRetailPrice) {
        this.maxRetailPrice = maxRetailPrice;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", maxRetailPrice=" + maxRetailPrice +
                '}';
    }
}

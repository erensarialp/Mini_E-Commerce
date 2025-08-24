package com.turkcell.Entity;

public class OrderItem {

    private int productid;
    private int quantity;
    private double price;


    public OrderItem(int productid, int quantity, double price) {
        this.productid = productid;
        this.quantity = quantity;
        this.price = price;
    }

    public int getProductid() {
        return productid;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

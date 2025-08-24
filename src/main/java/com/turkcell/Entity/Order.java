package com.turkcell.Entity;

import java.util.List;

public class Order {

    private int id;
    private int customerid;
    private List<OrderItem> items;
    private double totalprice;

    public Order(int id, int customerid, List<OrderItem> items, double totalprice) {
        this.id = id;
        this.customerid = customerid;
        this.items = items;
        this.totalprice = totalprice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerid() {
        return customerid;
    }

    public void setCustomerid(int customerid) {
        this.customerid = customerid;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public double getTotalprice() {
        return totalprice;
    }

    public void setTotalprice(double totalprice) {
        this.totalprice = totalprice;
    }
}

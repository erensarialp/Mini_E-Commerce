package com.turkcell.Repository;

import com.turkcell.Entity.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderRepository implements IRepository<Order> {

    private final List<Order> orders = new ArrayList<>();


    @Override
    public void add(Order order) {
        orders.add(order);
    }

    @Override
    public Order getById(int id) {
        for(Order o : orders){
            if(o.getId() == id){
                return o;
            }
        }
        return null;
    }

    @Override
    public List<Order> getAll() {
        return Collections.unmodifiableList(orders);
    }

    @Override
    public void delete(int id) {
        orders.removeIf(o -> o.getId() == id);
    }
}

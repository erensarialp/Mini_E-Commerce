package com.turkcell.Repository;

import com.turkcell.Entity.Customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomerRepository implements IRepository<Customer>{

    private final List<Customer> customers = new ArrayList<>(); //final ile referansi bir kez ataniyor, sonradan
                                                                //baska liste ile degistirilemiyor.
    @Override
    public void add(Customer customer) {
        customers.add(customer);
    }

    @Override
    public Customer getById(int id) { //musteriyi id ile tarar.
        for (Customer c :customers){
            if(c.getId() == id){
                return c;
            }
        }

        return null;
    }

    @Override
    public List<Customer> getAll() {
        return Collections.unmodifiableList(customers); //geri donen liste disaridan degistirilemez.
    }

    @Override
    public void delete(int id) {
        customers.removeIf(c -> c.getId() == id);

    }
}

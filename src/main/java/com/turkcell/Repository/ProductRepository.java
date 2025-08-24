package com.turkcell.Repository;

import com.turkcell.Entity.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductRepository implements IRepository<Product> {

    private final List<Product> products = new ArrayList<>();


    @Override
    public void add(Product product) {
        products.add(product);
    }

    @Override
    public Product getById(int id) {
        for(Product p : products){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }

    @Override
    public List<Product> getAll() {
        return Collections.unmodifiableList(products);
    }

    @Override
    public void delete(int id) {
        products.removeIf(p -> p.getId() == id);
    }
}

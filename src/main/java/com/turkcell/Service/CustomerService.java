package com.turkcell.Service;

import com.turkcell.Entity.Customer;
import com.turkcell.Repository.CustomerRepository;

import java.util.List;

public class CustomerService {

    private final CustomerRepository customerRepository;
    private int customerIdSeq = 1;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer addCustomer(String name, String email, String phone){
        Customer c = new Customer(customerIdSeq, name, email, phone);

        customerRepository.add(c);
        System.out.println("Yeni Müşteri Eklendi.");
        return c;
    }

    public Customer getCustomerById(int id){
        Customer c = customerRepository.getById(id);
        if(c != null){
            System.out.println("Müşteri bulundu.");
        } else{
            System.out.println("Müşteri bulunamadı.");
        }

        return c;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.getAll();
    }

    public void deleteCustomer(int id) {
        customerRepository.delete(id);
        System.out.println("Müşteri silindi. id=" + id);
    }

}

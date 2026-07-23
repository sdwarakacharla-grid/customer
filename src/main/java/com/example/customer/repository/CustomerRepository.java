package com.example.customer.repository;

import com.example.customer.model.Customer;
import org.springframework.stereotype.Repository;

@Repository
public class CustomerRepository {

    public String save(Customer customer){

        return "success";
    }
}

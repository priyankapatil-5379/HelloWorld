package com.example.customerorder.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.CommandLineRunner;

import com.example.customerorder.entity.Customer;
import com.example.customerorder.entity.Order;
import com.example.customerorder.repository.CustomerRepository;

import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner run(CustomerRepository repo) {
        return args -> {

            Customer customer = new Customer();
            customer.setName("Amit");

            Order o1 = new Order();
            o1.setProductName("Mobile");
            o1.setCustomer(customer);

            Order o2 = new Order();
            o2.setProductName("Laptop");
            o2.setCustomer(customer);

            customer.setOrders(List.of(o1, o2));

            repo.save(customer);  // saves customer + orders
        };
    }
}

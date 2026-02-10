package com.example.customerorder.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity                     // (This class is a DB table)
@Table(name = "customer")
public class Customer {

    @Id                      // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(
        mappedBy = "customer",     // (Order class field name)
        cascade = CascadeType.ALL
    )
    private List<Order> orders;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Order> getOrders() { return orders; }
    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}

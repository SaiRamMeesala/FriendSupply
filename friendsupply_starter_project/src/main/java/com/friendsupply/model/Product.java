package com.friendsupply.model;
import jakarta.persistence.*;

@Entity
public class Product {
    @Id @GeneratedValue private Long id;
    private String name, type;
    private Double pricePerKg;
    private Boolean available;
}

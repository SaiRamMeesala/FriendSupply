package com.friendsupply.model;
import jakarta.persistence.*;

@Entity
public class User {
    @Id @GeneratedValue private Long id;
    private String name, email, password, role;
}

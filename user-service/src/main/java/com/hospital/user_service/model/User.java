package com.hospital.user_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;

public class User {
    @Id
    private Long  id;
    @Column(nullable =false)
    private String name;
    @Column(nullable =false)
    private String password;
    @Column(nullable =false,unique = true)
    private String email;

    private String phone;
    private String address;

    private String role; // patient ,doctor,nurse,admin,  i want to make it enum

    private boolean active = true;




}

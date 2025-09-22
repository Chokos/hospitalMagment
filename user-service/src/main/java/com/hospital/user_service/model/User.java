package com.hospital.user_service.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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

    @Enumerated(EnumType.STRING)  // stores "PATIENT", "DOCTOR", etc.
    private Role role;

    private boolean active = true;




}

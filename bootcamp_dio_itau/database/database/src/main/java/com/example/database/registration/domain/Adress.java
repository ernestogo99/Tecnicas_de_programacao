package com.example.database.registration.domain;


import jakarta.persistence.*;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Data
@RequiredArgsConstructor
public class Adress {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String street,postalCode,city,state;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private Instant createdAt;
}

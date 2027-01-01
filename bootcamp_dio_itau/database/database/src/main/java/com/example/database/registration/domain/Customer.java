package com.example.database.registration.domain;


import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Data
@RequiredArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(unique = true,nullable = false)
    private String email;

    @Column(nullable = false)
    private String firstName;

    private String lastName;

    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
    private Adress adress;


    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private Instant createdAt;
}

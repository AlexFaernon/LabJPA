package com.pavlenko.DzJPA.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rental_points")
public class RentalPoint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;
    private String phoneNumber;

}
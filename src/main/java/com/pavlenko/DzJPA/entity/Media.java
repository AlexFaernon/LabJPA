package com.pavlenko.DzJPA.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "media")
public class Media {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "rental_point_id", nullable = false)
    private RentalPoint rentalPoint;

    private String title;
    private String director;
    private String genre;
    private Integer releaseYear;

    @Enumerated(EnumType.STRING)
    private MediaType mediaType;

}
package com.pavlenko.DzJPA.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "media_rentals")
public class MediaRental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "media_id", nullable = false)
    private Media media;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDate rentalDate;
    private LocalDate returnDate;
    private Boolean closed;

    public MediaRental(Client client, Media media, Employee employee, LocalDate now, boolean b) {
        this.client = client;
        this.media = media;
        this.employee = employee;
        this.rentalDate = now;
    }

    public MediaRental() {

    }
}

package com.pavlenko.DzJPA.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "people")
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lastName;
    private String firstName;
    private String middleName;
    private LocalDate birthDate;
    private String passport;
    private String contactNumber;

}

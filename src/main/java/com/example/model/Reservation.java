package com.example.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "RESERVATION")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @OneToOne
    @JoinColumn(foreignKey = @ForeignKey(name = "FK_RESERVATION_TO_MACHINE"))
    private Machine machine;

    private LocalDate startDate;

    private LocalDate endDate;

    // no-args constructor is required by hibernate
    public Reservation() {}
}

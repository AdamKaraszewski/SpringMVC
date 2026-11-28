package com.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "MACHINE")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "TYPE", discriminatorType = DiscriminatorType.STRING)
public abstract class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "MODEL")
    private String model;

    @Column(name = "DESCRIPTION")
    private String description;

    // no-args constructor is required by hibernate
    public Machine() {}
}

package com.example.model;

import jakarta.persistence.*;

@Entity
@Table(name = "MACHINE")
@Inheritance(strategy = InheritanceType.JOINED)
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

    @Enumerated(EnumType.STRING)
    private MachineType type;

    // no-args constructor is required by hibernate
    public Machine() {}

    public Machine(String name, String model, String description, MachineType type) {
        this.name = name;
        this.model = model;
        this.description = description;
        this.type = type;
    }

    public int getId() { return this.id; }

    public String getName() { return this.name; }

    public String getModel() { return this.model; }

    public String getDescription() { return this.description; }

    public MachineType getType() { return this.type; }

}

package com.example.model;

import com.example.model.machineTypes.MachineTypeEnum;
import jakarta.persistence.*;

@Entity
@Table(name = "MACHINE_TYPE")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class MachineType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Enumerated(EnumType.STRING)
    private MachineTypeEnum type;

    @OneToOne
    @JoinColumn(foreignKey = @ForeignKey(name = "FK_MACHINE_TYPE_TO_MACHINE"))
    private Machine machine;

    // no-args constructor is required by Hibernate
    public MachineType() {}

}

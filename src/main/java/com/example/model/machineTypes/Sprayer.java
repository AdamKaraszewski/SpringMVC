package com.example.model.machineTypes;

import com.example.model.Machine;
import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "MACHINE_ID",
        foreignKey = @ForeignKey(name = "FK_SPRAYER_DATA_TO_MACHINE"))
@Table(name = "SPRAYER_DATA")
@DiscriminatorValue("SPRAYER")
public class Sprayer extends Machine {

    @Column(name = "FLUID_CAPACITY")
    private int fluidCapacity;

    @Column(name = "EFFICIENCY")
    private String efficiency;

    // no-args constructor is required by hibernate
    public Sprayer() {}
}

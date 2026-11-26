package com.example.model.machineTypes;

import com.example.model.MachineType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.PrimaryKeyJoinColumn;

@Entity
@PrimaryKeyJoinColumn(name = "MACHINE_TYPE_ID",
        foreignKey = @ForeignKey(name = "FK_SPRAYER_DATA_TO_MACHINE_TYPE"))
public class TypeSprayer extends MachineType {

    @Column(name = "FLUID_CAPACITY")
    private int fluidCapacity;

    @Column(name = "EFFICIENCY")
    private String efficiency;

    // no-args constructor is required by hibernate
    public TypeSprayer() {}
}

package com.example.model.machineTypes;

import com.example.model.MachineType;
import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "MACHINE_TYPE_ID",
        foreignKey = @ForeignKey(name = "FK_HARVESTER_DATA_TO_MACHINE_TYPE"))
@Table(name = "HARVESTER_DATA")
public class TypeHarvester extends MachineType {

    @Column(name = "PETROL_TYPE")
    private String petrol;

    @Column(name = "EFFICIENCY")
    private String efficiency;

    // no-args constructor is required by hibernate
    public TypeHarvester() {}

    public TypeHarvester(String petrol, String collectEfficiency) {
        this.petrol = petrol;
        this.efficiency = collectEfficiency;
    }

    public String getPetrol() {
        return this.petrol;
    }

    public String getEfficiency() {
        return this.efficiency;
    }
}

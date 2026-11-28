package com.example.model.machineTypes;

import com.example.model.Machine;
import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "MACHINE_ID",
        foreignKey = @ForeignKey(name = "FK_HARVESTER_DATA_TO_MACHINE"))
@Table(name = "HARVESTER_DATA")
@DiscriminatorValue("HARVESTER")
public class Harvester extends Machine {

    @Column(name = "PETROL_TYPE")
    private String petrol;

    @Column(name = "EFFICIENCY")
    private String efficiency;

    // no-args constructor is required by hibernate
    public Harvester() {}

    public Harvester(String petrol, String collectEfficiency) {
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

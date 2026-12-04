package com.example.model.machineTypes;

import com.example.model.Machine;
import com.example.model.MachineType;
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

    public Harvester(String name, String model, String description, String petrol, String collectEfficiency) {
        super(name, model, description, MachineType.HARVESTER);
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

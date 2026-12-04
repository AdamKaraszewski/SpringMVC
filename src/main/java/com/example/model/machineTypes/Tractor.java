package com.example.model.machineTypes;

import com.example.model.Machine;
import com.example.model.MachineType;
import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "MACHINE_ID",
        foreignKey = @ForeignKey(name = "FK_TRACTOR_DATA_TO_MACHINE"))
@Table(name = "TRACTOR_DATA")
@DiscriminatorValue("TRACTOR")
public class Tractor extends Machine {

    @Column(name = "PETROL_TYPE")
    private String petrol;

    @Column(name = "WEIGHT")
    private int weight;

    @Column(name = "PUMP_EFFICIENCY")
    private int pumpEfficiency;

    @Column(name = "ENGINE_POWER")
    private int enginePower;

    @Column(name = "LOAD_LIMIT")
    private int loadLimit;

    // no-args constructor is required by hibernate
    public Tractor() {}

    public Tractor(String name, String model, String description, String petrol, int weight, int pumpEfficiency,
                   int enginePower, int loadLimit) {
        super(name, model, description, MachineType.TRACTOR);
        this.petrol = petrol;
        this.weight = weight;
        this.pumpEfficiency = pumpEfficiency;
        this.enginePower = enginePower;
        this.loadLimit = loadLimit;
    }

    public String getPetrol() {
        return this.petrol;
    }

    public int getWeight() {
        return this.weight;
    }

    public int getPumpEfficiency() {
        return this.pumpEfficiency;
    }

    public int getEnginePower() {
        return this.enginePower;
    }

    public int getLoadLimit() {
        return this.loadLimit;
    }
}

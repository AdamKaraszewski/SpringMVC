package com.example.model.machineTypes;

import com.example.model.Machine;
import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "MACHINE_ID",
        foreignKey = @ForeignKey(name = "FK_UTILITY_DATA_TO_MACHINE"))
@Table(name = "UTILITY_DATA")
@DiscriminatorValue("UTILITY")
public class Utility extends Machine {

    @Column(name = "UTILITY_DESCRIPTION")
    private String utilityDescription;

    // no-args constructor is required by hibernate
    public Utility() {}

    public String getUtilityDescription() {
        return utilityDescription;
    }

    public void setUtilityDescription(String utilityDescription) {
        this.utilityDescription = utilityDescription;
    }
}

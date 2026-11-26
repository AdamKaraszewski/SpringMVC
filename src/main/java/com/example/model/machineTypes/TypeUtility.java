package com.example.model.machineTypes;

import com.example.model.MachineType;
import jakarta.persistence.*;

@Entity
@PrimaryKeyJoinColumn(name = "MACHINE_TYPE_ID",
        foreignKey = @ForeignKey(name = "FK_UTILITY_DATA_TO_MACHINE_TYPE"))
@Table(name = "UTILITY_DATA")
public class TypeUtility extends MachineType {

    @Column(name = "DESCRIPTION")
    private String description;

    // no-args constructor is required by hibernate
    public TypeUtility() {}
}

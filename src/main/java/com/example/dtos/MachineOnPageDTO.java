package com.example.dtos;

import com.example.model.MachineType;

public class MachineOnPageDTO {

    private int id;
    private String name;
    private String description;
    private MachineType type;

    public MachineOnPageDTO(int id, String name, String description, MachineType type) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public MachineType getType() {
        return this.type;
    }
}
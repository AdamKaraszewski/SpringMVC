package com.example.controllers;

import com.example.model.MachineType;

import java.util.List;

public class MachineSearchingCriteria {
    private String name;
    private List<MachineType> types;

    public String getName() { return this.name; }
    public List<MachineType> getTypes() { return this.types; }

    // this default no-args constructor is used when we send http request without form - it is considered as default criteria
    public MachineSearchingCriteria() {
        this.name = "";
        this.types = List.of(MachineType.HARVESTER, MachineType.SPRAYER, MachineType.TRACTOR, MachineType.UTILITY);
    }
}

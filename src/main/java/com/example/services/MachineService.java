package com.example.services;

import com.example.dtos.MachineOnPageDTO;
import com.example.dtos.PageDTO;
import com.example.model.Machine;
import com.example.model.MachineType;
import com.example.model.machineTypes.Harvester;
import com.example.model.machineTypes.Sprayer;
import com.example.model.machineTypes.Tractor;
import com.example.model.machineTypes.Utility;
import com.example.repositories.jpa.MachineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineService {

    @Autowired
    private MachineRepository machineRepository;

    public void createTractor(String name, String model, String description, String petrol, int weight,
                               int pumpEfficiency, int enginePower, int loadLimit) {
        Tractor tractorToBeCreated = new Tractor(
                name, model, description, petrol, weight, pumpEfficiency, enginePower, loadLimit);

        machineRepository.save(tractorToBeCreated);
    }

    public void createHarvester(String name, String model, String description, String petrol,
                                 String collectEfficiency) {
        Harvester harvesterToBeCreated = new Harvester(name, model, description, petrol, collectEfficiency);

        machineRepository.save(harvesterToBeCreated);
    }

    public void createSprayer(String name, String model, String description, int fluidCapacity, String efficiency) {
        Sprayer sprayerToBeCreated = new Sprayer(name, model, description, fluidCapacity, efficiency);

        machineRepository.save(sprayerToBeCreated);
    }

    public void createUtility(String name, String model, String description, String utilityDescription) {
        Utility utilityToBeCreated = new Utility(name, model, description, utilityDescription);

        machineRepository.save(utilityToBeCreated);
    }

    public PageDTO<MachineOnPageDTO> findMachinesByCriteria(String name, List<MachineType> types, int pageNumber,
                                                            int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("name").ascending());
        Page<Machine> result = machineRepository.findByNameContainingAndTypeIn(name, types, pageable);
        return convertMachinePageIntoMachinePageDTO(result);

    }

    private PageDTO<MachineOnPageDTO> convertMachinePageIntoMachinePageDTO(Page<Machine> machinePage) {

        List<MachineOnPageDTO> machinesToBeConverted = machinePage.get()
                .map(machine -> new MachineOnPageDTO(
                        machine.getId(),
                        machine.getName(),
                        machine.getDescription(),
                        machine.getType()
                )).toList();

        return new PageDTO<>(
                machinePage.getTotalElements(),
                machinePage.isFirst(),
                machinePage.isLast(),
                machinesToBeConverted,
                machinePage.getNumber() * machinePage.getSize(),
                machinePage.getNumber() * machinePage.getSize() + machinePage.getNumberOfElements()
                );
    }

}

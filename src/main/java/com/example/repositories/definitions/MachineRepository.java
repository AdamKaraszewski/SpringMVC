package com.example.repositories.definitions;

import com.example.model.Machine;
import org.springframework.data.domain.Page;

public interface MachineRepository {

    // CREATE, UPDATE, DELETE
    Machine persistMachine(Machine machineToBeCreated);

    // READ ALL WITH CRITERIA AND PAGINATION
    Page<MachineRepository> readMachinesMatchingCriteria(int pageNumber, int pageSize);

    // READ MACHINE WITH SPECIFIED ID
    Machine readMachineWithSpecifiedId(int machineId);

}

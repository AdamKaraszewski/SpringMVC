package com.example.repositories.jpa;

import com.example.model.Machine;
import com.example.model.MachineType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MachineRepository extends JpaRepository<Machine, Integer> {

    Page<Machine> findByNameContainingAndTypeIn(String name, List<MachineType> types, Pageable pageable);
}

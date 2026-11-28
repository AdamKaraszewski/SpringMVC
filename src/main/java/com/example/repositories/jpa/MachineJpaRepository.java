package com.example.repositories.jpa;

import com.example.model.Machine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MachineJpaRepository extends JpaRepository<Machine, Integer> {


}

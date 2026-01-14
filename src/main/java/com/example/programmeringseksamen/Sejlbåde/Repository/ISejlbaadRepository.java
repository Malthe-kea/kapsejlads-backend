package com.example.programmeringseksamen.Sejlbåde.Repository;

import com.example.programmeringseksamen.Sejlbåde.Models.Sejlbaad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ISejlbaadRepository extends JpaRepository<Sejlbaad, Integer> {
}

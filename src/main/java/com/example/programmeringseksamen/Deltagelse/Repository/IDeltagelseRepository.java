package com.example.programmeringseksamen.Deltagelse.Repository;

import com.example.programmeringseksamen.Deltagelse.Models.Deltagelse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IDeltagelseRepository extends JpaRepository<Deltagelse, Long> {

    List<Deltagelse> findByKapsejladsId(Long kapsejladsId);

    List<Deltagelse> findBySejlbaadId(Long sejlbaadId);
    List<Deltagelse> findBySejlbaadIdOrderByPointAsc(Long sejlbaadId);

}

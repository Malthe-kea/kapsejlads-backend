package com.example.programmeringseksamen.Kapsejlads.Models;

import com.example.programmeringseksamen.Sejlbåde.Enum.SejlbaadType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Kapsejlads {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column
    private LocalDate date;

    @Column
    private SejlbaadType baadType;
}

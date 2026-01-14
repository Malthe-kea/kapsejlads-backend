package com.example.programmeringseksamen.Sejlbåde.Models;

import com.example.programmeringseksamen.Deltagelse.Models.Deltagelse;
import com.example.programmeringseksamen.Sejlbåde.Enum.SejlbaadType;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Sejlbaad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String navn;

    @Enumerated(EnumType.STRING)
    private SejlbaadType baadType;

    @OneToMany(mappedBy = "sejlbaad", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonBackReference
    private List<Deltagelse> deltagelser = new ArrayList<>();
}

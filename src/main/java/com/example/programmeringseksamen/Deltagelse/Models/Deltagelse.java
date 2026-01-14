package com.example.programmeringseksamen.Deltagelse.Models;

import com.example.programmeringseksamen.Kapsejlads.Models.Kapsejlads;
import com.example.programmeringseksamen.Sejlbåde.Models.Sejlbaad;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Deltagelse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int point;
    private int placering;

    @ManyToOne
    @JoinColumn(name = "sejlbaad_id", nullable = false)
    private Sejlbaad sejlbaad;

    @ManyToOne
    @JoinColumn(name = "kapsejlads_id", nullable = false)
    private Kapsejlads kapsejlads;
}
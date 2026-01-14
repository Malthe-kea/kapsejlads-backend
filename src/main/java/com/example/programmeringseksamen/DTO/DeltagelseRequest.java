package com.example.programmeringseksamen.DTO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DeltagelseRequest {

    private Long sejlbaadId;
    private Long kapsejladsId;
    private int point;
    private int placering;

}

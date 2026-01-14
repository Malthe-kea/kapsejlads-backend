package com.example.programmeringseksamen.Sejlbåde.Service;

import com.example.programmeringseksamen.Sejlbåde.Models.Sejlbaad;
import com.example.programmeringseksamen.Sejlbåde.Repository.ISejlbaadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SejlbaadService {

    private final ISejlbaadRepository sejlbaadRepository;

    public SejlbaadService(ISejlbaadRepository sejlbaadRepository){
        this.sejlbaadRepository = sejlbaadRepository;
    }

    public Sejlbaad createSejlbaad(Sejlbaad sejlbaad){
        return sejlbaadRepository.save(sejlbaad);
    }

    public List<Sejlbaad> getAllSejlbaads(){
        return sejlbaadRepository.findAll();
    }

    public void deleteSejlbaad(int id) {
        sejlbaadRepository.deleteById(id);
    }
}

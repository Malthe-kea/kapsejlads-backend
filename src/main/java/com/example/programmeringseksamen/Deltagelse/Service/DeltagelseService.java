package com.example.programmeringseksamen.Deltagelse.Service;

import com.example.programmeringseksamen.Deltagelse.Models.Deltagelse;
import com.example.programmeringseksamen.Deltagelse.Repository.IDeltagelseRepository;
import com.example.programmeringseksamen.Kapsejlads.Models.Kapsejlads;
import com.example.programmeringseksamen.Kapsejlads.Repository.IKapsejladsRepository;
import com.example.programmeringseksamen.Sejlbåde.Models.Sejlbaad;
import com.example.programmeringseksamen.Sejlbåde.Repository.ISejlbaadRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeltagelseService {

    private final IDeltagelseRepository deltagelseRepository;
    private final ISejlbaadRepository sejlbaadRepository;
    private final IKapsejladsRepository kapsejladsRepository;

    public DeltagelseService(
            IDeltagelseRepository deltagelseRepository,
            ISejlbaadRepository sejlbaadRepository,
            IKapsejladsRepository kapsejladsRepository) {
        this.deltagelseRepository = deltagelseRepository;
        this.sejlbaadRepository = sejlbaadRepository;
        this.kapsejladsRepository = kapsejladsRepository;
    }

    // CREATE
    public Deltagelse createDeltagelse(Long sejlbaadId, Long kapsejladsId, int point, int placering) {
        Sejlbaad sejlbaad = sejlbaadRepository.findById(sejlbaadId)
                .orElseThrow(() -> new RuntimeException("Sejlbaad not found"));

        Kapsejlads kapsejlads = kapsejladsRepository.findById(kapsejladsId)
                .orElseThrow(() -> new RuntimeException("Kapsejlads not found"));

        Deltagelse deltagelse = new Deltagelse();
        deltagelse.setSejlbaad(sejlbaad);
        deltagelse.setKapsejlads(kapsejlads);
        deltagelse.setPoint(point);
        deltagelse.setPlacering(placering);

        return deltagelseRepository.save(deltagelse);
    }

    // READ
    public List<Deltagelse> getAll() {
        return deltagelseRepository.findAll();
    }

    public List<Deltagelse> getByKapsejlads(Long kapsejladsId) {
        return deltagelseRepository.findByKapsejladsId(kapsejladsId);
    }

    // UPDATE (rette point)
    public Deltagelse updateDeltagelse(Long id, int point, int placering) {
        Deltagelse d = deltagelseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Deltagelse not found"));

        d.setPoint(point);
        d.setPlacering(placering);

        return deltagelseRepository.save(d);
    }

    // DELETE
    public void deleteDeltagelse(Long id) {
        deltagelseRepository.deleteById(id);
    }

    public List<Deltagelse> getDeltagelserForSejlbaad(Long sejlbaadId) {
        return deltagelseRepository.findBySejlbaadIdOrderByPointAsc(sejlbaadId);
    }

}

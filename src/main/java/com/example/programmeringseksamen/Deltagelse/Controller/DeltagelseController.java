package com.example.programmeringseksamen.Deltagelse.Controller;


import com.example.programmeringseksamen.DTO.DeltagelseRequest;
import com.example.programmeringseksamen.Deltagelse.Models.Deltagelse;
import com.example.programmeringseksamen.Deltagelse.Service.DeltagelseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deltagelser")
@CrossOrigin(origins = "*")
public class DeltagelseController {

    private final DeltagelseService deltagelseService;

    public DeltagelseController(DeltagelseService deltagelseService) {
        this.deltagelseService = deltagelseService;
    }

    // OPRET DELTAGER
    @PostMapping
    public ResponseEntity<Deltagelse> createDeltagelse(@RequestBody DeltagelseRequest request) {
        Deltagelse d = deltagelseService.createDeltagelse(
                request.getSejlbaadId(),
                request.getKapsejladsId(),
                request.getPoint(),
                request.getPlacering()
        );
        return new ResponseEntity<>(d, HttpStatus.CREATED);
    }

    // VIS ALLE DELTAGERE
    @GetMapping
    public List<Deltagelse> getAll() {
        return deltagelseService.getAll();
    }

    // VIS DELTAGERE I EN KAPSEJLADS
    @GetMapping("/kapsejlads/{kapsejladsId}")
    public List<Deltagelse> getByKapsejlads(@PathVariable Long kapsejladsId) {
        return deltagelseService.getByKapsejlads(kapsejladsId);
    }

    // RET POINT / PLACERING
    @PutMapping("/{id}")
    public Deltagelse update(@PathVariable Long id, @RequestBody DeltagelseRequest request) {
        return deltagelseService.updateDeltagelse(id, request.getPoint(), request.getPlacering());
    }

    // SLET DELTAGER
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        deltagelseService.deleteDeltagelse(id);
    }

    @GetMapping("/sejlbaad/{sejlbaadId}")
    public List<Deltagelse> getDeltagelserForSejlbaad(@PathVariable Long sejlbaadId) {
        return deltagelseService.getDeltagelserForSejlbaad(sejlbaadId);
    }

}

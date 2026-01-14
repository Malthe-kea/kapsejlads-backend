package com.example.programmeringseksamen.Kapsejlads.Controller;

import com.example.programmeringseksamen.Kapsejlads.Service.KapsejladsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kapsejladser")
@CrossOrigin(origins = "*")
public class KapsejladsController {

    private final KapsejladsService kapsejladsService;

    public KapsejladsController(KapsejladsService kapsejladsService) {
        this.kapsejladsService = kapsejladsService;
    }

    @PostMapping("/generate/{year}")
    public ResponseEntity<String> generateSeason(@PathVariable int year) {
        kapsejladsService.createSeasonKapsejladser(year);
        return ResponseEntity.ok("Kapsejladser oprettet for sæson " + year);
    }
}

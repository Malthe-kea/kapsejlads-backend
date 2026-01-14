package com.example.programmeringseksamen.Sejlbåde.Controller;


import com.example.programmeringseksamen.Sejlbåde.Models.Sejlbaad;
import com.example.programmeringseksamen.Sejlbåde.Service.SejlbaadService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sejlbaads")
@CrossOrigin(origins = "*")
public class SejlbaadController {

    private final SejlbaadService sejlbaadService;

    public SejlbaadController(SejlbaadService sejlbaadService) {
        this.sejlbaadService = sejlbaadService;
    }

    @PostMapping("")
    public ResponseEntity<Sejlbaad> createSejlBaad(@RequestBody Sejlbaad sejlbaad){
        return new ResponseEntity<>(sejlbaadService.createSejlbaad(sejlbaad), HttpStatus.CREATED);
    }

    @GetMapping("")
    public ResponseEntity<List<Sejlbaad>> getSejlbaads(){
        return new ResponseEntity<List<Sejlbaad>>(sejlbaadService.getAllSejlbaads(), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteSejlbaad(@PathVariable Long id) {
        sejlbaadService.deleteSejlbaad(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sejlbaad> updateSejlbaad(
            @PathVariable Long id,
            @RequestBody Sejlbaad updatedSejlbaad) {

        Sejlbaad sejlbaad = sejlbaadService.updateSejlbaad(id, updatedSejlbaad);
        return new ResponseEntity<>(sejlbaad, HttpStatus.OK);
    }





}

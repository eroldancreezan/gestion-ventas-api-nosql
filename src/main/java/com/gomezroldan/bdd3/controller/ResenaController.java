package com.gomezroldan.bdd3.controller;

import com.gomezroldan.bdd3.model.Resena;
import com.gomezroldan.bdd3.service.ResenaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/resenas")
public class ResenaController {

    private final ResenaService resenaService;

    public ResenaController(ResenaService resenaService) {
        this.resenaService = resenaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Resena crearResena(@Valid @RequestBody Resena resena) {
        return resenaService.crearResena(resena);
    }

    @GetMapping
    public List<Resena> obtenerTodas() {
        return resenaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resena> obtenerPorId(@PathVariable String id) {
        return resenaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resena> actualizarResena(@PathVariable String id, @Valid @RequestBody Resena resenaDetalles) {
        try {
            Resena resenaActualizada = resenaService.actualizarResena(id, resenaDetalles);
            return ResponseEntity.ok(resenaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarResena(@PathVariable String id) {
        resenaService.eliminarResena(id);
    }
}
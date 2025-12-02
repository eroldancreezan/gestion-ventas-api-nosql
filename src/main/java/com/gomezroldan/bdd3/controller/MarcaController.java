package com.gomezroldan.bdd3.controller;

import com.gomezroldan.bdd3.model.Marca;
import com.gomezroldan.bdd3.service.MarcaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Marca crearMarca(@Valid @RequestBody Marca marca) {
        return marcaService.crearMarca(marca);
    }

    @GetMapping
    public List<Marca> obtenerTodas() {
        return marcaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Marca> obtenerPorId(@PathVariable String id) {
        return marcaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Marca> actualizarMarca(@PathVariable String id, @Valid @RequestBody Marca marcaDetalles) {
        try {
            Marca marcaActualizada = marcaService.actualizarMarca(id, marcaDetalles);
            return ResponseEntity.ok(marcaActualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarMarca(@PathVariable String id) {
        marcaService.eliminarMarca(id);
    }
}
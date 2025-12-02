package com.gomezroldan.bdd3.service;

import com.gomezroldan.bdd3.model.Marca;
import com.gomezroldan.bdd3.repository.MarcaRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public Marca crearMarca(Marca marca) {
        return marcaRepository.save(marca);
    }

    public List<Marca> obtenerTodas() {
        return marcaRepository.findAll();
    }

    public Optional<Marca> obtenerPorId(String id) {
        try {
            return marcaRepository.findById(new ObjectId(id));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public Marca actualizarMarca(String id, Marca marcaDetalles) {
        return obtenerPorId(id).map(marcaExistente -> {
            marcaExistente.setNombre(marcaDetalles.getNombre());
            // Usando CamelCase:
            marcaExistente.setPaisOrigen(marcaDetalles.getPaisOrigen());
            marcaExistente.setSitioWeb(marcaDetalles.getSitioWeb());

            return marcaRepository.save(marcaExistente);
        }).orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + id));
    }

    public void eliminarMarca(String id) {
        Optional<Marca> marca = obtenerPorId(id);
        if (marca.isPresent()) {
            marcaRepository.delete(marca.get());
        } else {
            throw new RuntimeException("Marca no encontrada con id: " + id);
        }
    }
}
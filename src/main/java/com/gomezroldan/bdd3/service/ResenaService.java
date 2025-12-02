package com.gomezroldan.bdd3.service;

import com.gomezroldan.bdd3.model.Resena;
import com.gomezroldan.bdd3.repository.ResenaRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ResenaService {

    private final ResenaRepository resenaRepository;

    public ResenaService(ResenaRepository resenaRepository) {
        this.resenaRepository = resenaRepository;
    }

    public Resena crearResena(Resena resena) {
        return resenaRepository.save(resena);
    }

    public List<Resena> obtenerTodas() {
        return resenaRepository.findAll();
    }

    public Optional<Resena> obtenerPorId(String id) {
        try {
            return resenaRepository.findById(new ObjectId(id));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public Resena actualizarResena(String id, Resena resenaDetalles) {
        return obtenerPorId(id).map(resenaExistente -> {
            resenaExistente.setCalificacion(resenaDetalles.getCalificacion());
            resenaExistente.setComentario(resenaDetalles.getComentario());

            // Usando CamelCase
            resenaExistente.setUtilCount(resenaDetalles.getUtilCount());

            return resenaRepository.save(resenaExistente);
        }).orElseThrow(() -> new RuntimeException("Reseña no encontrada con id: " + id));
    }

    public void eliminarResena(String id) {
        Optional<Resena> resena = obtenerPorId(id);
        if (resena.isPresent()) {
            resenaRepository.delete(resena.get());
        } else {
            throw new RuntimeException("Reseña no encontrada con id: " + id);
        }
    }
}
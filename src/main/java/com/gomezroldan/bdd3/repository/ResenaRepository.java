package com.gomezroldan.bdd3.repository;

import com.gomezroldan.bdd3.model.Resena;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ResenaRepository extends MongoRepository<Resena, ObjectId> {
    List<Resena> findByProductoId(ObjectId productoId);
    List<Resena> findByClienteId(ObjectId clienteId);
    List<Resena> findByCalificacionGreaterThanEqual(Integer calificacion);
}
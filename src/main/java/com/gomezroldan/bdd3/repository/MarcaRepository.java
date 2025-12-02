package com.gomezroldan.bdd3.repository;

import com.gomezroldan.bdd3.model.Marca;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MarcaRepository extends MongoRepository<Marca, ObjectId> {
    List<Marca> findByPaisOrigenIgnoreCase(String pais);
}
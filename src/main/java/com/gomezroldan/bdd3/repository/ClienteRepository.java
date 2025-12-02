package com.gomezroldan.bdd3.repository;

import com.gomezroldan.bdd3.model.Cliente;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClienteRepository extends MongoRepository<Cliente, ObjectId> {
    List<Cliente> findByNombreCompletoContainingIgnoreCase(String nombreCompleto);
    List<Cliente> findByDireccionEnvioCiudad(String ciudad); // Usa el campo limpio
}
package com.gomezroldan.bdd3.repository;

import com.gomezroldan.bdd3.model.Proveedor;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProveedorRepository extends MongoRepository<Proveedor, ObjectId> {
    List<Proveedor> findByEmpresaContainingIgnoreCase(String empresa);
    List<Proveedor> findByPaisIgnoreCase(String pais);
}
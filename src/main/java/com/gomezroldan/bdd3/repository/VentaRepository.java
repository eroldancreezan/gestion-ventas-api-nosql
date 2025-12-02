package com.gomezroldan.bdd3.repository;

import com.gomezroldan.bdd3.model.Venta;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;

@Repository
public interface VentaRepository extends MongoRepository<Venta, ObjectId> {
    List<Venta> findByClienteId(ObjectId clienteId);
    List<Venta> findByEstadoIgnoreCase(String estado);
    List<Venta> findByFechaVentaBetween(Date fechaInicio, Date fechaFin);
}
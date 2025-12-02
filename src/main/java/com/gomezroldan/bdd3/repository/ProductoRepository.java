package com.gomezroldan.bdd3.repository;

import com.gomezroldan.bdd3.model.Producto;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoRepository extends MongoRepository<Producto, ObjectId> {
    List<Producto> findByArticuloContainingIgnoreCase(String articulo);
    List<Producto> findByMarcaNombre(String nombreMarca);

    // Consulta corregida para comparar campos
    @Query("{ 'stock' : { $lt: '$stock_minimo' } }")
    List<Producto> findProductosConStockBajo();
}
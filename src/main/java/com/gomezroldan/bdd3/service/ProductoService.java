package com.gomezroldan.bdd3.service;

import com.gomezroldan.bdd3.model.Producto;
import com.gomezroldan.bdd3.repository.ProductoRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(String id) {
        try {
            return productoRepository.findById(new ObjectId(id));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public Producto actualizarProducto(String id, Producto productoDetalles) {
        return obtenerPorId(id).map(productoExistente -> {
            productoExistente.setArticulo(productoDetalles.getArticulo());
            productoExistente.setDescripcion(productoDetalles.getDescripcion());
            productoExistente.setStock(productoDetalles.getStock());

            // Usando CamelCase
            productoExistente.setPrecioBaseCompra(productoDetalles.getPrecioBaseCompra());
            productoExistente.setPrecioVentaFinal(productoDetalles.getPrecioVentaFinal());
            productoExistente.setIvaPorcentaje(productoDetalles.getIvaPorcentaje());
            productoExistente.setStockMinimo(productoDetalles.getStockMinimo());

            productoExistente.setCategoria(productoDetalles.getCategoria());
            productoExistente.setCodigos(productoDetalles.getCodigos());
            productoExistente.setMarca(productoDetalles.getMarca());
            productoExistente.setProveedor(productoDetalles.getProveedor());

            return productoRepository.save(productoExistente);
        }).orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }

    public void eliminarProducto(String id) {
        Optional<Producto> producto = obtenerPorId(id);
        if (producto.isPresent()) {
            productoRepository.delete(producto.get());
        } else {
            throw new RuntimeException("Producto no encontrado con id: " + id);
        }
    }
}
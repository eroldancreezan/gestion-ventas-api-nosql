package com.gomezroldan.bdd3.service;

import com.gomezroldan.bdd3.model.Venta;
import com.gomezroldan.bdd3.repository.VentaRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public Venta crearVenta(Venta venta) {
        return ventaRepository.save(venta);
    }

    public List<Venta> obtenerTodas() {
        return ventaRepository.findAll();
    }

    public Optional<Venta> obtenerPorId(String id) {
        try {
            return ventaRepository.findById(new ObjectId(id));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public Venta actualizarVenta(String id, Venta ventaDetalles) {
        return obtenerPorId(id).map(ventaExistente -> {
            ventaExistente.setEstado(ventaDetalles.getEstado());

            // Usando CamelCase
            ventaExistente.setClienteId(ventaDetalles.getClienteId());
            ventaExistente.setClienteNombre(ventaDetalles.getClienteNombre());
            ventaExistente.setFechaVenta(ventaDetalles.getFechaVenta());
            ventaExistente.setMetodoPago(ventaDetalles.getMetodoPago());
            ventaExistente.setTotalNeto(ventaDetalles.getTotalNeto());
            ventaExistente.setTotalIva(ventaDetalles.getTotalIva());
            ventaExistente.setTotalFinal(ventaDetalles.getTotalFinal());
            ventaExistente.setItemsVendidos(ventaDetalles.getItemsVendidos());

            return ventaRepository.save(ventaExistente);
        }).orElseThrow(() -> new RuntimeException("Venta no encontrada con id: " + id));
    }

    public void eliminarVenta(String id) {
        Optional<Venta> venta = obtenerPorId(id);
        if (venta.isPresent()) {
            ventaRepository.delete(venta.get());
        } else {
            throw new RuntimeException("Venta no encontrada con id: " + id);
        }
    }
}
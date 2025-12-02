package com.gomezroldan.bdd3.service;

import com.gomezroldan.bdd3.model.Proveedor;
import com.gomezroldan.bdd3.repository.ProveedorRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorService(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    public Proveedor crearProveedor(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    public List<Proveedor> obtenerTodos() {
        return proveedorRepository.findAll();
    }

    public Optional<Proveedor> obtenerPorId(String id) {
        try {
            return proveedorRepository.findById(new ObjectId(id));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public Proveedor actualizarProveedor(String id, Proveedor proveedorDetalles) {
        return obtenerPorId(id).map(proveedorExistente -> {
            proveedorExistente.setEmpresa(proveedorDetalles.getEmpresa());
            proveedorExistente.setContacto(proveedorDetalles.getContacto());
            proveedorExistente.setEmail(proveedorDetalles.getEmail());
            proveedorExistente.setPais(proveedorDetalles.getPais());

            return proveedorRepository.save(proveedorExistente);
        }).orElseThrow(() -> new RuntimeException("Proveedor no encontrado con id: " + id));
    }

    public void eliminarProveedor(String id) {
        Optional<Proveedor> proveedor = obtenerPorId(id);
        if (proveedor.isPresent()) {
            proveedorRepository.delete(proveedor.get());
        } else {
            throw new RuntimeException("Proveedor no encontrado con id: " + id);
        }
    }
}
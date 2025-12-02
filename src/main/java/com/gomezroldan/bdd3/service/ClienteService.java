package com.gomezroldan.bdd3.service;

import com.gomezroldan.bdd3.model.Cliente;
import com.gomezroldan.bdd3.repository.ClienteRepository;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente crearCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }
    public Optional<Cliente> obtenerPorId(String id) {
        try {
            return clienteRepository.findById(new ObjectId(id));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public Cliente actualizarCliente(String id, Cliente clienteDetalles) {
        return obtenerPorId(id).map(clienteExistente -> {
            // Usa los nuevos getters/setters en CamelCase
            clienteExistente.setNombreCompleto(clienteDetalles.getNombreCompleto());
            clienteExistente.setEmail(clienteDetalles.getEmail());
            clienteExistente.setTelefono(clienteDetalles.getTelefono());

            if (clienteDetalles.getDireccionEnvio() != null) {
                clienteExistente.setDireccionEnvio(clienteDetalles.getDireccionEnvio());
            }

            return clienteRepository.save(clienteExistente);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
    }

    public void eliminarCliente(String id) {
        Optional<Cliente> cliente = obtenerPorId(id);
        if (cliente.isPresent()) {
            clienteRepository.delete(cliente.get());
        } else {
            throw new RuntimeException("Cliente no encontrado con id: " + id);
        }
    }
}
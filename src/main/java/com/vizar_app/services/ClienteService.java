package com.vizar_app.services;

import com.vizar_app.entities.Cliente;
import com.vizar_app.repositories.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public List<Cliente> buscar(String texto) {
        return clienteRepository.findByDniContainingOrApellidosContainingIgnoreCase(texto, texto);
    }

    public Cliente obtenerPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + id));
    }

    public Cliente crear(Cliente cliente) {
        if (clienteRepository.existsByDni(cliente.getDni())) {
            throw new RuntimeException("Ya existe un cliente registrado con el DNI: " + cliente.getDni());
        }
        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Long id, Cliente datos) {
        Cliente existente = obtenerPorId(id);
        existente.setDni(datos.getDni());
        existente.setNombres(datos.getNombres());
        existente.setApellidos(datos.getApellidos());
        existente.setTelefono(datos.getTelefono());
        existente.setCorreo(datos.getCorreo());
        return clienteRepository.save(existente);
    }

    public void eliminar(Long id) {
        Cliente existente = obtenerPorId(id);
        clienteRepository.delete(existente);
    }
}

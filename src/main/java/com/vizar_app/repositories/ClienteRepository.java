package com.vizar_app.repositories;

import com.vizar_app.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    List<Cliente> findByDniContainingOrApellidosContainingIgnoreCase(String dni, String apellidos);
    boolean existsByDni(String dni);
}

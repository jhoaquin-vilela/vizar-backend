package com.vizar_app.repositories;

import com.vizar_app.entities.Montura;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MonturaRepository extends JpaRepository<Montura, Long> {
    List<Montura> findByMarcaContainingIgnoreCaseOrCodigoContainingIgnoreCase(String marca, String codigo);
    boolean existsByCodigo(String codigo);
}

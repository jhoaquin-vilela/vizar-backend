package com.vizar_app.repositories;

import com.vizar_app.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByClienteIdOrderByFechaRegistroDesc(Long clienteId);
    List<Pedido> findByEstado(String estado);
}

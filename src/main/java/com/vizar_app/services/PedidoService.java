package com.vizar_app.services;

import com.vizar_app.dtos.PedidoRequest;
import com.vizar_app.entities.Cliente;
import com.vizar_app.entities.Montura;
import com.vizar_app.entities.Pedido;
import com.vizar_app.exceptions.StockInsuficienteException;
import com.vizar_app.repositories.ClienteRepository;
import com.vizar_app.repositories.MonturaRepository;
import com.vizar_app.repositories.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final MonturaRepository monturaRepository;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));
    }

    public List<Pedido> listarPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteIdOrderByFechaRegistroDesc(clienteId);
    }

    public List<Pedido> listarPorEstado(String estado) {
        return pedidoRepository.findByEstado(estado);
    }

    public void eliminar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException("Pedido no encontrado con ID: " + id);
        }
        pedidoRepository.deleteById(id);
    }


    @Transactional
    public Pedido crear(PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + request.getClienteId()));

        Montura montura = monturaRepository.findById(request.getMonturaId())
                .orElseThrow(() -> new RuntimeException("Montura no encontrada con ID: " + request.getMonturaId()));

        if (montura.getStock() <= 0) {
            throw new StockInsuficienteException("Sin stock disponible para la montura: " + montura.getMarca() + " " + montura.getModelo());
        }

        // Descontar 1 unidad del inventario
        montura.setStock(montura.getStock() - 1);
        monturaRepository.save(montura);

        BigDecimal precioMontura = montura.getPrecioVenta();
        BigDecimal total = precioMontura.add(request.getPrecioLunas());
        BigDecimal saldo = total.subtract(request.getAdelanto());

        if (saldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("El adelanto no puede ser mayor al total del pedido");
        }

        Pedido pedido = new Pedido();
        pedido.setCodigoOrden("ORD-" + Year.now().getValue() + "-" + String.format("%03d", pedidoRepository.count() + 1));
        pedido.setFechaEntregaEstimada(request.getFechaEntregaEstimada());
        pedido.setCliente(cliente);
        pedido.setMontura(montura);
        pedido.setOdEsfera(request.getOdEsfera());
        pedido.setOdCilindro(request.getOdCilindro());
        pedido.setOdEje(request.getOdEje());
        pedido.setOiEsfera(request.getOiEsfera());
        pedido.setOiCilindro(request.getOiCilindro());
        pedido.setOiEje(request.getOiEje());
        pedido.setDip(request.getDip());
        pedido.setTipoLuna(request.getTipoLuna());
        pedido.setObservaciones(request.getObservaciones());
        pedido.setPrecioMontura(precioMontura);
        pedido.setPrecioLunas(request.getPrecioLunas());
        pedido.setTotal(total);
        pedido.setAdelanto(request.getAdelanto());
        pedido.setSaldo(saldo);
        pedido.setEstado("PENDIENTE");

        return pedidoRepository.save(pedido);
    }

    @Transactional
    public Pedido cambiarEstado(Long id, String nuevoEstado) {
        Pedido pedido = obtenerPorId(id);

        // Si se anula un pedido que no estaba anulado, devolver 1 unidad al stock
        if ("ANULADO".equalsIgnoreCase(nuevoEstado) && !"ANULADO".equalsIgnoreCase(pedido.getEstado())) {
            Montura montura = pedido.getMontura();
            montura.setStock(montura.getStock() + 1);
            monturaRepository.save(montura);
        }

        pedido.setEstado(nuevoEstado.toUpperCase());
        return pedidoRepository.save(pedido);
    }
}

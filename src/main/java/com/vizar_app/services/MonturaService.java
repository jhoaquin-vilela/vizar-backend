package com.vizar_app.services;

import com.vizar_app.entities.Montura;
import com.vizar_app.repositories.MonturaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MonturaService {

    private final MonturaRepository monturaRepository;

    public List<Montura> listarTodas() {
        return monturaRepository.findAll();
    }

    public List<Montura> buscar(String texto) {
        return monturaRepository.findByMarcaContainingIgnoreCaseOrCodigoContainingIgnoreCase(texto, texto);
    }

    public Montura obtenerPorId(Long id) {
        return monturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Montura no encontrada con ID: " + id));
    }

    public Montura crear(Montura montura) {
        if (monturaRepository.existsByCodigo(montura.getCodigo())) {
            throw new RuntimeException("Ya existe una montura con el código: " + montura.getCodigo());
        }
        return monturaRepository.save(montura);
    }

    public Montura actualizar(Long id, Montura datos) {
        Montura existente = obtenerPorId(id);
        existente.setCodigo(datos.getCodigo());
        existente.setMarca(datos.getMarca());
        existente.setModelo(datos.getModelo());
        existente.setMaterial(datos.getMaterial());
        existente.setGenero(datos.getGenero());
        existente.setColor(datos.getColor());
        existente.setPrecioVenta(datos.getPrecioVenta());
        existente.setStock(datos.getStock());
        existente.setStockMinimo(datos.getStockMinimo());
        existente.setActivo(datos.getActivo());
        return monturaRepository.save(existente);
    }

    public void eliminar(Long id) {
        Montura existente = obtenerPorId(id);
        monturaRepository.delete(existente);
    }
}

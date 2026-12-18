package com.vizar_app.controllers;

import com.vizar_app.entities.Montura;
import com.vizar_app.services.MonturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/monturas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class MonturaController {

    private final MonturaService monturaService;

    @GetMapping
    public ResponseEntity<List<Montura>> listar(@RequestParam(required = false) String q) {
        if (q != null && !q.isBlank()) {
            return ResponseEntity.ok(monturaService.buscar(q));
        }
        return ResponseEntity.ok(monturaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Montura> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(monturaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Montura> crear(@RequestBody Montura montura) {
        return ResponseEntity.status(HttpStatus.CREATED).body(monturaService.crear(montura));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Montura> actualizar(@PathVariable Long id, @RequestBody Montura montura) {
        return ResponseEntity.ok(monturaService.actualizar(id, montura));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        monturaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

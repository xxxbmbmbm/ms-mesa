package com.pub.mesa.controller;

import com.pub.mesa.dto.MesaDTO;
import com.pub.mesa.service.MesaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mesas")
@RequiredArgsConstructor
public class MesaController {

    private final MesaService mesaService;

    @GetMapping
    public ResponseEntity<List<MesaDTO.Response>> listarTodas() {
        return ResponseEntity.ok(mesaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MesaDTO.Response> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(mesaService.obtenerPorId(id));
    }

    @GetMapping("/disponibles")
    public ResponseEntity<List<MesaDTO.Response>> obtenerDisponibles() {
        return ResponseEntity.ok(mesaService.obtenerDisponibles());
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<MesaDTO.Response>> obtenerPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(mesaService.obtenerPorEstado(estado));
    }

    @GetMapping("/{id}/existe")
    public ResponseEntity<Boolean> existePorId(@PathVariable Long id) {
        return ResponseEntity.ok(mesaService.existePorId(id));
    }

    @PostMapping
    public ResponseEntity<MesaDTO.Response> crear(@Valid @RequestBody MesaDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mesaService.crear(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MesaDTO.Response> actualizar(@PathVariable Long id,
            @Valid @RequestBody MesaDTO.Request dto) {
        return ResponseEntity.ok(mesaService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<MesaDTO.Response> cambiarEstado(@PathVariable Long id,
            @RequestParam String estado) {
        return ResponseEntity.ok(mesaService.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        mesaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

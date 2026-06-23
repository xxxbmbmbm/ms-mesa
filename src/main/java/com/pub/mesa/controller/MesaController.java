package com.pub.mesa.controller;

import com.pub.mesa.dto.MesaDTO;
import com.pub.mesa.service.MesaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api/mesas")
@RequiredArgsConstructor
@Tag(name = "Mesas", description = "Todas las operaciones relacionadas a las mesas y su base de datos.")
public class MesaController {

    private final MesaService mesaService;

    @GetMapping
    @Operation(summary = "Listar mesas", description = "Enlista todos las mesas.")
    public ResponseEntity<CollectionModel<EntityModel<MesaDTO.Response>>> listarTodas() {
        List<EntityModel<MesaDTO.Response>> mesas = mesaService.listarTodas()
                .stream()
                .map(this::toModel)
                .collect(Collectors.toList());

        Link selfLink = linkTo(methodOn(MesaController.class).listarTodas()).withSelfRel();
        return ResponseEntity.ok(CollectionModel.of(mesas, selfLink));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Mesa por ID", description = "Muestra los datos de una mesa segun su ID.")
    public ResponseEntity<EntityModel<MesaDTO.Response>> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(toModel(mesaService.obtenerPorId(id)));
    }

    private EntityModel<MesaDTO.Response> toModel(MesaDTO.Response mesa) {
        return EntityModel.of(mesa,
                linkTo(methodOn(MesaController.class).obtenerPorId(mesa.getIdMesa())).withSelfRel(),
                linkTo(methodOn(MesaController.class).listarTodas()).withRel("mesas"));
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Mesas disponibles", description = "Muestra las mesas disponibles.")
    public ResponseEntity<List<MesaDTO.Response>> obtenerDisponibles() {
        return ResponseEntity.ok(mesaService.obtenerDisponibles());
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Mesa por estado", description = "Muestra las mesas segun el estado.")
    public ResponseEntity<List<MesaDTO.Response>> obtenerPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(mesaService.obtenerPorEstado(estado));
    }

    @GetMapping("/{id}/existe")
    @Operation(summary = "Existe mesa por ID", description = "Retorna verdadero o falso segun exista o no la mesa segun el ID.")
    public ResponseEntity<Boolean> existePorId(@PathVariable Long id) {
        return ResponseEntity.ok(mesaService.existePorId(id));
    }

    @PostMapping
    @Operation(summary = "Agregar mesa", description = "Agrega una mesa.")
    public ResponseEntity<MesaDTO.Response> crear(@Valid @RequestBody MesaDTO.Request dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(mesaService.crear(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar mesa por ID", description = "Actualiza los datos de una mesa segun su ID.")
    public ResponseEntity<MesaDTO.Response> actualizar(@PathVariable Long id,
            @Valid @RequestBody MesaDTO.Request dto) {
        return ResponseEntity.ok(mesaService.actualizar(id, dto));
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar estado mesa por ID", description = "Cambia el estado de una mesa segun su ID.")
    public ResponseEntity<MesaDTO.Response> cambiarEstado(@PathVariable Long id,
            @RequestParam String estado) {
        return ResponseEntity.ok(mesaService.cambiarEstado(id, estado));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar mesa", description = "Elimina una mesa segun su ID.")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        mesaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}

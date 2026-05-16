package com.pub.mesa.service;

import com.pub.mesa.dto.MesaDTO;
import com.pub.mesa.model.Mesa;
import com.pub.mesa.repository.MesaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MesaService {

    private final MesaRepository mesaRepository;

    public List<MesaDTO.Response> listarTodas() {
        return mesaRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public MesaDTO.Response obtenerPorId(Long id) {
        return toResponse(buscarPorId(id));
    }

    public List<MesaDTO.Response> obtenerDisponibles() {
        return mesaRepository.findByEstado("DISPONIBLE").stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<MesaDTO.Response> obtenerPorEstado(String estado) {
        return mesaRepository.findByEstado(estado.toUpperCase()).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public MesaDTO.Response crear(MesaDTO.Request dto) {
        if (mesaRepository.existsByNumeroMesa(dto.getNumeroMesa())) {
            throw new IllegalArgumentException("Ya existe la mesa número: " + dto.getNumeroMesa());
        }
        Mesa mesa = Mesa.builder()
                .numeroMesa(dto.getNumeroMesa())
                .capacidad(dto.getCapacidad())
                .estado(dto.getEstado().toUpperCase())
                .ubicacion(dto.getUbicacion())
                .build();
        return toResponse(mesaRepository.save(mesa));
    }

    public MesaDTO.Response actualizar(Long id, MesaDTO.Request dto) {
        Mesa mesa = buscarPorId(id);
        if (!mesa.getNumeroMesa().equals(dto.getNumeroMesa())
                && mesaRepository.existsByNumeroMesa(dto.getNumeroMesa())) {
            throw new IllegalArgumentException("Ya existe la mesa número: " + dto.getNumeroMesa());
        }
        mesa.setNumeroMesa(dto.getNumeroMesa());
        mesa.setCapacidad(dto.getCapacidad());
        mesa.setEstado(dto.getEstado().toUpperCase());
        mesa.setUbicacion(dto.getUbicacion());
        return toResponse(mesaRepository.save(mesa));
    }

    public MesaDTO.Response cambiarEstado(Long id, String estado) {
        Mesa mesa = buscarPorId(id);
        mesa.setEstado(estado.toUpperCase());
        return toResponse(mesaRepository.save(mesa));
    }

    public void eliminar(Long id) {
        buscarPorId(id);
        mesaRepository.deleteById(id);
    }

    public boolean existePorId(Long id) {
        return mesaRepository.existsById(id);
    }

    private Mesa buscarPorId(Long id) {
        return mesaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Mesa con ID " + id + " no encontrada"));
    }

    private MesaDTO.Response toResponse(Mesa m) {
        return MesaDTO.Response.builder()
                .idMesa(m.getIdMesa())
                .numeroMesa(m.getNumeroMesa())
                .capacidad(m.getCapacidad())
                .estado(m.getEstado())
                .ubicacion(m.getUbicacion())
                .build();
    }
}

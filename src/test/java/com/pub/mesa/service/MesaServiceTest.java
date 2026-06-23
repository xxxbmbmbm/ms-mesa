package com.pub.mesa.service;

import com.pub.mesa.dto.MesaDTO;
import com.pub.mesa.model.Mesa;
import com.pub.mesa.repository.MesaRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Pruebas unitarias de MesaService usando JUnit 5 + Mockito.
 * Los datos de prueba se generan dinámicamente con Datafaker.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("MesaService - pruebas unitarias")
class MesaServiceTest {

    @Mock
    private MesaRepository mesaRepository;

    @InjectMocks
    private MesaService mesaService;

    private final Faker faker = new Faker();

    private MesaDTO.Request requestDePrueba;
    private Mesa mesaDePrueba;

    @BeforeEach
    void setUp() {
        Integer numero = faker.number().numberBetween(1, 100);
        Integer capacidad = faker.number().numberBetween(2, 12);
        String ubicacion = faker.address().streetName();

        requestDePrueba = MesaDTO.Request.builder()
                .numeroMesa(numero)
                .capacidad(capacidad)
                .estado("DISPONIBLE")
                .ubicacion(ubicacion)
                .build();

        mesaDePrueba = Mesa.builder()
                .idMesa(1L)
                .numeroMesa(numero)
                .capacidad(capacidad)
                .estado("DISPONIBLE")
                .ubicacion(ubicacion)
                .build();
    }

    @Test
    @DisplayName("Debe crear una mesa cuando el número no existe")
    void crear_DeberiaGuardarMesa_CuandoNumeroNoExiste() {
        when(mesaRepository.existsByNumeroMesa(requestDePrueba.getNumeroMesa())).thenReturn(false);
        when(mesaRepository.save(any(Mesa.class))).thenReturn(mesaDePrueba);

        MesaDTO.Response respuesta = mesaService.crear(requestDePrueba);

        assertThat(respuesta).isNotNull();
        assertThat(respuesta.getNumeroMesa()).isEqualTo(requestDePrueba.getNumeroMesa());
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el número de mesa ya existe")
    void crear_DeberiaLanzarExcepcion_CuandoNumeroYaExiste() {
        when(mesaRepository.existsByNumeroMesa(requestDePrueba.getNumeroMesa())).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> mesaService.crear(requestDePrueba));
    }

    @Test
    @DisplayName("Debe retornar la mesa cuando el ID existe")
    void obtenerPorId_DeberiaRetornarMesa_CuandoExiste() {
        when(mesaRepository.findById(1L)).thenReturn(Optional.of(mesaDePrueba));

        MesaDTO.Response respuesta = mesaService.obtenerPorId(1L);

        assertThat(respuesta.getIdMesa()).isEqualTo(1L);
        assertThat(respuesta.getUbicacion()).isEqualTo(mesaDePrueba.getUbicacion());
    }

    @Test
    @DisplayName("Debe listar todas las mesas registradas")
    void listarTodas_DeberiaRetornarListaDeMesas() {
        when(mesaRepository.findAll()).thenReturn(List.of(mesaDePrueba));

        List<MesaDTO.Response> resultado = mesaService.listarTodas();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNumeroMesa()).isEqualTo(mesaDePrueba.getNumeroMesa());
    }
}

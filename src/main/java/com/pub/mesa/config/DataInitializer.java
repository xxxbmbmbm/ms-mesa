package com.pub.mesa.config;

import com.pub.mesa.model.Mesa;
import com.pub.mesa.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor

public class DataInitializer implements CommandLineRunner {

    private final MesaRepository repository;

    @Override
    public void run(String...args){
        if (repository.count() > 0){
            log.info(">>> Mesas cargadas. Omite la inicializacion. <<<");
            return;
        }
        log.info(">>> Cargando mesas iniciales. <<<");
        repository.save(new Mesa(null, 1, 4, "DISPONIBLE", "Esquina al lado de la ventana."));
        repository.save(new Mesa(null, 2, 6, "DISPONIBLE", "Centro Izquierda."));
        repository.save(new Mesa(null, 3, 8, "DISPONIBLE", "Patio."));
        repository.save(new Mesa(null, 4, 10, "DISPONIBLE", "Mesa de centro"));
        repository.save(new Mesa(null, 5, 12, "DISPONIBLE", "Al lado de la estufa."));
        repository.save(new Mesa(null, 6, 2, "DISPONIBLE", "Entrada principal."));
        repository.save(new Mesa(null, 7, 2, "DISPONIBLE", "Entrada secundaria."));
        repository.save(new Mesa(null, 8, 4, "DISPONIBLE", "Ventana opuesta a la entrada."));
        repository.save(new Mesa(null, 9, 6, "DISPONIBLE", "Salon privado."));
        repository.save(new Mesa(null, 10, 15, "DISPONIBLE", "Salon ejecutivo."));
    }
}
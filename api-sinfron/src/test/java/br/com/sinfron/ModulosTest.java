package br.com.sinfron;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ModulosTest {

    private final ApplicationModules modulos = ApplicationModules.of(SinfronApplication.class);

    @Test
    void osModulosRespeitamOsLimites() {
        modulos.verify();
    }

    @Test
    void existemOs13ModulosEOCompartilhado() {
        assertEquals(14, modulos.stream().count());
    }
}

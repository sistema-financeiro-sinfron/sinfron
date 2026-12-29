package br.com.sinfron;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.mysql.MySQLContainer;

/** Liga o sistema inteiro com um MySQL de verdade, criado só para o teste. */
@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
class SinfronApplicationTest {

    @Container
    @ServiceConnection
    static final MySQLContainer BANCO = new MySQLContainer("mysql:9.7");

    @Autowired
    private MockMvcTester api;

    @Test
    void oSistemaLigaEConversaComOBanco() {
        assertThat(api.get().uri("/actuator/health"))
                .hasStatusOk()
                .bodyJson().extractingPath("$.status").isEqualTo("DESLIGADO");
    }

    @Test
    void quemNaoEntrouNaoAcessaOsDados() {
        assertThat(api.get().uri("/lancamentos")).hasStatus(HttpStatus.UNAUTHORIZED);
    }

    @Test
    void oSwaggerFicaDesligadoForaDoComputadorDeQuemPrograma() {
        assertThat(api.get().uri("/v3/api-docs")).hasStatus(HttpStatus.NOT_FOUND);
    }
}

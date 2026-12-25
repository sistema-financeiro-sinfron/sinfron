package br.com.sinfron.acesso;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.CsrfConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

/** Diz o que é aberto e o que exige login. O login em si entra com o EPIC-12. */
@Configuration
class SegurancaConfig {

    private static final String[] ABERTOS = {
        "/actuator/health", "/swagger-ui.html", "/swagger-ui/**", "/v3/api-docs/**", "/error"
    };

    @Bean
    SecurityFilterChain filtros(HttpSecurity http) {
        return http
                .authorizeHttpRequests(pedidos -> pedidos
                        .requestMatchers(ABERTOS).permitAll()
                        .anyRequest().authenticated())
                .csrf(CsrfConfigurer::spa)
                .exceptionHandling(erros -> erros
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)))
                .build();
    }
}

package com.devtrack.config;

import com.devtrack.application.ports.in.AtualizarCardUseCase;
import com.devtrack.application.ports.in.BuscarCardsUseCase;
import com.devtrack.application.ports.in.CadastrarCardUseCase;
import com.devtrack.application.ports.in.ExcluirCardUseCase;
import com.devtrack.application.ports.in.HomologarCardUseCase;
import com.devtrack.application.ports.out.CardAlteracaoRepositoryPort;
import com.devtrack.application.ports.out.CardRepositoryPort;
import com.devtrack.application.service.AtualizarCardService;
import com.devtrack.application.service.BuscarCardsService;
import com.devtrack.application.service.CadastrarCardService;
import com.devtrack.application.service.ExcluirCardService;
import com.devtrack.application.service.HomologarCardService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Liga as portas aos serviços de aplicação sem acoplar o núcleo ao Spring. */
@Configuration
public class BeanConfiguration {

    @Bean
    CadastrarCardUseCase cadastrarCardUseCase(CardRepositoryPort cards, CardAlteracaoRepositoryPort alteracoes) {
        return new CadastrarCardService(cards, alteracoes);
    }

    @Bean
    ExcluirCardUseCase excluirCardUseCase(CardRepositoryPort cards) {
        return new ExcluirCardService(cards);
    }

    @Bean
    AtualizarCardUseCase atualizarCardUseCase(CardRepositoryPort cards, CardAlteracaoRepositoryPort alteracoes) {
        return new AtualizarCardService(cards, alteracoes);
    }

    @Bean
    BuscarCardsUseCase buscarCardsUseCase(CardRepositoryPort cards, CardAlteracaoRepositoryPort alteracoes) {
        return new BuscarCardsService(cards, alteracoes);
    }

    @Bean
    HomologarCardUseCase homologarCardUseCase(CardRepositoryPort cards, CardAlteracaoRepositoryPort alteracoes) {
        return new HomologarCardService(cards, alteracoes);
    }

    @Bean
    WebMvcConfigurer corsConfigurer(@Value("${app.cors.allowed-origins}") String[] origins) {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**").allowedOrigins(origins)
                        .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS");
            }
        };
    }
}

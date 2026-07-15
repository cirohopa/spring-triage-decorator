package com.dio.desafio_gof.triagem.config;

import com.dio.desafio_gof.triagem.core.decorator.NotificadorTelegram_Decorator;
import com.dio.desafio_gof.triagem.core.decorator.ProcessadorBase;
import com.dio.desafio_gof.triagem.core.decorator.ProcessadorTicket;
import com.dio.desafio_gof.triagem.core.decorator.TriagemIA_Decorator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DecoratorConfig {

    @Bean
    public ProcessadorTicket processadorCompleto() {
        // A ordem de execução será de fora para dentro.
        // O Notificador envolve a IA, que envolve a Base.
        ProcessadorTicket base = new ProcessadorBase();
        ProcessadorTicket triagem = new TriagemIA_Decorator(base);
        return new NotificadorTelegram_Decorator(triagem);
    }
}
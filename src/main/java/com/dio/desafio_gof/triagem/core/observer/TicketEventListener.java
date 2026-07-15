package com.dio.desafio_gof.triagem.core.observer;

import com.dio.desafio_gof.triagem.core.decorator.ProcessadorTicket;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TicketEventListener {

    // O Spring injeta automaticamente o @Bean que criamos na config
    private final ProcessadorTicket processadorCompleto;

    @EventListener
    public void onTicketRecebido(TicketRecebidoEvent event) {
        // Dispara a cadeia de decorators
        processadorCompleto.processar(event.getTicket());
    }
}
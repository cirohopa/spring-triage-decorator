package com.dio.desafio_gof.triagem.controller;

import com.dio.desafio_gof.triagem.core.model.Ticket;
import com.dio.desafio_gof.triagem.core.observer.TicketRecebidoEvent;
import com.dio.desafio_gof.triagem.dto.MensagemDto;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhook")
@RequiredArgsConstructor
public class WebhookController {

    private final ApplicationEventPublisher eventPublisher;

    @PostMapping("/entrada")
    public ResponseEntity<String> receberMensagem(@RequestBody MensagemDto dto) {
        Ticket novoTicket = new Ticket(dto.texto(), dto.usuario());

        // O controlador não faz ideia de como o ticket é processado. Ele só grita que chegou.
        eventPublisher.publishEvent(new TicketRecebidoEvent(this, novoTicket));

        return ResponseEntity.ok("Mensagem recebida e em processamento.");
    }
}
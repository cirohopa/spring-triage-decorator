package com.dio.desafio_gof.triagem.core.decorator;

import com.dio.desafio_gof.triagem.core.model.StatusTicket;
import com.dio.desafio_gof.triagem.core.model.Ticket;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ProcessadorBase implements ProcessadorTicket {
    @Override
    public Ticket processar(Ticket ticket) {
        ticket.setStatus(StatusTicket.FINALIZADO); // Usando o seu Enum
        log.info("[BASE] Ticket salvo no banco de dados. ID: {}", ticket.getId());
        return ticket;
    }
}
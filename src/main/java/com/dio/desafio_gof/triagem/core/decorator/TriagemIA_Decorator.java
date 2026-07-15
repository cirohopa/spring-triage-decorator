package com.dio.desafio_gof.triagem.core.decorator;

import com.dio.desafio_gof.triagem.core.model.Prioridade;
import com.dio.desafio_gof.triagem.core.model.Ticket;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class TriagemIA_Decorator extends ProcessadorDecorator {

    public TriagemIA_Decorator(ProcessadorTicket proximoProcessador) {
        super(proximoProcessador);
    }

    // ... imports omitidos ...
    @Override
    public Ticket processar(Ticket ticket) {
        log.info("[IA] Analisando o conteúdo do ticket...");

        if (ticket.getTextoOriginal().toLowerCase().contains("urgente")) {
            ticket.setPrioridade(Prioridade.URGENTE); // Usando o seu Enum
            ticket.setCategoria("SUPORTE_CRITICO");
        } else {
            ticket.setCategoria("DUVIDA_GERAL");
        }

        return super.processar(ticket);
    }
}
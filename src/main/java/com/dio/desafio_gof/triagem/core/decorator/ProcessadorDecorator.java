package com.dio.desafio_gof.triagem.core.decorator;

import com.dio.desafio_gof.triagem.core.model.Ticket;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class ProcessadorDecorator implements ProcessadorTicket {
    private final ProcessadorTicket proximoProcessador;

    @Override
    public Ticket processar(Ticket ticket) {
        return proximoProcessador.processar(ticket);
    }
}
package com.dio.desafio_gof.triagem.core.decorator;

import com.dio.desafio_gof.triagem.core.model.Ticket;

public interface ProcessadorTicket {
    Ticket processar(Ticket ticket);
}

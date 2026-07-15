package com.dio.desafio_gof.triagem.core.observer;

import com.dio.desafio_gof.triagem.core.model.Ticket;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TicketRecebidoEvent extends ApplicationEvent {
    private final Ticket ticket;

    public TicketRecebidoEvent(Object source, Ticket ticket) {
        super(source);
        this.ticket = ticket;
    }
}
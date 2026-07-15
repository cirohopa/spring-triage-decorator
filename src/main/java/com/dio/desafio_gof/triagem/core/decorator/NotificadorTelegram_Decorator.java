package com.dio.desafio_gof.triagem.core.decorator;

import com.dio.desafio_gof.triagem.core.model.Prioridade;
import com.dio.desafio_gof.triagem.core.model.Ticket;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class NotificadorTelegram_Decorator extends ProcessadorDecorator {

    public NotificadorTelegram_Decorator(ProcessadorTicket proximoProcessador) {
        super(proximoProcessador);
    }

    @Override
    public Ticket processar(Ticket ticket) {
        Ticket ticketProcessado = super.processar(ticket);

        // Verificando com o Enum
        if (Prioridade.URGENTE.equals(ticketProcessado.getPrioridade())) {
            log.info("[TELEGRAM] 🚨 Alerta enviado no grupo: Ticket Crítico do usuário {}", ticketProcessado.getUsuario());
        }

        return ticketProcessado;
    }
}
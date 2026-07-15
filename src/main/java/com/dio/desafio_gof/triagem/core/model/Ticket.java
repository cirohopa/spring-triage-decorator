package com.dio.desafio_gof.triagem.core.model;

import lombok.Data;
import java.util.UUID;

@Data
public class Ticket {
    private String id;
    private String textoOriginal;
    private String usuario;
    private StatusTicket status; // Atualizado
    private Prioridade prioridade; // Atualizado
    private String categoria;

    public Ticket(String textoOriginal, String usuario) {
        this.id = UUID.randomUUID().toString();
        this.textoOriginal = textoOriginal;
        this.usuario = usuario;
        this.status = StatusTicket.NOVO; // Atualizado
        this.prioridade = Prioridade.NORMAL; // Atualizado
        this.categoria = "NAO_CATEGORIZADO";
    }
}
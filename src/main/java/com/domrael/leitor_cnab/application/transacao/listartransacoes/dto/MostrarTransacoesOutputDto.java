package com.domrael.leitor_cnab.application.transacao.listartransacoes.dto;

import com.domrael.leitor_cnab.domain.transacao.entity.Transacao;

import java.util.List;

public record MostrarTransacoesOutputDto (
        List<Transacao> transacaos
) {
}

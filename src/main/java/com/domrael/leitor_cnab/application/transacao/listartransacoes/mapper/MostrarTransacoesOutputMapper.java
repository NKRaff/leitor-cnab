package com.domrael.leitor_cnab.application.transacao.listartransacoes.mapper;

import com.domrael.leitor_cnab.application.transacao.listartransacoes.dto.MostrarTransacoesOutputDto;
import com.domrael.leitor_cnab.domain.transacao.entity.Transacao;

import java.util.List;

public class MostrarTransacoesOutputMapper {
    public static MostrarTransacoesOutputDto parse(List<Transacao> transacoes) {
        return new MostrarTransacoesOutputDto(transacoes);
    }
}

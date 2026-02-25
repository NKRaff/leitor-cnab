package com.domrael.leitor_cnab.application.transacao.lerarquivo.mapper;

import com.domrael.leitor_cnab.application.transacao.lerarquivo.dto.LerArquivoOutputDto;

public class LerArquivoOutputMapper {
    public static LerArquivoOutputDto parse(String menssagem) {
        return new LerArquivoOutputDto(menssagem);
    }
}

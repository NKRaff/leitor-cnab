package com.domrael.leitor_cnab.application.transacao.lerarquivo.dto;

import java.io.InputStream;

public record LerArquivoInputDto(
        InputStream arquivoCnab
) {
}

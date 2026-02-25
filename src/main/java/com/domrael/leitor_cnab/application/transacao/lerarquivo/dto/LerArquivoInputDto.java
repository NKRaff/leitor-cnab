package com.domrael.leitor_cnab.application.transacao.lerarquivo.dto;

import java.nio.file.Files;

public record LerArquivoInputDto(
        Files arquivoCnab
) {
}

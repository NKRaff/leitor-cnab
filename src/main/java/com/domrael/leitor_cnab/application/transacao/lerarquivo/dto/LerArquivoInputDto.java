package com.domrael.leitor_cnab.application.transacao.lerarquivo.dto;

import org.springframework.web.multipart.MultipartFile;

public record LerArquivoInputDto(
        MultipartFile arquivoCnab
) {
}

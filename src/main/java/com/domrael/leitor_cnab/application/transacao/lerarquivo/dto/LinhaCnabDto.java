package com.domrael.leitor_cnab.application.transacao.lerarquivo.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record LinhaCnabDto(
        int codigo,
        BigDecimal valor,
        String cpf,
        String cartao,
        LocalDate data,
        LocalTime hora,
        String dono,
        String loja
) {
}

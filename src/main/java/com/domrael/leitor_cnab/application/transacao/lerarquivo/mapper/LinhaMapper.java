package com.domrael.leitor_cnab.application.transacao.lerarquivo.mapper;

import com.domrael.leitor_cnab.application.transacao.lerarquivo.dto.LinhaCnabDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LinhaMapper {
    public static LinhaCnabDto parse(String linha) {
        int codigo = Integer.parseInt(linha.substring(0, 1));
        LocalDate data = LocalDate.parse(linha.substring(1, 9), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        BigDecimal valor = new BigDecimal(linha.substring(9, 19)).movePointLeft(2);
        String cpf = linha.substring(19, 30);
        String cartao = linha.substring(30, 42);
        LocalTime hora = LocalTime.parse(linha.substring(42, 48), DateTimeFormatter.ofPattern("HH:mm:ss"));
        String dono = linha.substring(48, 62);
        String loja = linha.substring(62, 81);

        return new LinhaCnabDto(codigo, valor, cpf, cartao, data, hora, dono, loja);
    }
}

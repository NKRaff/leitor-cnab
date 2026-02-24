package com.domrael.leitor_cnab.domain.transacao.entity;

import lombok.Getter;

@Getter
public enum Natureza {
    ENTRADA("+"),
    SAIDA("-");
    
    private String sinal;
    
    Natureza(String sinal) {
        this.sinal = sinal;
    }
}

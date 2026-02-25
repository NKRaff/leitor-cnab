package com.domrael.leitor_cnab.domain.transacao.entity;

import lombok.Getter;

@Getter
public enum Tipo {
    DEBITO(1, "Débito", Natureza.ENTRADA),
    BOLETO(2, "Boleto", Natureza.SAIDA),
    FINANCIAMENTO(3, "Financiamento", Natureza.SAIDA),
    CREDITO(4, "Crédito", Natureza.ENTRADA),
    RECEBIMENTO_EMPRESTIMO(5, "Recebimento Empréstimo", Natureza.ENTRADA),
    VENDAS(6, "Vendas", Natureza.ENTRADA),
    RECEBIMENTO_TED(7, "Recebimento TED", Natureza.ENTRADA),
    RECEBIMENTO_DOC(8, "Recebimento DOC", Natureza.ENTRADA),
    ALUGUEL(9, "Aluguel", Natureza.SAIDA);

    private final int codigo;
    private final String descricao;
    private final Natureza natureza;

    Tipo(int codigo, String descricao, Natureza natureza) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.natureza = natureza;
    }

    public static Tipo paraEnum(int codigo) {
        for(Tipo tipo : Tipo.values()) {
            if(tipo.getCodigo() == codigo)
                return tipo;
        }
        throw new IllegalArgumentException("Código invalido para Tipo");
    }

}

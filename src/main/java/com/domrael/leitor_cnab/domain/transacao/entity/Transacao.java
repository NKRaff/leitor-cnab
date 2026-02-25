package com.domrael.leitor_cnab.domain.transacao.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Table(name = "transacoes")
@NoArgsConstructor
@Getter
@Setter
public class Transacao {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Tipo tipo;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private String cpf;

    @Column(nullable = false)
    private String cartao;

    @Column(nullable = false)
    private LocalTime hora;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private String dono;

    @Column(nullable = false)
    private String loja;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Transacao(
            int codigo,
            BigDecimal valor,
            String cpf,
            String cartao,
            LocalTime hora,
            LocalDate data,
            String dono,
            String loja
    ) {
        this.tipo = Tipo.paraEnum(codigo);
        this.valor = valor;
        this.cpf = cpf;
        this.cartao = cartao;
        this.hora = hora;
        this.data = data;
        this.dono = dono;
        this.loja = loja;
    }

}

package com.domrael.leitor_cnab.domain.transacao.repository;

import com.domrael.leitor_cnab.domain.transacao.entity.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ITransacaoRepository extends JpaRepository<Transacao, UUID> {
}

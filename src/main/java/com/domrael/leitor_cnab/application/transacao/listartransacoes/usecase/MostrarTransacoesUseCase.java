package com.domrael.leitor_cnab.application.transacao.listartransacoes.usecase;

import com.domrael.leitor_cnab.application.IUseCase;
import com.domrael.leitor_cnab.application.transacao.listartransacoes.dto.MostrarTransacoesOutputDto;
import com.domrael.leitor_cnab.application.transacao.listartransacoes.mapper.MostrarTransacoesOutputMapper;
import com.domrael.leitor_cnab.domain.transacao.entity.Transacao;
import com.domrael.leitor_cnab.domain.transacao.repository.ITransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MostrarTransacoesUseCase implements IUseCase<Void, MostrarTransacoesOutputDto> {

    @Autowired
    private ITransacaoRepository transacaoRepo;

    @Override
    public MostrarTransacoesOutputDto executar(Void unused) {
        List<Transacao> transacoes = this.transacaoRepo.findAll();
        return MostrarTransacoesOutputMapper.parse(transacoes);
    }
}

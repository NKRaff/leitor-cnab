package com.domrael.leitor_cnab.application.transacao.lerarquivo.usecase;

import com.domrael.leitor_cnab.application.IUseCase;
import com.domrael.leitor_cnab.application.transacao.lerarquivo.dto.LerArquivoInputDto;
import com.domrael.leitor_cnab.application.transacao.lerarquivo.dto.LerArquivoOutputDto;
import com.domrael.leitor_cnab.application.transacao.lerarquivo.dto.LinhaCnabDto;
import com.domrael.leitor_cnab.application.transacao.lerarquivo.mapper.LinhaMapper;
import com.domrael.leitor_cnab.application.transacao.lerarquivo.mapper.LerArquivoOutputMapper;
import com.domrael.leitor_cnab.domain.transacao.entity.Transacao;
import com.domrael.leitor_cnab.domain.transacao.repository.ITransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Service
public class LerArquivoUseCase implements IUseCase<LerArquivoInputDto, LerArquivoOutputDto> {

    @Autowired
    private ITransacaoRepository transacaoRepo;

    @Override
    public LerArquivoOutputDto executar(LerArquivoInputDto inputDto) {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputDto.arquivoCnab().getInputStream()))) {
            String linha;
            while((linha = reader.readLine()) != null) {
                LinhaCnabDto cnab = LinhaMapper.parse(linha);
                Transacao transacao = new Transacao(
                        cnab.codigo(),
                        cnab.valor(),
                        cnab.cpf(),
                        cnab.cartao(),
                        cnab.hora(),
                        cnab.data(),
                        cnab.dono(),
                        cnab.loja()
                );
                this.transacaoRepo.save(transacao);
            }
            return LerArquivoOutputMapper.parse("Arquivo lido com sucesso");
        } catch (IOException e) {
            throw new RuntimeException("Erro ao ler arquivo CNAB");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

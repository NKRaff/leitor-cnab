package com.domrael.leitor_cnab.presentation.transacao.mostrartransacoes.controller;

import com.domrael.leitor_cnab.application.IUseCase;
import com.domrael.leitor_cnab.application.transacao.listartransacoes.dto.MostrarTransacoesOutputDto;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transacao")
public class MostrarTranscoesController {

    @Autowired
    private IUseCase<Void, MostrarTransacoesOutputDto> usecase;

    @GetMapping()
    @Operation(summary = "Mostra todas as transições salvas no banco")
    public ResponseEntity<?> handle() {
        MostrarTransacoesOutputDto result = this.usecase.executar(null);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
}

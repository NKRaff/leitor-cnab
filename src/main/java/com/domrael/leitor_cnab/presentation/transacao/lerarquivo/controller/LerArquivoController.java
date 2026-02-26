package com.domrael.leitor_cnab.presentation.transacao.lerarquivo.controller;

import com.domrael.leitor_cnab.application.IUseCase;
import com.domrael.leitor_cnab.application.transacao.lerarquivo.dto.LerArquivoInputDto;
import com.domrael.leitor_cnab.application.transacao.lerarquivo.dto.LerArquivoOutputDto;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/cnab")
public class LerArquivoController {

    @Autowired
    private IUseCase<LerArquivoInputDto, LerArquivoOutputDto> usecase;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload de arquivo CNAB")
    public ResponseEntity<?> handle(@RequestParam("file") MultipartFile input) {
        LerArquivoInputDto inputDto = new LerArquivoInputDto(input);
        LerArquivoOutputDto result = this.usecase.executar(inputDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

}

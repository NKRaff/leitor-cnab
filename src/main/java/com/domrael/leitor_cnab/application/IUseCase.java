package com.domrael.leitor_cnab.application;

public interface IUseCase <Input, Output>{
    Output executar(Input input);
}

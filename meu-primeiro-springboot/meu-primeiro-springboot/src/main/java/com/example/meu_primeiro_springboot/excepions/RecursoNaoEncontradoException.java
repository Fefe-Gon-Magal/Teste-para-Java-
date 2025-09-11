package com.example.meu_primeiro_springboot.excepions;

public class RecursoNaoEncontradoException extends RuntimeException
{
    public RecursoNaoEncontradoException(String mensagem)
    {
        super(mensagem);
    }

}

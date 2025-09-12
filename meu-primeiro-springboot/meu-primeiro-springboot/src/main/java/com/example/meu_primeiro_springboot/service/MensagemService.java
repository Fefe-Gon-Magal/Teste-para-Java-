package com.example.meu_primeiro_springboot.service;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.example.meu_primeiro_springboot.repository.MensagemRepository;

@Service //Isso aqui indica que essa classe contém uma lógica de negócio da aplicação

public class MensagemService 
{
    // O mensagem Repository não é instanciado manualmente, ou seja o Spring se resbonsabiliza
    // por injetar automaticamente no Construtor 
    // por ser do tipo final é necessário ser instaciado pelo Construtor
    
    public final MensagemRepository mensagemRepository;

    // Construtor que recebe por parâmetro o repositório
   
    public MensagemService (MensagemRepository mensagemRepository)
    {

        this.mensagemRepository = mensagemRepository;
    }

   public String obterMensagem()
   {
     return mensagemRepository.obterMensagem();
   }

}

package com.example.meu_primeiro_springboot.repository;

import lombok.Data;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;

@Data
@Repository
public class MensagemRepository {

    public String obterMensagem() {
        return "Olá do repositório!";
    }
}

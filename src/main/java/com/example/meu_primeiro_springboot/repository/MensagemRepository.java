package com.example.meu_primeiro_springboot.repository;

import lombok.Data;
import org.springframework.stereotype.Repository;

@Data
@Repository
public class MensagemRepository {

    private final MensagemRepository mensagemRepository;
    public MensagemRepository(MensagemRepository mensagemRepository) {
        this.mensagemRepository = mensagemRepository;
    }

    public String obterMensagem() {
        return mensagemRepository.obterMensagem();
    }
}

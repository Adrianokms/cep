package com.Adrianokms.cep.api.service;

import com.Adrianokms.cep.api.client.ViaCepClient;
import com.Adrianokms.cep.api.dto.EnderecoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CepService {

    private final ViaCepClient viaCepClient;

    @Autowired
    public CepService(ViaCepClient viaCepClient) {
        this.viaCepClient = viaCepClient;
    }

    public EnderecoDTO buscarEndereco(String cep) {
        // Validação básica do CEP (opcional)
        if (cep == null || !cep.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido");
        }

        return viaCepClient.buscaEnderecoPorCep(cep);
    }
}
package com.Adrianokms.cep.api.client;


import com.Adrianokms.cep.api.dto.EnderecoDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ViaCepClient {

    private static final String VIACEP_URL = "https://viacep.com.br/ws/{cep}/json/";
    private final RestTemplate restTemplate = new RestTemplate();

    public EnderecoDTO buscaEnderecoPorCep(String cep) {
        return restTemplate.getForObject(VIACEP_URL, EnderecoDTO.class, cep);
    }
}
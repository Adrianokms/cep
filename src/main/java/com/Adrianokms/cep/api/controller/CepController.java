package com.Adrianokms.cep.api.controller;

import com.Adrianokms.cep.api.dto.EnderecoDTO;
import com.Adrianokms.cep.api.service.CepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/cep")
public class CepController {

    private final CepService cepService;

    @Autowired
    public CepController(CepService cepService) {
        this.cepService = cepService;
    }

    @GetMapping("/{cep}")
    public ResponseEntity<EnderecoDTO> getEndereco(@PathVariable String cep) {
        try {
            EnderecoDTO endereco = cepService.buscarEndereco(cep);

            // Verifica se o objeto retornado contém um CEP. Se não, a API
            // do ViaCEP provavelmente retornou um erro.
            if (endereco == null || endereco.getCep() == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            return ResponseEntity.ok(endereco);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            // Em caso de qualquer outra falha (erro de conexão, etc)
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
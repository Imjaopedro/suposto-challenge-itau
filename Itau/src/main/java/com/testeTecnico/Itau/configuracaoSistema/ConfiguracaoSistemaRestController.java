package com.testeTecnico.Itau.configuracaoSistema;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfiguracaoSistemaRestController {

    @Autowired
    ConfiguracaoJPA jpa;

    @PostMapping("/limite")
    public ResponseEntity<?> setLimite(@Valid @RequestBody LimiteDTO limiteNovo, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }

        jpa.salvar(limiteNovo.getLimiteNovo());
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    @GetMapping("/limite")
    public ResponseEntity<?> getLimite(){
        int limite = jpa.buscar().getTempoRetornoEstatistica();
        return ResponseEntity.status(HttpStatus.OK).body(limite);
    }
}

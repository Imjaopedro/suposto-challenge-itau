package com.testeTecnico.Itau.estatistica;

import com.testeTecnico.Itau.transacao.TransacaoJPA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EstatisticaRestController {

    @Autowired
    private TransacaoJPA transacaoJPA;

    @GetMapping("/estatistica")
    public ResponseEntity<?> estatistica (){
        return ResponseEntity.status(HttpStatus.OK).body(transacaoJPA.getEstatisticas());

    }
}

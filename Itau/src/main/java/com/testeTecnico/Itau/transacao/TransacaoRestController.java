package com.testeTecnico.Itau.transacao;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
public class TransacaoRestController {

    @Autowired
    TransacaoJPA transacaoLista;

    @PostMapping("/transacao")
    public ResponseEntity<Void> insere (@Valid @RequestBody Transacao transacao,  BindingResult bindingResult) {
        if(bindingResult.hasErrors()){
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }

        if(transacao.getDataHora().isAfter(OffsetDateTime.now())){
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }

        transacaoLista.salvar(transacao);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }


    @GetMapping("/transacao")
    public ResponseEntity<?> lista () {

        List<Transacao> lista = transacaoLista.litaTudo();;

        return ResponseEntity.status(HttpStatus.OK).body(lista);
    }

    @DeleteMapping("/transacao")
    public ResponseEntity<?> delete (){
        transacaoLista.excluirTudo();
        return ResponseEntity.status(HttpStatus.OK).build();
    }



}

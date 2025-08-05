package com.testeTecnico.Itau.transacao;


import com.testeTecnico.Itau.configuracaoSistema.ConfiguracaoJPA;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Repository
public class TransacaoJPA {
    private final List<Transacao> tableMemoriaTransacoes = new ArrayList<>();

    @Autowired
    ConfiguracaoJPA configuracaoJPA;

    public void salvar(Transacao transacao){
        tableMemoriaTransacoes.add(transacao);
    }


    public List<Transacao> litaTudo(){
        return tableMemoriaTransacoes;
    }

    public DoubleSummaryStatistics getEstatisticas(){
        OffsetDateTime horaAtual = OffsetDateTime.now();

        int limiteConfiguravel = configuracaoJPA.buscar().getTempoRetornoEstatistica();

        System.out.println(limiteConfiguravel);

        return tableMemoriaTransacoes.stream()
                .filter(transacao -> transacao.getDataHora().isAfter(horaAtual.minusSeconds(limiteConfiguravel)))
                .mapToDouble(Transacao::getValor)
                .summaryStatistics();
    }


    public void excluirTudo(){
        tableMemoriaTransacoes.clear();
    }
}

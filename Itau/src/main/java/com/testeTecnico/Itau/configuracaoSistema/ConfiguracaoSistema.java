package com.testeTecnico.Itau.configuracaoSistema;

import org.springframework.stereotype.Component;

@Component
public class ConfiguracaoSistema {
    private int tempoRetornoEstatistica = 60;

    ConfiguracaoSistema(){}
    ConfiguracaoSistema(int tempoRetornoEstatistica){
        this.tempoRetornoEstatistica = tempoRetornoEstatistica;
    }

    public int getTempoRetornoEstatistica() {


        return tempoRetornoEstatistica;
    }

    public void setTempoRetornoEstatistica(int tempoRetornoEstatistica) {
        this.tempoRetornoEstatistica = tempoRetornoEstatistica;
    }
}

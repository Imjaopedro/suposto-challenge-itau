package com.testeTecnico.Itau.configuracaoSistema;

import org.springframework.stereotype.Repository;

@Repository
public class ConfiguracaoJPA {

    private ConfiguracaoSistema configuracao = new ConfiguracaoSistema(60);

    public ConfiguracaoSistema buscar() {
        return configuracao;
    }

    public void salvar(int tempo) {
        ConfiguracaoSistema novaConfig = new ConfiguracaoSistema(tempo);
        this.configuracao = novaConfig;
    }
}

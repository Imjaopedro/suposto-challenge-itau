package com.testeTecnico.Itau.configuracaoSistema;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class LimiteDTO {

    @NotNull
    @Min(1)
    private Integer limiteNovo;

    public Integer getLimiteNovo() {
        return limiteNovo;
    }

    public void setLimiteNovo(Integer limiteNovo) {
        this.limiteNovo = limiteNovo;
    }
}
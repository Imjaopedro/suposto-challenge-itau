package com.testeTecnico.Itau.transacao;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class Transacao {

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true)
    private Double valor;

    @NotNull
    @PastOrPresent
    private OffsetDateTime dataHora;


    public Transacao(){}

    public Transacao(Double valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public OffsetDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(OffsetDateTime dataHora) {
        this.dataHora = dataHora;
    }
}

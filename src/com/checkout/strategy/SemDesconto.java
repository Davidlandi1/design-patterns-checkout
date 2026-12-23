package com.checkout.strategy;

public class SemDesconto implements EstrategiaDesconto {
    @Override
    public double calcular(double valor) {
        return valor;
    }

    @Override
    public String getDescricao() {
        return "Sem desconto";
    }
}

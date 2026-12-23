package com.checkout.strategy;

public class DescontoCupom implements EstrategiaDesconto {
    @Override
    public double calcular(double valor) {
        return valor * 0.90; // 10% de desconto
    }

    @Override
    public String getDescricao() {
        return "Cupom 10% OFF";
    }
}

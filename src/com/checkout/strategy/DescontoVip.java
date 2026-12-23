package com.checkout.strategy;

public class DescontoVip implements EstrategiaDesconto {
    @Override
    public double calcular(double valor) {
        return valor * 0.80; // 20% de desconto
    }

    @Override
    public String getDescricao() {
        return "Cliente VIP 20% OFF";
    }
}

package com.checkout.strategy;

public interface EstrategiaDesconto {
    double calcular(double valor);
    String getDescricao();
}

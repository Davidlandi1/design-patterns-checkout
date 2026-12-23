package com.checkout.singleton;

public class ConfiguracaoSistema {
    private static ConfiguracaoSistema instancia;
    private final double taxaServicoPercentual;

    private ConfiguracaoSistema() {
        this.taxaServicoPercentual = 0.05; // 5% de taxa padrão
    }

    public static ConfiguracaoSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoSistema();
        }
        return instancia;
    }

    public double getTaxaServicoPercentual() {
        return taxaServicoPercentual;
    }
}

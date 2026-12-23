package com.checkout.facade;

import com.checkout.chain.ValidadorLimite;
import com.checkout.chain.ValidadorPedido;
import com.checkout.chain.ValidadorValorMinimo;
import com.checkout.model.Pedido;
import com.checkout.singleton.ConfiguracaoSistema;
import com.checkout.strategy.EstrategiaDesconto;

public class CheckoutFacade {
    private final ValidadorPedido cadeiaValidacao;

    public CheckoutFacade() {
        this.cadeiaValidacao = new ValidadorValorMinimo();
        this.cadeiaValidacao.definirProximo(new ValidadorLimite());
    }

    public void processarPedido(Pedido pedido, EstrategiaDesconto estrategiaDesconto) {
        System.out.println("--- Processando pedido de " + pedido.getCliente() + " ---");

        if (!cadeiaValidacao.validar(pedido)) {
            return;
        }

        double valorComDesconto = estrategiaDesconto.calcular(pedido.getValorBruto());
        double taxa = ConfiguracaoSistema.getInstancia().getTaxaServicoPercentual();
        double valorFinal = valorComDesconto * (1 + taxa);

        System.out.printf("Valor bruto: R$ %.2f | Regra: %s%n", pedido.getValorBruto(), estrategiaDesconto.getDescricao());
        System.out.printf("Valor após desconto: R$ %.2f | Taxa de serviço: %.0f%%%n", valorComDesconto, taxa * 100);
        System.out.printf("Total aprovado: R$ %.2f%n%n", valorFinal);
    }
}

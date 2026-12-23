package com.checkout.chain;

import com.checkout.model.Pedido;

public class ValidadorValorMinimo extends ValidadorPedido {
    @Override
    protected boolean executarValidacao(Pedido pedido) {
        if (pedido.getValorBruto() <= 0) {
            System.out.println("[ERRO] Pedido de " + pedido.getCliente() + " rejeitado: valor deve ser maior que zero.");
            return false;
        }
        return true;
    }
}

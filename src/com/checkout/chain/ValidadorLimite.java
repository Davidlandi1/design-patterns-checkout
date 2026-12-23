package com.checkout.chain;

import com.checkout.model.Pedido;

public class ValidadorLimite extends ValidadorPedido {
    @Override
    protected boolean executarValidacao(Pedido pedido) {
        if (pedido.getValorBruto() > pedido.getLimiteDisponivel()) {
            System.out.println("[ERRO] Pedido de " + pedido.getCliente() + " rejeitado: limite insuficiente.");
            return false;
        }
        return true;
    }
}

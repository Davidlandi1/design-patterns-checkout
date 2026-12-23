package com.checkout.chain;

import com.checkout.model.Pedido;

public abstract class ValidadorPedido {
    protected ValidadorPedido proximo;

    public ValidadorPedido definirProximo(ValidadorPedido proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public boolean validar(Pedido pedido) {
        if (!executarValidacao(pedido)) {
            return false;
        }
        return proximo == null || proximo.validar(pedido);
    }

    protected abstract boolean executarValidacao(Pedido pedido);
}


package com.checkout;

import com.checkout.facade.CheckoutFacade;
import com.checkout.model.Pedido;
import com.checkout.strategy.DescontoCupom;
import com.checkout.strategy.DescontoVip;
import com.checkout.strategy.SemDesconto;

public class Main {
    public static void main(String[] args) {
        CheckoutFacade checkout = new CheckoutFacade();

        Pedido pedido1 = new Pedido("Ana", 200.00, 500.00);
        Pedido pedido2 = new Pedido("Bruno", 350.00, 400.00);
        Pedido pedido3 = new Pedido("Carlos", 800.00, 300.00);

        checkout.processarPedido(pedido1, new DescontoCupom());
        checkout.processarPedido(pedido2, new DescontoVip());
        checkout.processarPedido(pedido3, new SemDesconto());
    }
}

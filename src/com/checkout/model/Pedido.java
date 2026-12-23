package com.checkout.model;

public class Pedido {
    private final String cliente;
    private final double valorBruto;
    private final double limiteDisponivel;

    public Pedido(String cliente, double valorBruto, double limiteDisponivel) {
        this.cliente = cliente;
        this.valorBruto = valorBruto;
        this.limiteDisponivel = limiteDisponivel;
    }

    public String getCliente() { return cliente; }
    public double getValorBruto() { return valorBruto; }
    public double getLimiteDisponivel() { return limiteDisponivel; }
}

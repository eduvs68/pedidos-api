package io.github.eduvs68.pedidos.frete;

// Strategy: cada tipo de frete implementa o seu cálculo.
public interface Frete {

    double calcular(double valorPedido);
}

package io.github.eduvs68.pedidos.frete;

import org.springframework.stereotype.Component;

@Component("expresso")
public class FreteExpresso implements Frete {

    @Override
    public double calcular(double valorPedido) {
        return 30 + valorPedido * 0.05;
    }
}

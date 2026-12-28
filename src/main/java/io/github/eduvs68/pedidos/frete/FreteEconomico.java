package io.github.eduvs68.pedidos.frete;

import org.springframework.stereotype.Component;

@Component("economico")
public class FreteEconomico implements Frete {

    @Override
    public double calcular(double valorPedido) {
        return 15;
    }
}

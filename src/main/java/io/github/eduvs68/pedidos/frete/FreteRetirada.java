package io.github.eduvs68.pedidos.frete;

import org.springframework.stereotype.Component;

@Component("retirada")
public class FreteRetirada implements Frete {

    @Override
    public double calcular(double valorPedido) {
        return 0;
    }
}

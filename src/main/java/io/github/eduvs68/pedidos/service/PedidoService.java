package io.github.eduvs68.pedidos.service;

import io.github.eduvs68.pedidos.model.Pedido;

public interface PedidoService {

    Iterable<Pedido> buscarTodos();

    Pedido buscarPorId(Long id);

    Pedido inserir(Pedido pedido);

    Pedido atualizar(Long id, Pedido pedido);

    void deletar(Long id);
}

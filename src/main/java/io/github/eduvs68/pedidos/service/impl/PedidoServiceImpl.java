package io.github.eduvs68.pedidos.service.impl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import io.github.eduvs68.pedidos.frete.Frete;
import io.github.eduvs68.pedidos.model.Endereco;
import io.github.eduvs68.pedidos.model.EnderecoRepository;
import io.github.eduvs68.pedidos.model.Pedido;
import io.github.eduvs68.pedidos.model.PedidoRepository;
import io.github.eduvs68.pedidos.service.PedidoService;
import io.github.eduvs68.pedidos.service.ViaCepService;

// Singleton: o Spring cria uma única instância desta classe.
@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private EnderecoRepository enderecoRepository;
    @Autowired
    private ViaCepService viaCepService;
    @Autowired
    private Map<String, Frete> fretes;

    @Override
    public Iterable<Pedido> buscarTodos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }

    @Override
    public Pedido inserir(Pedido pedido) {
        pedido.setId(null);
        return salvar(pedido);
    }

    @Override
    public Pedido atualizar(Long id, Pedido pedido) {
        buscarPorId(id);
        pedido.setId(id);
        return salvar(pedido);
    }

    @Override
    public void deletar(Long id) {
        pedidoRepository.delete(buscarPorId(id));
    }

    // Facade: esconde a consulta do CEP, o cálculo do frete e o banco de dados.
    private Pedido salvar(Pedido pedido) {
        // Strategy: escolhe o cálculo pelo tipo de frete.
        Frete frete = fretes.get(pedido.getTipoFrete());
        if (frete == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo de frete inválido");
        }
        pedido.setEndereco(buscarEndereco(pedido.getEndereco()));
        pedido.setFrete(frete.calcular(pedido.getValor()));
        return pedidoRepository.save(pedido);
    }

    private Endereco buscarEndereco(Endereco informado) {
        if (informado == null || informado.getCep() == null || !informado.getCep().matches("\\d{5}-?\\d{3}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CEP inválido");
        }
        String cep = informado.getCep().replace("-", "");
        return enderecoRepository.findById(cep).orElseGet(() -> {
            Endereco novo = viaCepService.consultarCep(cep);
            if (novo.getCep() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CEP não encontrado");
            }
            novo.setCep(cep);
            return enderecoRepository.save(novo);
        });
    }
}

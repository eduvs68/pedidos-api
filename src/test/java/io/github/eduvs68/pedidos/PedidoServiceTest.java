package io.github.eduvs68.pedidos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.server.ResponseStatusException;

import io.github.eduvs68.pedidos.model.Endereco;
import io.github.eduvs68.pedidos.model.Pedido;
import io.github.eduvs68.pedidos.service.PedidoService;
import io.github.eduvs68.pedidos.service.ViaCepService;

@SpringBootTest
class PedidoServiceTest {

    @Autowired
    private PedidoService pedidoService;
    @MockitoBean
    private ViaCepService viaCepService;

    @BeforeEach
    void simularViaCep() {
        Endereco endereco = novoEndereco("01001-000");
        endereco.setLocalidade("São Paulo");
        when(viaCepService.consultarCep("01001000")).thenReturn(endereco);
        when(viaCepService.consultarCep("99999999")).thenReturn(new Endereco());
    }

    @Test
    void deveCalcularCadaTipoDeFrete() {
        assertEquals(15, pedidoService.inserir(novoPedido("economico", "01001-000")).getFrete());
        assertEquals(35, pedidoService.inserir(novoPedido("expresso", "01001-000")).getFrete());
        assertEquals(0, pedidoService.inserir(novoPedido("retirada", "01001000")).getFrete());
    }

    @Test
    void deveBuscarAtualizarEDeletar() {
        Long id = pedidoService.inserir(novoPedido("economico", "01001-000")).getId();
        assertEquals("São Paulo", pedidoService.buscarPorId(id).getEndereco().getLocalidade());

        pedidoService.atualizar(id, novoPedido("expresso", "01001-000"));
        assertEquals(35, pedidoService.buscarPorId(id).getFrete());

        pedidoService.deletar(id);
        assertThrows(ResponseStatusException.class, () -> pedidoService.buscarPorId(id));
    }

    @Test
    void deveRecusarFreteOuCepInvalido() {
        assertThrows(ResponseStatusException.class, () -> pedidoService.inserir(novoPedido("drone", "01001-000")));
        assertThrows(ResponseStatusException.class, () -> pedidoService.inserir(novoPedido("economico", "123")));
        assertThrows(ResponseStatusException.class, () -> pedidoService.inserir(novoPedido("economico", "99999-999")));
    }

    private Pedido novoPedido(String tipoFrete, String cep) {
        Pedido pedido = new Pedido();
        pedido.setCliente("Ana");
        pedido.setValor(100);
        pedido.setTipoFrete(tipoFrete);
        pedido.setEndereco(novoEndereco(cep));
        return pedido;
    }

    private Endereco novoEndereco(String cep) {
        Endereco endereco = new Endereco();
        endereco.setCep(cep);
        return endereco;
    }
}

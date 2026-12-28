# API de Pedidos

Projeto do desafio de Padrões de Projeto com Java, da DIO.

É uma API simples de pedidos feita com Spring Boot. Ela busca o endereço pelo CEP no ViaCEP e calcula o frete.

## Padrões usados

- **Singleton**: o Spring cria uma única instância de cada classe, como a `PedidoServiceImpl`.
- **Strategy**: a interface `Frete` tem três implementações: econômico, expresso e retirada.
- **Facade**: a `PedidoServiceImpl` junta a consulta do CEP, o cálculo do frete e o banco de dados.

## Como rodar

Precisa do Java 17 ou mais novo.

```
./mvnw spring-boot:run
```

No Windows, use `.\mvnw.cmd spring-boot:run`.

Depois é só abrir http://localhost:8080/swagger-ui.html.

Exemplo para o `POST /pedidos`:

```json
{
  "cliente": "Ana",
  "valor": 100,
  "tipoFrete": "economico",
  "endereco": { "cep": "01001-000" }
}
```

Projeto baseado nos laboratórios da DIO: [Java puro](https://github.com/digitalinnovationone/lab-padroes-projeto-java) e [Spring](https://github.com/digitalinnovationone/lab-padroes-projeto-spring).

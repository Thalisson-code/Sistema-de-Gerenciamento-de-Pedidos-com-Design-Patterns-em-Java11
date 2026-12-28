# Desafio de Projeto DIO — Sistema de Pedidos em Java

Projeto de console desenvolvido em Java puro para demonstrar padrões de projeto.

## Padrões aplicados
- **Singleton:** `ConfiguracaoSistema` mantém uma única instância de configuração.
- **Strategy:** `PagamentoStrategy` permite alternar entre Pix, cartão e dinheiro.
- **Facade:** `PedidoFacade` oferece uma interface simples para criar, pagar e atualizar um pedido, escondendo a coordenação das classes internas.

## Requisitos
- JDK 17 ou superior.

## Como executar
Na raiz do projeto, execute:

```bash
javac -d out src/*.java
java -cp out Main
```

## Funcionamento
O programa cria um pedido de demonstração, exibe os itens e o total, solicita a forma de pagamento e utiliza a fachada para concluir o fluxo. Os pagamentos são simulados; nenhuma transação real é realizada.

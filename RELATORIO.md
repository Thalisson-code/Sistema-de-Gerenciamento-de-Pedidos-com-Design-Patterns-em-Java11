# Desafio de Projeto — Sistema de Gerenciamento de Pedidos

**Tecnologia:** Java puro  
**Tema:** Aplicação prática de padrões de projeto

## 1. Objetivo
Desenvolver uma aplicação simples que demonstre como os padrões de projeto ajudam a organizar o código e separar responsabilidades.

## 2. Descrição da solução
O sistema representa o fluxo básico de um pequeno estabelecimento: criar um pedido, adicionar produtos, calcular o valor total, selecionar uma forma de pagamento e atualizar o status do pedido.

## 3. Padrões de projeto

### Singleton
A classe `ConfiguracaoSistema` possui construtor privado e disponibiliza sua única instância por meio de `getInstancia()`. Dessa forma, a configuração geral é compartilhada pela aplicação.

### Strategy
A interface `PagamentoStrategy` define o método de pagamento. As classes `PagamentoPix`, `PagamentoCartao` e `PagamentoDinheiro` implementam estratégias diferentes. O sistema pode escolher uma delas sem precisar alterar a lógica principal do pedido.

### Facade
A classe `PedidoFacade` simplifica o uso do sistema. Ela coordena a criação do pedido, a seleção da estratégia de pagamento e a atualização do status, evitando que a classe principal precise conhecer todos os detalhes internos.

## 4. Como executar
É necessário ter o JDK 17 ou superior instalado. Na pasta raiz, compile com `javac -d out src/*.java` e execute com `java -cp out Main`.

## 5. Conclusão
O projeto demonstra a aplicação prática de Singleton, Strategy e Facade em um cenário cotidiano. A separação das responsabilidades torna o código mais organizado, facilita futuras alterações e permite adicionar novas formas de pagamento com menos impacto na estrutura existente.

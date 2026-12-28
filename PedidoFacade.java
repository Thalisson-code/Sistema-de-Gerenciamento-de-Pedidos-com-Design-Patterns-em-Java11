public class PedidoFacade {
    private Pedido pedido;

    /** Cria um pedido e adiciona os itens informados. */
    public void criarPedido(int numero, String[] itens) {
        pedido = new Pedido(numero);
        for (String item : itens) {
            if (item != null && !item.isBlank()) {
                pedido.adicionarItem(item);
            }
        }
    }

    /** Coordena o pagamento e a atualização do pedido. */
    public void finalizarPedido(PagamentoStrategy formaPagamento) {
        if (pedido == null) {
            throw new IllegalStateException("Crie um pedido antes de finalizá-lo.");
        }
        if (pedido.getItens().isEmpty()) {
            throw new IllegalStateException("Adicione pelo menos um item ao pedido.");
        }

        double total = pedido.calcularTotal();
        System.out.println(formaPagamento.pagar(total));
        pedido.atualizarStatus("PAGO");
        System.out.println("Pedido #" + pedido.getNumero()
                + " atualizado para: " + pedido.getStatus());
    }

    public void exibirResumo() {
        if (pedido == null) {
            System.out.println("Nenhum pedido foi criado.");
            return;
        }
        System.out.println("\n--- RESUMO DO PEDIDO ---");
        System.out.println("Número: " + pedido.getNumero());
        System.out.println("Itens: " + pedido.getItens());
        System.out.printf("Total: R$ %.2f%n", pedido.calcularTotal());
        System.out.println("Status: " + pedido.getStatus());
    }
}

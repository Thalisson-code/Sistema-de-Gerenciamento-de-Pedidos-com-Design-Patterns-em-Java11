public class PagamentoDinheiro implements PagamentoStrategy {
    @Override
    public String pagar(double valor) {
        return String.format("Pagamento de R$ %.2f recebido em dinheiro (simulação).", valor);
    }
}

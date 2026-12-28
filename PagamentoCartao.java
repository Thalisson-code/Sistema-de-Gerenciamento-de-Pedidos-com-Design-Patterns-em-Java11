public class PagamentoCartao implements PagamentoStrategy {
    @Override
    public String pagar(double valor) {
        return String.format("Pagamento de R$ %.2f realizado no cartão (simulação).", valor);
    }
}

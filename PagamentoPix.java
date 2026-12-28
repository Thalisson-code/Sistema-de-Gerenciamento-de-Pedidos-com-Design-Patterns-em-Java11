public class PagamentoPix implements PagamentoStrategy {
    @Override
    public String pagar(double valor) {
        return String.format("Pagamento de R$ %.2f realizado via Pix (simulação).", valor);
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ConfiguracaoSistema config = ConfiguracaoSistema.getInstancia();
        PedidoFacade fachada = new PedidoFacade();

        System.out.println("=== " + config.getNomeLoja() + " ===");
        System.out.println("SISTEMA DE GERENCIAMENTO DE PEDIDOS");

        System.out.print("\nQuantos itens deseja adicionar? ");
        int quantidade;
        try {
            quantidade = Integer.parseInt(scanner.nextLine());
            if (quantidade <= 0) {
                System.out.println("Informe uma quantidade maior que zero.");
                scanner.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Quantidade inválida.");
            scanner.close();
            return;
        }

        String[] itens = new String[quantidade];
        for (int i = 0; i < quantidade; i++) {
            System.out.print("Nome do item " + (i + 1) + ": ");
            itens[i] = scanner.nextLine();
        }

        fachada.criarPedido(1, itens);
        fachada.exibirResumo();

        System.out.println("\nForma de pagamento:");
        System.out.println("1 - Pix");
        System.out.println("2 - Cartão");
        System.out.println("3 - Dinheiro");
        System.out.print("Escolha: ");
        String opcao = scanner.nextLine().trim();

        PagamentoStrategy pagamento;
        switch (opcao) {
            case "1" -> pagamento = new PagamentoPix();
            case "2" -> pagamento = new PagamentoCartao();
            case "3" -> pagamento = new PagamentoDinheiro();
            default -> {
                System.out.println("Opção inválida. Pedido não finalizado.");
                scanner.close();
                return;
            }
        }

        try {
            fachada.finalizarPedido(pagamento);
            fachada.exibirResumo();
        } catch (IllegalStateException e) {
            System.out.println("Não foi possível finalizar: " + e.getMessage());
        }

        scanner.close();
    }
}

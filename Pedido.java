import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final int numero;
    private final List<String> itens = new ArrayList<>();
    private String status = "CRIADO";

    public Pedido(int numero) {
        this.numero = numero;
    }

    public void adicionarItem(String item) {
        if (item == null || item.isBlank()) {
            throw new IllegalArgumentException("O item não pode ficar vazio.");
        }
        itens.add(item);
    }

    public double calcularTotal() {
        // Valor didático: cada item custa R$ 20,00.
        return itens.size() * 20.00;
    }

    public void atualizarStatus(String novoStatus) {
        if (novoStatus == null || novoStatus.isBlank()) {
            throw new IllegalArgumentException("O status não pode ficar vazio.");
        }
        status = novoStatus;
    }

    public int getNumero() {
        return numero;
    }

    public List<String> getItens() {
        return List.copyOf(itens);
    }

    public String getStatus() {
        return status;
    }
}

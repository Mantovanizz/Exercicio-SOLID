import java.util.ArrayList;
import java.util.List;

public class VendaService {
    private List<Venda> vendas = new ArrayList<>();

    public void registrarVenda(Cliente cliente, Livro livro, int quantidade) {
        if (livro.getEstoque() < quantidade) {
            throw new IllegalArgumentException("Estoque insuficiente para a venda!");
        }

        livro.reduzirEstoque(quantidade);
        Venda venda = new Venda(cliente, livro, quantidade);
        vendas.add(venda);
    }

    public List<Venda> listarVendas() {
        return vendas;
    }
}

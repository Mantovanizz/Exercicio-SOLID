import java.time.LocalDate;

public class Venda {
    private Cliente cliente;
    private Livro livro;
    private int quantidade;
    private LocalDate data;

    public Venda(Cliente cliente, Livro livro, int quantidade) {
        this.cliente = cliente;
        this.livro = livro;
        this.quantidade = quantidade;
        this.data = LocalDate.now();
    }

    public Cliente getCliente() { return cliente; }
    public Livro getLivro() { return livro; }
    public int getQuantidade() { return quantidade; }
    public LocalDate getData() { return data; }

    public double getValorTotal() {
        return livro.getPreco() * quantidade;
    }

    @Override
    public String toString() {
        return "Venda de " + livro.getTitulo() + " para " + cliente.getNome() +
               " - Total: R$" + getValorTotal();
    }
}

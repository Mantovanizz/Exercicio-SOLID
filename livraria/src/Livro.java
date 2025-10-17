public class Livro {
    private String titulo;
    private String autor;
    private double preco;
    private int estoque;

    public Livro(String titulo, String autor, double preco, int estoque) {
        this.titulo = titulo;
        this.autor = autor;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public void reduzirEstoque(int quantidade) {
        if (estoque >= quantidade) {
            estoque -= quantidade;
        } else {
            throw new IllegalArgumentException("Estoque insuficiente!");
        }
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (R$" + preco + ")";
    }
}

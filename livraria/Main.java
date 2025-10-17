public class Main {
    public static void main(String[] args) {
        LivroService livroService = new LivroService();
        VendaService vendaService = new VendaService();

        Livro l1 = new Livro("Para Viver um Grande Amor", "Vinicius de Moraes", 49.90, 10);
        Livro l2 = new Livro("Antologia Poética", "Vinicius de Moraes", 39.90, 5);

        livroService.adicionarLivro(l1);
        livroService.adicionarLivro(l2);

        Cliente c1 = new Cliente("Fernando Mantovani", "fernando@email.com");

        vendaService.registrarVenda(c1, l1, 2);
        vendaService.registrarVenda(c1, l2, 1);

        System.out.println("Livros disponíveis:");
        livroService.listarLivros().forEach(System.out::println);

        System.out.println("\nVendas realizadas:");
        vendaService.listarVendas().forEach(System.out::println);
    }
}

public class Main {
    public static void main(String[] args) {
        // Criando o objeto
        Livro meuLivro = new Livro("Java: Como Programar", "Deitel", 900);

        // Definindo valores usando os 'sets'
        meuLivro.setPrecoCusto(100.0);
        meuLivro.setMargemLucro(0.5); // 50% de lucro

        // Exibindo os dados
        System.out.println("--- Dados do Livro ---");
        System.out.println("Título: " + meuLivro.getTitulo());
        System.out.println("Preço de Custo: R$ " + meuLivro.getPrecoCusto());
        System.out.println("Margem de Lucro: " + (meuLivro.getMargemLucro() * 100) + "%");

        // Aqui o getPrecoVenda chama internamente o calcularPrecoVenda
        System.out.println("Preço Final de Venda: R$ " + meuLivro.getPrecoVenda());
    }
}

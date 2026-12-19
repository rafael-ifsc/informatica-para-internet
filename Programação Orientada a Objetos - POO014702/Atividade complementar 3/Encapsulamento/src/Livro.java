public class Livro {
    private String titulo, autor;
    private int paginas;
    private double precoCusto, margemLucro, precoVenda;

    // Construtor
    public Livro(String titulo, String autor, int paginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
    }

    // Métodos Getters e Setters (Regras de Encapsulamento)
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) { this.paginas = paginas; }

    public double getPrecoCusto() { return precoCusto; }
    public void setPrecoCusto(double precoCusto) { this.precoCusto = precoCusto; }

    public double getMargemLucro() { return margemLucro; }
    public void setMargemLucro(double margemLucro) { this.margemLucro = margemLucro; }

    // Regra de Negócio: precoVenda não tem 'set', apenas 'get'
    public double getPrecoVenda() {
        return calcularPrecoVenda();
    }

    // Método privado que realiza o cálculo interno
    private double calcularPrecoVenda() {
        return this.precoCusto + (this.precoCusto * this.margemLucro);
    }
}

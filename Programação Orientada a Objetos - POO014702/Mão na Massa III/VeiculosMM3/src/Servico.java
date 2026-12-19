public class Servico {
    private String descricao;
    private double valor;
    private ECategoria categoria;

    public static int pontos = 10;

    public Servico(String descricao, double valor, ECategoria categoria) {
        this.descricao = descricao;
        this.valor = valor;
        this.categoria = categoria;
    }

    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public ECategoria getCategoria() { return categoria; }
}

public class Pontuacao {
    private int quantidade;

    public Pontuacao(int quantidade) {
        this.quantidade = quantidade;
    }

    public int getQuantidade() { return quantidade; }
    public void adicionarPontos(int pontos) { this.quantidade += pontos; }
    public void removerPontos(int pontos) { this.quantidade -= pontos; }
}

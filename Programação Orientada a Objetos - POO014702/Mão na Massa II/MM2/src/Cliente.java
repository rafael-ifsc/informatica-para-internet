import java.util.ArrayList;
import java.util.List;

public abstract class Cliente implements IDados {
    protected String nome;
    protected String celular;
    protected String email;
    protected String dataCadastro;
    protected Pontuacao pontuacao;
    protected List<Veiculo> veiculos;

    public Cliente(String nome, String celular, String email, String dataCadastro) {
        this.nome = nome;
        this.celular = celular;
        this.email = email;
        this.dataCadastro = dataCadastro;
        this.veiculos = new ArrayList<>();
        this.pontuacao = new Pontuacao(0);
    }

    public void adicionarVeiculo(Veiculo veiculo) {
        this.veiculos.add(veiculo);
    }

    public String getNome() { return nome; }
    public Pontuacao getPontuacao() { return pontuacao; }
    public List<Veiculo> getVeiculos() { return veiculos; }

    @Override
    public String getDados() {
        return "Nome: " + nome + " | Celular: " + celular + " | Email: " + email + " | Cadastro: " + dataCadastro;
    }

    @Override
    public String getDados(String observacao) {
        return this.getDados() + " | [Observação]: " + observacao;
    }
}

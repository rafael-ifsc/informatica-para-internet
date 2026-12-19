public class Paciente extends Pessoa implements Agendavel {
    private Endereco endereco;
    private HistoricoMedicacao historicoMedicacao;

    public Paciente(String nome, String cpf, Endereco endereco) {
        super(nome, cpf);
        this.endereco = endereco;
        this.historicoMedicacao = new HistoricoMedicacao();
    }

    public Endereco getEndereco() {
        return endereco;
    }
    public HistoricoMedicacao getHistoricoMedicacao() {
        return historicoMedicacao;
    }

    @Override
    public void exibirInformacoes() {
        IO.println("Paciente: " + nome + " | CPF: " + cpf + " | Cidade: " + endereco.getCidade().getNome());
    }

    @Override
    public void agendarConsulta() {
        IO.println("Consulta solicitada pelo paciente " + nome + ".");
    }
}
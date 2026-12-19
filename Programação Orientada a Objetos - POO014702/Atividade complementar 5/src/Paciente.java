public class Paciente extends Pessoa implements Agendavel {
    private String endereco;

    public Paciente(String nome, String cpf, String endereco) {
        super(nome, cpf);
        this.endereco = endereco;
    }
    @Override
    public void exibirInformacoes() {
        IO.println("PACIENTE - Nome: " + nome + " ; CPF: " + cpf + " ; Morada: " + endereco);
    }
    @Override
    public void agendarConsulta() {
        IO.println("Notificação enviada ao paciente " + nome + " confirmando o agendamento.");
    }
}

public class Medico extends Pessoa implements Agendavel {
    private String especialidade;
    private String crm;

    public Medico(String nome, String cpf, String especialidade, String crm) {
        super(nome, cpf);
        this.especialidade = especialidade;
        this.crm = crm;
    }
    @Override
    public void exibirInformacoes() {
        IO.println("MÉDICO - Nome: " + nome + " ; Especialidade: " + especialidade + " ; CRM: " + crm);
    }
    @Override
    public void agendarConsulta() {
        IO.println("Agenda da Dra " + nome + " bloqueada para nova consulta.");
    }
}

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
        IO.println("Médico: " + nome + " | CRM: " + crm + " | Especialidade: " + especialidade);
    }

    @Override
    public void agendarConsulta() {
        IO.println("Consulta confirmada na agenda do(a) Dr(a). " + nome + ".");
    }

    public void prescreverMedicamento(Paciente paciente, Medicamento medicamento, RegistroConsulta registro) throws MedicamentoIndicadoException {
        if (paciente == null || medicamento == null) {
            throw new MedicamentoIndicadoException ("Erro!! Paciente ou medicamento inexistente.");
        }
        if (medicamento.getNome().isEmpty() || medicamento.getFabricante().isEmpty()) {
            throw new MedicamentoIndicadoException ("Erro!! Medicamento sem nome ou fabricante definido.");
        }

        registro.adicionarMedicamento(medicamento);
        paciente.getHistoricoMedicacao().adicionarMedicamento(medicamento);
    }
}
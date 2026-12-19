public class Main {
    public static void main(String[] args) {

        Cidade fpolis = new Cidade("Florianópolis", "SC");
        Endereco end = new Endereco("Centro", "Apto 301", fpolis);

        Medico medico = new Medico("Marcos Pisching", "160.647.320-40", "Clínico Geral", "CRM-SC 4567");
        Paciente paciente = new Paciente("Giovanna Souza", "987.654.321-00", end);

        IO.println("Diagnóstico e Agendamento");
        medico.exibirInformacoes();
        paciente.exibirInformacoes();
        medico.agendarConsulta();
        paciente.agendarConsulta();

        Consulta consulta = new Consulta(paciente, medico, "Normal");
        RegistroConsulta registro = new RegistroConsulta("Paciente se queixa de dores de cabeça persistentes.");

        Medicamento m1 = new Medicamento("Paracetamol", "Medley");
        Medicamento m2 = new Medicamento("Dipirona", "prati");
        Medicamento mInvalido = new Medicamento("", "");

        IO.println("Descrição");
        try {
            medico.prescreverMedicamento(paciente, m1, registro);
            medico.prescreverMedicamento(paciente, m2, registro);
            IO.println("Medicamentos adicionados com sucesso!");

            IO.println("Medicamento com dados em falta...");
            medico.prescreverMedicamento(paciente, mInvalido, registro);

        } catch (MedicamentoIndicadoException e) {
            IO.println("Exceção Capturada com sucesso: " + e.getMessage());
        }

        IO.println("Histódico de medicação do paciente");
        IO.println("Medicamentos para o paciente " + paciente.getNome() + ":");
        for (Medicamento m : paciente.getHistoricoMedicacao().getMedicamentosIndicados()) {
            IO.println(" -> " + m.getNome() + " | Fabricante: " + m.getFabricante());
        }
    }
}
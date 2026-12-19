public class Main {
    public static void main(String[] args) {
        // 1. Criar a Cidade e o Endereço
        Cidade florianopolis = new Cidade("Florianópolis", "SC");
        Endereco endPaciente = new Endereco("Rua das Flores", "Apto 12", florianopolis);

        // 2. Criar o Paciente e o Médico
        Paciente paciente1 = new Paciente("João Silva", "123.456.789-00", endPaciente);
        Medico medico1 = new Medico("Dra. Ana Costa", "Cardiologia", "CRM-12345");

        // 3. Marcar a Consulta (associa Médico e Paciente)
        Consulta consulta1 = new Consulta("15/05/2026", "14:30", medico1, paciente1);

        // 4. Imprimir os dados para confirmar
        System.out.println("--- DADOS DA CONSULTA ---");
        System.out.println("Paciente: " + consulta1.getPaciente().getNome());
        System.out.println("Morada: " + consulta1.getPaciente().getEndereco().getCidade().getNome());
        System.out.println("Médico: " + consulta1.getMedico().getNome() + " (" + consulta1.getMedico().getEspecialidade() + ")");
        System.out.println("Data: " + consulta1.getDataConsulta() + " às " + consulta1.getHorario());
        System.out.println("Status atual: " + consulta1.consultarStatus());

        // 5. Testar a mudança de Status usando o Enum
        consulta1.alterarStatus(StatusConsulta.REALIZADA);
        System.out.println("Status após atendimento: " + consulta1.consultarStatus());
    }
}

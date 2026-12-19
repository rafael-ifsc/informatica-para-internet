public class Main {
    public static void main(String[] args) {

        Medico medico1 = new Medico("Maya Castro", "960.346.281-05", "Cardiologia", "CRM/SC 566741");
        Paciente paciente1 = new Paciente("Cláudio Aragão", "357.553.482-94", "Servidão Coleirinha, 765");

        IO.println("INFORMAÇÕES DO SISTEMA");
        medico1.exibirInformacoes();
        paciente1.exibirInformacoes();

        IO.println(" ");
        IO.println("AGENDAMENTO 1 (Padrão)");
        Consulta consulta1 = new Consulta(medico1, paciente1);
        consulta1.agendar("20/05/2026", "14:30");

        IO.println("");
        IO.println("AGENDAMENTO 2 (Urgente)");
        Consulta consulta2 = new Consulta(medico1, paciente1);
        consulta2.agendar("20/05/2026", "15:00", true);
    }
}

public class Consulta {
    private Medico medico;
    private Paciente paciente;

    public Consulta(Medico medico, Paciente paciente) {
        this.medico = medico;
        this.paciente = paciente;
    }

    public void agendar(String data, String hora) {
        IO.println("-> Consulta padrão agendada para " + data + " às " + hora);
        medico.agendarConsulta();
        paciente.agendarConsulta();
    }

    public void agendar(String data, String hora, boolean urgencia) {
        String tipo = urgencia ? "[URGENTE]" : "[Rotina]";
        IO.println("-> Consulta " + tipo + " agendada para " + data + " às " + hora);
        medico.agendarConsulta();
        paciente.agendarConsulta();
    }
}

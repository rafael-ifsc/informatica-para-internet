public class Consulta {
    private Paciente paciente;
    private Medico medico;
    private String prioridade;

    public Consulta(Paciente paciente, Medico medico, String prioridade) {
        this.paciente = paciente;
        this.medico = medico;
        this.prioridade = prioridade;
    }

    public Paciente getPaciente() {
        return paciente;
    }
    public Medico getMedico() {
        return medico;
    }
    public String getPrioridade() {
        return prioridade;
    }
}
public class Consulta {
    private String dataConsulta;
    private String horario;
    private Medico medico;
    private Paciente paciente;
    private StatusConsulta status; // Usando o Enum criado

    public Consulta(String dataConsulta, String horario, Medico medico, Paciente paciente) {
        this.dataConsulta = dataConsulta;
        this.horario = horario;
        this.medico = medico;
        this.paciente = paciente;
        this.status = StatusConsulta.AGENDADA; // Toda consulta nasce como AGENDADA por padrão

        // Garante a associação bidirecional: avisa o médico que ele tem esta consulta
        this.medico.adicionarConsulta(this);
    }

    // Métodos para alterar e consultar o status
    public void alterarStatus(StatusConsulta novoStatus) {
        this.status = novoStatus;
    }
    public StatusConsulta consultarStatus() {
        return this.status;
    }

    public String getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(String dataConsulta) { this.dataConsulta = dataConsulta; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public Medico getMedico() { return medico; }
    public void setMedico(Medico medico) { this.medico = medico; }
    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }
}

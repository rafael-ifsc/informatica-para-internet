import java.util.ArrayList;
import java.util.List;

public class Medico {
    private String nome;
    private String especialidade;
    private String crm;
    private List<Consulta> consultas; // O médico guarda uma lista das suas consultas

    public Medico(String nome, String especialidade, String crm) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.crm = crm;
        this.consultas = new ArrayList<>(); // Inicializa a lista vazia
    }

    // Método para adicionar uma consulta à lista do médico
    public void adicionarConsulta(Consulta consulta) {
        this.consultas.add(consulta);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public String getCrm() { return crm; }
    public void setCrm(String crm) { this.crm = crm; }
    public List<Consulta> getConsultas() { return consultas; }
}

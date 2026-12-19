import java.util.ArrayList;
import java.util.List;

public class RegistroConsulta {
    private String descricao;
    private List<Medicamento> medicamentosPrescritos;

    public RegistroConsulta(String descricao) {
        this.descricao = descricao;
        this.medicamentosPrescritos = new ArrayList<>();
    }

    public void adicionarMedicamento(Medicamento m) {
        this.medicamentosPrescritos.add(m);
    }

    public String getDescricao() { return descricao; }
    public List<Medicamento> getMedicamentosPrescritos() {
        return medicamentosPrescritos;
    }
}
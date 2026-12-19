import java.util.ArrayList;
import java.util.List;

public class HistoricoMedicacao {
    private List<Medicamento> medicamentosIndicados;

    public HistoricoMedicacao() {
        this.medicamentosIndicados = new ArrayList<>();
    }

    public void adicionarMedicamento(Medicamento m) {
        this.medicamentosIndicados.add(m);
    }

    public List<Medicamento> getMedicamentosIndicados() {
        return medicamentosIndicados;
    }
}
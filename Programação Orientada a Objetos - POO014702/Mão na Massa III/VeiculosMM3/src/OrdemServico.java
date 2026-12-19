import java.util.ArrayList;
import java.util.List;

public class OrdemServico {
    private long numero;
    private String data;
    private double total;
    private double desconto;
    private EStatus status;
    private Veiculo veiculo;
    private List<ItemOS> itensOS;

    public OrdemServico(long numero, String data, EStatus status, Veiculo veiculo) {
        this.numero = numero;
        this.data = data;
        this.status = status;
        this.veiculo = veiculo;
        this.itensOS = new ArrayList<>();
        this.total = 0.0;
        this.desconto = 0.0;
    }

    public void add(ItemOS itemOS) {
        this.itensOS.add(itemOS);
    }

    public void remove(ItemOS itemOS) {
        this.itensOS.remove(itemOS);
    }

    public double calcularServico() throws ExceptionLavacao {
        if (this.itensOS.isEmpty()) {
            throw new ExceptionLavacao("não há serviços na lista para serem calculados ");
        }

        this.total = 0.0;
        for (ItemOS item : itensOS) {
            this.total += item.getValorServico();
        }
        if (this.desconto != 0.0) {
            this.total = this.total - (this.total * this.desconto / 100);
        }
        return this.total;
    }

    public long getNumero() {
        return numero;
    }
    public String getData() {
        return data;
    }
    public double getTotal() {
        return total;
    }
    public double getDesconto() {
        return desconto;
    }
    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }
    public EStatus getStatus() {
        return status;
    }
    public void setStatus(EStatus status) {
        this.status = status;
    }
    public Veiculo getVeiculo() {
        return veiculo;
    }
    public List<ItemOS> getItensOS() {
        return itensOS;
    }
}

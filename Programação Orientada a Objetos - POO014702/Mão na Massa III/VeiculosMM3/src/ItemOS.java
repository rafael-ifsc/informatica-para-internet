public class ItemOS {
    
    private double valorServico;
    private String observacao;
    private OrdemServico ordemServico;
    private Servico servico;

    public ItemOS(double valorServico, String observacao, OrdemServico ordemServico, Servico servico) {
        this.valorServico = valorServico;
        this.observacao = observacao;
        this.ordemServico =ordemServico;
        this.servico = servico;

        if(this.ordemServico != null) {
            this.ordemServico.add(this);
        }
    }

    public double getValorServico() {
        return valorServico;
    }
    public String getObservacao() {
        return observacao;
    }
    public Servico getServico() {
        return servico;
    }
}
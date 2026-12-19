public class Veiculo implements IDados {
    private String placa;
    private Modelo modelo;
    private Cor cor;
    private Cliente cliente;

    public Veiculo(String placa, Modelo modelo, Cor cor, Cliente cliente) {
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
        this.cliente = cliente;

        if (this.cliente != null) {
            this.cliente.adicionarVeiculo(this);
        }
    }

    public String getPlaca() { return placa; }
    public Modelo getModelo() { return modelo; }
    public Cor getCor() { return cor; }
    public Cliente getCliente() { return cliente; }

    @Override
    public String getDados() {
        return "Veículo [Placa: " + placa
            + " | Modelo: " + modelo.getDescricao()
            + " | Marca: " + modelo.getMarca().getNome()
            + " | Categoria: " + modelo.getCategoria()
            + " | Potência: " + modelo.getMotor().getPotencia() + " cv"
            + " | Cor: " + cor.getNome() + "]";
    }

    @Override
    public String getDados(String observacao) {
        return this.getDados() + " | [Observação]: " + observacao;
    }
}
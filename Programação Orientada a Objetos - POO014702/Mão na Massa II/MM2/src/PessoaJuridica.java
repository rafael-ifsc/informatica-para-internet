public class PessoaJuridica extends Cliente {
    private String cnpj;
    private String inscricaoEstadual;

    public PessoaJuridica(String nome, String celular, String email, String dataCadastro, String cnpj, String inscricaoEstadual) {
        super(nome, celular, email, dataCadastro);
        this.cnpj = cnpj;
        this.inscricaoEstadual = inscricaoEstadual;
    }

    public String getCnpj() { return cnpj; }

    @Override
    public String getDados() {
        return super.getDados() + " | CNPJ: " + cnpj + " | Inscrição: " + inscricaoEstadual;
    }
}
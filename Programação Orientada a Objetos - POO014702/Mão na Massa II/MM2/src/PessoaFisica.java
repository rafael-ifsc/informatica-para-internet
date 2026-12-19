public class PessoaFisica extends Cliente {
    private String cpf;
    private String dataNascimento;

    public PessoaFisica(String nome, String celular, String email, String dataCadastro, String cpf, String dataNascimento) {
        super(nome, celular, email, dataCadastro);
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() { return cpf; }

    @Override
    public String getDados() {
        return super.getDados() + " | CPF: " + cpf + " | Nasc: " + dataNascimento;
    }
}

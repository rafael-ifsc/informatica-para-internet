public class Relatorio {

    public void imprimir(Cliente c) {
        IO.println("--  Detalhes do Cliente  --");

        if (c instanceof PessoaFisica) {
            PessoaFisica fisica = (PessoaFisica) c;
            IO.println("Tipo: Pessoa Física | Nome: " + fisica.getNome() + " | CPF: " + fisica.getCpf());
        } else if (c instanceof PessoaJuridica) {
            PessoaJuridica juridica = (PessoaJuridica) c;
            IO.println("Tipo: Pessoa Jurídica | Empresa: " + juridica.getNome() + " | CNPJ: " + juridica.getCnpj());
        }

        IO.println("Pontuação de Fidelidade: " + c.getPontuacao().getQuantidade());

        IO.println("Frota associada: ");
        for (Veiculo v : c.getVeiculos()) {
            IO.println(" -> " + v.getPlaca() + " (" + v.getModelo().getDescricao() + ")");
        }
    }
}

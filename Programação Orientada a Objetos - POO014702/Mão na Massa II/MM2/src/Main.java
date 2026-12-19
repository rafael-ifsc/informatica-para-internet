public class Main {
    public static void main(String[] args) {
        Marca vw = new Marca("Volkswagen");
        Cor preto = new Cor("Preto");
        Modelo polo = new Modelo("Polo", ECategoria.PADRAO, vw, 116, ETipoCombustivel.FLEX);

        PessoaFisica pf = new PessoaFisica("Rafael Silva", "(48)98439-9318", "rafael@email.com", "12/05/2026", "365.144.989-06", "05/03/1996");
        pf.getPontuacao().adicionarPontos(150);

        PessoaJuridica pj = new PessoaJuridica("Engenharia Lda", "(48)99743-4991", "contato@eng.com", "12/05/2026", "20.842.000/0001-46", "ISENTO");
        pj.getPontuacao().adicionarPontos(500);

        Veiculo v1 = new Veiculo("MCE-9343", polo, preto, pf);
        Veiculo v2 = new Veiculo("LXX-0851", polo, preto, pj);

        IO.println("=== TESTE 1: POLIMORFISMO COM INTERFACE (IDados) ===");
        print(pf);
        print(v1);

        IO.println("\n=== TESTE 2: OVERLOADING COM INSTANCEOF ===");
        print(pj);
    }

    public static void print(IDados dados) {
        IO.println(dados.getDados("Processado via Polimorfismo"));
    }

    public static void print(Cliente c) {
        IO.println("--- DETALHES DO CLIENTE ---");

        if (c instanceof PessoaFisica) {
            PessoaFisica fisica = (PessoaFisica) c; // Cast
            IO.println("Tipo: Pessoa Física | Nome: " + fisica.getNome() + " | CPF: " + fisica.getCpf());
        } else if (c instanceof PessoaJuridica) {
            PessoaJuridica juridica = (PessoaJuridica) c; // Cast
            IO.println("Tipo: Pessoa Jurídica | Empresa: " + juridica.getNome() + " | CNPJ: " + juridica.getCnpj());
        }

        IO.println("Pontuação de Fidelidade: " + c.getPontuacao().getQuantidade());

        IO.println("Frota associada:");
        for (Veiculo v : c.getVeiculos()) {
            IO.println(" -> " + v.getPlaca() + " (" + v.getModelo().getDescricao() + ")");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Marca fiat = new Marca("Fiat");
        Cor preto = new Cor("Preto");
        Modelo uno = new Modelo("Uno Attracti", ECategoria.PEQUENO, fiat, 116, ETipoCombustivel.FLEX);
        PessoaFisica pf = new PessoaFisica("Joaquim Silva", "48 998483272", "joaquim-silva@gmail.com", "24/05/2026", "10530792907", "21/03/1998");
        Veiculo meuCarro = new Veiculo("MJW-9194", uno, preto, pf);

        Servico lavacao = new Servico("Lavação Completa", 40.0, ECategoria.PEQUENO);
        Servico polimento = new Servico("Polimento", 150.0, ECategoria.PADRAO);

        OrdemServico os = new OrdemServico(1001, "29/05/2026", EStatus.ABERTA, meuCarro);

        IO.println("Teste de exceção");
        try {
            os.calcularServico();
        } catch (ExceptionLavacao e) {
            IO.println("ERRO!! " + e.getMessage());
        }

        ItemOS item1 = new ItemOS(40.0, "Cuidado com o retrovisor", os, lavacao);
        ItemOS item2 = new ItemOS(130.0, "Desconto de fidelidade aplicado", os, polimento);

        try {
            os.calcularServico();
            os.setStatus(EStatus.FECHADA);
        } catch (ExceptionLavacao e) {
            IO.println("ERRO!!: " + e.getMessage());
        }

        IO.println("Relatório do cliente");
        Relatorio relatorio = new Relatorio();
        relatorio.imprimir(pf);

        IO.println("Emitndo cupom fiscal");
        ImpressaoOS impressao = new ImpressaoOS();
        impressao.imprimirOS(os);
    }

    public static void print(OrdemServico os) {
        IO.println("--  Cupom da Ordem de Serviço   --");
        IO.println("OS nº: " + os.getNumero() + " | Data: " + os.getData());
        IO.println("Status: " + os.getStatus());
        IO.println("Veículo: " + os.getVeiculo().getPlaca() + " (" + os.getVeiculo().getModelo().getDescricao() + ")");
        IO.println("Cliente: " + os.getVeiculo().getCliente().getNome());
        IO.println("Itens: ");
        for (ItemOS item : os.getItensOS()) {
            IO.println(" -> " + item.getServico().getDescricao() + " | R$ " + item.getValorServico());
            if (item.getObservacao() != null && !item.getObservacao().isEmpty()) {
                IO.println("Obs: " + item.getObservacao());
            }
        }
        IO.println("Total: R$ " + os.getTotal());
        IO.println("Pontos ganhos: " + (os.getItensOS().size() * Servico.pontos));
    }
}

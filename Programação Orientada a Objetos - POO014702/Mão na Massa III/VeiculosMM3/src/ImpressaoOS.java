public class ImpressaoOS {

    public void imprimirOS(OrdemServico os) {
        IO.println("Ticket de serviço");
        IO.println("OS Nº" + os.getNumero() + " | Data: " + os.getData());
        IO.println("Status: " + os.getStatus());
        IO.println("Veículo: " + os.getVeiculo().getPlaca() + " (" + os.getVeiculo().getModelo().getDescricao() + ")");
        IO.println("Cliente: " + os.getVeiculo().getCliente().getNome());
        IO.println("---     ---     ---");
        IO.println("Itens da OS: ");

        for (ItemOS item : os.getItensOS()) {
            IO.println(" -> " + item.getServico().getDescricao() + " | R$ " + item.getValorServico());
            if (item.getObservacao() != null && !item.getObservacao().isEmpty()) {
                IO.println("Obs: " + item.getObservacao());
            }
        }

        IO.println("Total: R$" + os.getTotal());
        IO.println("Pontos ganhos: " + (os.getItensOS().size() * Servico.pontos));
    }
}
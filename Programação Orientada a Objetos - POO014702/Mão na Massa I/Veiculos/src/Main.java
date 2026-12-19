public class Main{
    public static void main(String[] args){

        Marca hyundai = new Marca("Hyundai");
        Cor branca = new Cor("Branca");
        Modelo hb20 = new Modelo("HB20", ECategoria.PADRAO, hyundai, 116, ETipoCombustivel.FLEX);
        Cliente rafael = new Cliente("Rafael Silva", "(48)999993236", "rafaelds@live.com", "30/05/2026");
        Veiculo meuCarro = new Veiculo("POO0147", hb20, branca, rafael);

        print(meuCarro);
    }

    public static void print(Veiculo v){

        System.out.println("--- DETALHES DO VEÍCULO ---");
        System.out.println("Cliente: " + v.getCliente().getNome());
        System.out.println("Placa: " + v.getPlaca());
        System.out.println("Marca: " + v.getModelo().getMarca().getNome());
        System.out.println("Modelo: " + v.getModelo().getDescricao());
        System.out.println("Categoria: " + v.getModelo().getCategoria());
        System.out.println("Potência: " + v.getModelo().getMotor().getPotencia() + " cv");
        System.out.println("Combustível: " + v.getModelo().getMotor().getTipoCombustivel());
    }
}
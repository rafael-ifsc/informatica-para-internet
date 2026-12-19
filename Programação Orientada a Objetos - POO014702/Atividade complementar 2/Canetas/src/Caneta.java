public class Caneta {
    private String modelo;
    private String cor;
    private double ponta;

    // Construtor 1: Vazio (cria uma caneta genérica por padrão)
    public Caneta() {
        this.modelo = "Genérica";
        this.cor = "Indefinida";
        this.ponta = 0.0;
    }

    // Construtor 2: Recebe apenas o modelo e a cor (define a ponta como 0.7 automaticamente)
    public Caneta(String modelo, String cor) {
        this.modelo = modelo;
        this.cor = cor;
        this.ponta = 0.7;
    }

    // Construtor 3: Completo (você define todos os detalhes na hora de criar)
    public Caneta(String modelo, String cor, double ponta) {
        this.modelo = modelo;
        this.cor = cor;
        this.ponta = ponta;
    }

    // Método para mostrar os dados no console
    public void imprimirDados() {
        System.out.println("Caneta -> Modelo: " + modelo + " | Cor: " + cor + " | Ponta: " + ponta);
    }
}

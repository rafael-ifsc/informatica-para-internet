public class Main {
    public static void main(String[] args) {

        // Usando o Construtor 1 (Vazio)
        Caneta caneta1 = new Caneta();

        // Usando o Construtor 2 (Só modelo e cor)
        Caneta caneta2 = new Caneta("Bic", "Azul");

        // Usando o Construtor 3 (Completo)
        Caneta caneta3 = new Caneta("Faber-Castell", "Preta", 0.5);

        // Imprimindo os resultados
        System.out.println("--- Testando Sobrecarga de Construtores ---");
        caneta1.imprimirDados();
        caneta2.imprimirDados();
        caneta3.imprimirDados();
    }
}

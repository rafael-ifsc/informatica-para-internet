public class Main {
    public static void main(String[] args) {
        // Instanciando os objetos usando as classes que você acabou de criar
        Triangulo meuTriangulo = new Triangulo(5.0, 10.0);
        Quadrado meuQuadrado = new Quadrado(4.0);
        Circulo meuCirculo = new Circulo(2.5);

        // Imprimindo os resultados
        System.out.println("--- Dados das Figuras Geométricas ---");
        meuTriangulo.imprimirDados();
        meuQuadrado.imprimirDados();
        meuCirculo.imprimirDados();
    }
}

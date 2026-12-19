public class Triangulo {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    public void imprimirDados() {
        System.out.println("Triângulo -> Base: " + base + " | Altura: " + altura);
    }
}

public class Medicamento{
    private String nome;
    private String fabricante;

    public Medicamento(String nome, String fabricante){
        this.nome = nome;
        this.fabricante = fabricante;
    }

    public String getNome() {
        return nome;
    }
    public String getFabricante() {
        return fabricante;
    }
}
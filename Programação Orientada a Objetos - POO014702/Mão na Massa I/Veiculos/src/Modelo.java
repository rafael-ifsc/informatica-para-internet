public class Modelo{
    private String descricao;
    private ECategoria categoria;
    private Marca marca;
    private Motor motor;

    public Modelo(String descricao, ECategoria categoria, Marca marca, int potenciaMotor, ETipoCombustivel tipoCombustivel){
        this.descricao = descricao;
        this.categoria = categoria;
        this.marca = marca;

        this.motor = new Motor(potenciaMotor, tipoCombustivel);
    }
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public ECategoria getCategoria() {
        return categoria;
    }
    public void setCategoria(ECategoria categoria) {
        this.categoria = categoria;
    }

    public Marca getMarca() {
        return marca;
    }
    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Motor getMotor() {
        return motor;
    }
    public void setMotor(Motor motor) {
        this.motor = motor;
    }
}
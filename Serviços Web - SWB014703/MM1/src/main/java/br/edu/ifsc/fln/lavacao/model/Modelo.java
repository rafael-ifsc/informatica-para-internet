package br.edu.ifsc.fln.lavacao.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "modelo")
public class Modelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "A descrição é obrigatória.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String descricao;

    @ManyToOne(optional = false)
    @JoinColumn(name = "marca_id", nullable = false)
    private Marca marca;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false)
    private ECategoria categoria = ECategoria.PADRAO;

    @Valid
    @Embedded
    private Motor motor = new Motor();

    public Modelo() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Marca getMarca() { return marca; }
    public void setMarca(Marca marca) { this.marca = marca; }

    public ECategoria getCategoria() { return categoria; }
    public void setCategoria(ECategoria categoria) {
        this.categoria = categoria != null ? categoria : ECategoria.PADRAO;
    }

    public Motor getMotor() { return motor; }
    public void setMotor(Motor motor) { this.motor = motor != null ? motor : new Motor(); }
}

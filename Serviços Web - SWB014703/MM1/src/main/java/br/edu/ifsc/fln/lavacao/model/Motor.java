package br.edu.ifsc.fln.lavacao.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.PositiveOrZero;

@Embeddable
public class Motor {

    @PositiveOrZero(message = "A potência não pode ser negativa.")
    @Column(name = "potencia")
    private int potencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_combustivel", length = 20)
    private ETipoCombustivel tipoCombustivel;

    public Motor() {
    }

    public int getPotencia() { return potencia; }
    public void setPotencia(int potencia) { this.potencia = potencia; }

    public ETipoCombustivel getTipoCombustivel() { return tipoCombustivel; }
    public void setTipoCombustivel(ETipoCombustivel tipoCombustivel) { this.tipoCombustivel = tipoCombustivel; }
}

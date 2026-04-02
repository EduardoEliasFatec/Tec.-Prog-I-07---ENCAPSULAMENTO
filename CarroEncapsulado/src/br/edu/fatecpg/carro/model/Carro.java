package br.edu.fatecpg.carro.model;

public class Carro {

    private String marca;
    private double consumo;
    private double capacidadeTanque;

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        if (consumo > 0) {
            this.consumo = consumo;
        }
    }

    public double getCapacidadeTanque() {
        return capacidadeTanque;
    }

    public void setCapacidadeTanque(double capacidadeTanque) {
        if (capacidadeTanque > 0) {
            this.capacidadeTanque = capacidadeTanque;
        }
    }

    public double calcularCustoParaEncher(double precoGasolina) {
        return capacidadeTanque * precoGasolina;
    }
}
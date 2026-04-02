package br.edu.fatecpg.carro.view;
import br.edu.fatecpg.carro.model.Carro;

public class Main {
    public static void main(String[] args) {

        Carro c = new Carro();

        c.setMarca("Ford");
        c.setConsumo(10);
        c.setCapacidadeTanque(50);

        double valor = c.calcularCustoParaEncher(5.50);

        System.out.println("Custo para encher: " + valor);
    }
}
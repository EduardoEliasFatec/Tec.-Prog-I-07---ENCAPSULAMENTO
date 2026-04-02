package br.edu.fatecpg.conta.view;
import br.edu.fatecpg.conta.model.ContaBancaria;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria("Eduardo Elias");

        conta.depositar(1000);
        conta.sacar(300);
        conta.sacar(1000);

        System.out.println("Saldo: " + conta.getSaldo());
    }
}
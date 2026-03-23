package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class TesteVeiculo {
    public static void main(String[] args) {

        Veiculo veiculo1 = new Veiculo("Carlos Lobato", "ABC1D23");
        veiculo1.abastecerCombustivel(20.5);
        veiculo1.consumirCombustivel(12.6);

        System.out.println("\nMotorista: " + veiculo1.getMotorista() + "\nPlaca: " + veiculo1.getPlaca() + "\nCombustível: " + veiculo1.getCombustivel() + "L");
    }
}

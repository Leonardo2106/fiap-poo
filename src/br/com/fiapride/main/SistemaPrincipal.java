package br.com.fiapride.main;

import br.com.fiapride.model.Passageiro;
import br.com.fiapride.model.GarrafinhaDAgua;

import java.util.Scanner;

public class SistemaPrincipal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        boolean comGas = false;

        Passageiro passageiro1 = new Passageiro("Ana Silva", "222");
        System.out.println("Regarga passageiro 1");
        passageiro1.adicionarSaldo(50.0);

        Passageiro passageiro2 = new Passageiro("Carlos Souza", "98765432111");
        System.out.println("Regarga passageiro 2");
        passageiro2.adicionarSaldo(12.5);

        System.out.println("--- Sistema FiapRide ---");
        System.out.println("Passageiro: " + passageiro1.nome + " | Saldo: R$ " + passageiro1.saldo + " | CPF: " + passageiro1.cpf);
        System.out.println("Passageiro: " + passageiro2.nome + " | Saldo: R$ " + passageiro2.saldo + " | CPF: " + passageiro2.cpf);

        System.out.println("Pagando viagem do passageiro 1");
        passageiro1.pagarViagem(20);
        System.out.println("Pagando viagem do passageiro 2");
        passageiro2.pagarViagem(20);

        // PARTE ADICIONADA
        System.out.println("\nBem-vindo ao WaterHealth");

        System.out.println("\nADD GARRAFINHA");

        System.out.print("\nCor da tampa:\t");
        String corDaTampa = scanner.nextLine();

        System.out.print("Marca:\t");
        String marca = scanner.nextLine();

        System.out.print("Com gás? (s/n):\t");
        String comGasAsk = scanner.nextLine().trim().toLowerCase();

        while (!comGasAsk.equals("s") && !comGasAsk.equals("n")) {
            System.out.println("\nERRO! Resposta invalida!");

            System.out.print("Com gás? (s/n):\t");
            comGasAsk = scanner.nextLine().trim().toLowerCase();
        }

        // Setando boolean de acordo com as resposta
        if (comGasAsk.equalsIgnoreCase("s")) {
            comGas = true;
        } else {
            comGas = false;
        }

        System.out.print("Volume do liquido (0,00):\t");
        double volumeAtual = scanner.nextDouble();

        // Evita respostas que não entram no limite e as que ultrapassam o limite
        while (volumeAtual < 0 || volumeAtual > 1) {
            System.out.println("\nERRO! Volume invalido!");

            System.out.print("Volume do liquido (0,00):\t");
            volumeAtual = scanner.nextDouble();
        }

        System.out.print("Pureza (0,00):\t");
        double pureza = scanner.nextDouble();

        while (pureza < 0 || pureza > 1) {
            System.out.println("\nERRO! Pureza invalida!");

            System.out.print("Pureza (0,00):\t");
            pureza = scanner.nextDouble();
        }

        // Declarando garrafinha
        GarrafinhaDAgua garrafinha = new GarrafinhaDAgua(corDaTampa, marca, pureza, volumeAtual, comGas);

        System.out.println("\n========== GARRAFINHA ==========\n");
        System.out.println(garrafinha);
        System.out.println("================================");

        System.out.println("\nAções:");

        while (true) {
            System.out.println("\n1. Abrir tampa da Garrafinha");
            System.out.println("2. Fechar tampa da Garrafinha");
            System.out.println("3. Derramar liquido da Garrafinha");
            System.out.println("4. Verificar pureza");
            System.out.println("5. Sair");

            System.out.print("\nEscolha (1-5):\t");
            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1: garrafinha.abrirTampa(); continue;
                case 2: garrafinha.fecharTampa(); continue;
                case 3: garrafinha.derramarLiquido(); continue;
                case 4: garrafinha.verificarPureza(); continue;
                case 5: System.exit(0); break;
            }
        }
    }
}

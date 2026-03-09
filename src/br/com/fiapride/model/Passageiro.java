package br.com.fiapride.model;

public class Passageiro {
    public String nome;
    public String cpf;
    public double saldo;

    public Passageiro(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
        this.saldo = 0.00;
    }

    public void adicionarSaldo(double valor){
        if (valor <= 0){
            System.out.println("Erro: O valor deve ser maior que zero.");
            return;
        }
        this.saldo += valor;
        System.out.println("Recarga realizada. Novo saldo: R$" + this.saldo);
        return;
    }

    public void pagarViagem(double custo){
        if (custo <= 0){
            System.out.println("Erro: O valor deve ser maior que zero.");
            return;
        }
        if (this.saldo < custo){
            System.out.println("Erro: Você não tem dinheiro suficiente para pagar.");
        }
        this.saldo -= custo;
        System.out.println("Viagem paga com sucesso. Saldo atual: R$" + this.saldo);
        return;
    }
}
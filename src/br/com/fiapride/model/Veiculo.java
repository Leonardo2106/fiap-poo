package br.com.fiapride.model;

public class Veiculo {
    private String motorista;
    private String placa;
    private double combustivel;

    // construtor
    public Veiculo(String motorista, String placa) {
        this.setMotorista(motorista);
        this.setPlaca(placa);
        this.setCombustivel(0.0); // por padrão começa com 0.0
    }
    // Setters e Getters
    public String getMotorista() {
        return motorista;
    }

    private void setMotorista(String motorista) {
        if (motorista == null || motorista.isBlank()) {
            System.out.println("\n[ALERTA - Nome do motorista] Este campo não pode ser vazio");
            return;
        }

        this.motorista = motorista;
    }

    public double getCombustivel() {
        return combustivel;
    }

    private void setCombustivel(double combustivel) {
        if (combustivel < 0) {
            System.out.println("[ERRO] O valor precisa ser maior que zero");
            return;
        }

        this.combustivel = combustivel;
    }

    public String getPlaca() {
        return placa;
    }

    private void setPlaca(String placa) {
        if (placa == null || placa.isBlank()) {
            System.out.println("\n[ALERTA - Placa do veículo] Este campo não pode ser vazio");
            return;
        } else if (!placa.matches("^[A-Z]{3}[0-9]{1}[A-Z]{1}[0-9]{2}")){
            System.out.println("\n[ALERTA - Placa do veículo] A placa do veículo precisa estar de acordo com o padrão (AAA0A00)");
        }

        this.placa = placa;
    }

    public void abastecerCombustivel(double valor) {
        if (valor <= 0) {
            System.out.println("[ALERTA - Abastecer] O valor precisa ser maior que zero");
            return;
        }

        this.combustivel += valor;
        System.out.println("\n[STATUS] Combustivel abastecido com sucesso!\n Valor atual: " + this.combustivel + "L");
    }

    public void consumirCombustivel(double valor) {
        if (valor <= 0) {
            System.out.println("[ALERTA - Consumir] O valor precisa ser maior que zero");
            return;
        }

        this.combustivel -= valor;
        System.out.println("\n[STATUS] Combustivel consumido com sucesso!\n Valor atual: " + this.combustivel + "L");
    }
}

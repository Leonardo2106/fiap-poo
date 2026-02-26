package br.com.fiapride.model;

public class GarrafinhaDAgua {

    public String corDaTampa;
    public String marca;

    public double pureza;
    public double volumeAtual;

    public boolean comGas;
    private boolean tampaAberta;

    public GarrafinhaDAgua(String corDaTampa, String marca, double pureza, double volumeAtual, boolean comGas) {
        this.corDaTampa = corDaTampa;
        this.marca = marca;
        this.pureza = pureza;
        this.volumeAtual = volumeAtual;
        this.comGas = comGas;
        this.tampaAberta = false; // Por padrão começa fechada
    }

    public boolean abrirTampa() {
        if (!tampaAberta) {
            tampaAberta = true;
            System.out.println("\n[RESULTADO] Você abriu a tampa da Garrafinha");
            return true;
        } else {
            System.out.println("\n[RESULTADO] A tampa da garrafinha já está aberta");
            return false;
        }
    }

    public boolean fecharTampa() {
        if (tampaAberta) {
            tampaAberta = false;
            System.out.println("\n[RESULTADO] Você fechou a tampa da Garrafinha");
            return true;
        } else {
            System.out.println("\n[RESULTADO] A tampa da garrafinha já está fechada");
            return false;
        }
    }

    public String derramarLiquido() {
        String resultado;

        if (!tampaAberta) {
            resultado = "Abra a tampa da Garrafinha antes de derramar o líquido.";
        } else if (this.volumeAtual <= 0) {
            resultado = "Não possui líquido armazenado na Garrafinha.";
        } else {
            this.volumeAtual = 0;
            resultado = "Você derramou o líquido da Garrafinha.";
        }

        System.out.printf("\n[RESULTADO] %s\n", resultado);
        return resultado;
    }

    public String verificarPureza() {
        String resultado;

        if (this.pureza >= 0.90) {
            resultado = "Seguro para beber!";
        } else {
            resultado = "Não é seguro para beber!";
        }

        System.out.printf("\n[RESULTADO] %s\n", resultado);
        return resultado;
    }

    @Override
    public String toString() {
        return String.format(
                "Cor da tampa: %s\nMarca: %s\nPureza: %.0f%%\nVolume atual: %.0f%%\nCom gás: %b\nTampa aberta: %b\n",
                corDaTampa.toUpperCase(),
                marca.toUpperCase(),
                (pureza * 100),
                (volumeAtual * 100),
                comGas,
                tampaAberta
        );
    }
}
package br.com.fiapride.model;

public class GarrafinhaDAgua {

    private String corDaTampa;
    private String marca;

    private double pureza;
    private double volumeAtual;

    private boolean comGas;
    private boolean tampaAberta;

    public GarrafinhaDAgua(String corDaTampa, String marca, double pureza, double volumeAtual, boolean comGas) {
        this.setCorDaTampa(corDaTampa);
        this.setMarca(marca);
        this.setPureza(pureza);
        this.setVolumeAtual(volumeAtual);
        this.setComGas(comGas);
        this.setTampaAberta(false); // Por padrão começa fechada
    }

    public String getCorDaTampa() {
        return corDaTampa;
    }

    private void setCorDaTampa(String corDaTampa) {
        if (corDaTampa == null || corDaTampa.isBlank()) {
            System.out.println("\n[ALERTA - Cor Da Tampa] Este campo não pode ser vazio");
            return;
        }

        this.corDaTampa = corDaTampa;

    }

    public String getMarca() {
        return marca;
    }

    private void setMarca(String marca) {
        if (marca == null || marca.isBlank()) {
            System.out.println("\n[ALERTA - Marca] Este campo não pode ser vazio");
            return;
        }

        this.marca = marca;
    }

    public double getPureza() {
        return pureza;
    }

    private void setPureza(double pureza) {
        if (pureza < 0) {
            System.out.println("\n[ALERTA - Pureza] O valor não pode ser negativo.\n");
        } else if (pureza > 1) {
            System.out.println("\n[ALERTA - Pureza] O valor não pode ultrapassar 1.0.\n");
        }

        this.pureza = pureza;
    }

    public double getVolumeAtual() {
        return volumeAtual;
    }

    private void setVolumeAtual(double volumeAtual) {
        if (volumeAtual < 0) {
            System.out.println("\n[ALERTA - Volume Atual] O valor não pode ser negativo.\n");
        } else if (volumeAtual > 1) {
            System.out.println("\n[ALERTA - Volume Atual] O valor não pode ultrapassar 1.0.\n");
        }

        this.volumeAtual = volumeAtual;
    }

    public boolean isComGas() {
        return comGas;
    }

    private void setComGas(boolean comGas) {
        this.comGas = comGas;
    }

    public boolean isTampaAberta() {
        return tampaAberta;
    }

    private void setTampaAberta(boolean tampaAberta) {
        this.tampaAberta = tampaAberta;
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
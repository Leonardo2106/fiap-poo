## Checkpoint 1

**Data**: 23/03/2026  
**Aluno**: Leonardo de Magalhães Piassa | RM 563663

### Objetivo:

Você acaba de ser contratado como Desenvolvedor Júnior na equipe do FiapRide. Seu primeiro dia de
trabalho não será criando nada do zero. O gerente de projeto te chamou e disse:

> "Um estagiário antigo tentou criar o sistema de cadastro dos carros do aplicativo. O código dele até
funciona e roda no console, mas está uma bagunça! Não tem segurança nenhuma, os nomes não fazem
sentido e a arquitetura fere todas as boas práticas. Precisamos que você arrume isso antes que vá para
produção."

### Arquivos:

**1. br.com.fiapride.model**

```java
package br.com.fiapride.model;

public class veiculos {

    public String individuo;
    public String pl;
    public int gas;

    public void adicionar(int v) {
        gas = gas + v;
    }

    public void gasta(double v) {
        gas = gas - v;
    }
}
```

[Arquivo corrigido - Veiculo.java](../model/Veiculo.java)

**Notas**:
- Classe com inicial minúscula e no plural: veiculos;
- Nome das variáveis totalmente sem sentido;
- Método `gasta()` recebendo double em vez de int.

**Correções**:
- **Classe**: Veiculo;
- **Nome das variáveis**: motorista; placa; combustive (para evitar generalização como: gasolina/etanol) e valor;
- **Correção de tipo de variável e métodos**: **double** combustivel; abastecerCombustivel(double valor); consumirCombustivel(double valor).

**Adições**:
- Construtor: Veiculo;
- Getters e Setters;
- Regras e condições.

<br/>

**2. br.com.fiapride.main**

```java
import br.com.fiapride.model.veiculos;

public class principal {
    public static void main(String[] args) {

        veiculos v1 = new veiculos();
        v1.individuo = "Carlos";
        v1.pl = "ABC-1234";
        v1.gas = -10;
        v1.adicionar(50);
        v1.gasta(100);
        System.out.println("Dono: " + v1.individuo + " | Placa: " + v1.pl + " | Gaso lina: " + v1.gas);

    }
}
```

[Arquivo corrigido - TesteVeiculo.java](../main/TesteVeiculo.java)

**Notas**:
- `gas` recebendo **-10**, logo, valor negativo;
- Código desorganizado e com segurança e informações rasas;

**Correções**:
- **Construtor**: `Veiculo veiculo1 = new Veiculo(params)`;
- **Segurança**: não pode alterar diretamente os atributos do objeto;
- **Informações com mais detalhe**.

<br/>

### Diagrama Astah

imagem:
![img.png](diagramaAstah.png)
Arquivo: [POO-2026.asta](POO-2026.asta)
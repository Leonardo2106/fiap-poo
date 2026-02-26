# Exercício OOP

> **Aula 01 - 25/02/2026**
>
> **Professor**: Ygor Moraes Martins dos Anjos

**Aluno**: [Leonardo de Magalhães Piassa](mailto:rm563663@fiap.com.br) | RM 563663

#

<br/>

### Baseado em:

- [arquivo (exercicio.txt)](src/br/com/fiapride/statics/exercicio.txt) - Atividade enviada dia **11/02/2026**

**Comentário do professor**:

![img.png](src/br/com/fiapride/statics/comentario-professor.png)

<br/>

### Astah UML

- [OOP-25-02-2026.asta](src/br/com/fiapride/statics/OOP-25-02-2026.asta)

<br/>

### Ajustes aplicados no código:

1. **Definindo a classe e seus atributos** | [GarrafinhaDAgua.java](src/br/com/fiapride/model/GarrafinhaDAgua.java)
```java
public class GarrafinhaDAgua{
    public String corDaTampa;
    public String marca;
    
    public double pureza;
    public double volumeAtual;
    
    public boolean comGas;
    private boolean tampaAberta;
}
```

2. **Métodos:** | [GarrafinhaDAgua.java](src/br/com/fiapride/model/GarrafinhaDAgua.java)

- `abrirTampa()`

```java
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
```

- `fecharTampa()`

```java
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
```

- `derramarLiquido()`

```java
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
```

- `verificarPureza()`

```java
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
```

3. Boas práticas | [SistemaPrincipal.java](src/br/com/fiapride/main/SistemaPrincipal.java)

```java
// Evita respostas que não entram no limite e as que ultrapassam o limite
while (volumeAtual < 0 || volumeAtual > 1) {
    System.out.println("\nERRO! Volume invalido!");

    System.out.print("Volume do liquido (0,00):\t");
    volumeAtual = scanner.nextDouble();
}
```

```java
// Switch simples e pouco verboso
switch (opcao) {
    case 1: garrafinha.abrirTampa(); continue;
    case 2: garrafinha.fecharTampa(); continue;
    case 3: garrafinha.derramarLiquido(); continue;
    case 4: garrafinha.verificarPureza(); continue;
    case 5: System.exit(0); break;
}
```

**[Link Fluxograma (miro)](https://miro.com/app/board/uXjVG6Zq1hI=/?share_link_id=874457607709)**

#


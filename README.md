# Exercício OOP

> **Aula 01 - 25/02/2026**  
> **Professor:** Ygor Moraes Martins dos Anjos

**Aluno:** [Leonardo de Magalhães Piassa](mailto:rm563663@fiap.com.br)  
**RM:** 563663

---

## Sobre a atividade

Este repositório apresenta a resolução e os ajustes aplicados em um exercício de **Programação Orientada a Objetos (POO)**, com foco na modelagem da classe `GarrafinhaDAgua`.

A proposta foi estruturar a classe de forma mais funcional, aplicando métodos coerentes com o objeto representado e melhorando a lógica geral do código.

---

## Arquivos de referência

### Base da atividade
- [arquivo (exercicio.txt)](src/br/com/fiapride/statics/exercicio.txt) — atividade enviada em **11/02/2026**

### Comentário do professor
![Comentário do professor](src/br/com/fiapride/statics/comentario-professor.png)
*02/11/2026

### Diagrama UML
- [POO-2026.asta](src/br/com/fiapride/statics/POO-2026.asta)

---

## Classe desenvolvida

### `GarrafinhaDAgua.java`

A classe representa uma garrafinha d’água no mundo real, contendo características físicas e comportamentos básicos.

### Atributos da classe

```java
public class GarrafinhaDAgua {
    public String corDaTampa;
    public String marca;

    public double pureza;
    public double volumeAtual;

    public boolean comGas;
    private boolean tampaAberta;
}
```

### O que cada atributo representa

- `corDaTampa`: cor da tampa da garrafinha
- `marca`: marca do produto
- `pureza`: nível de pureza da água
- `volumeAtual`: quantidade de líquido armazenado
- `comGas`: informa se a bebida é com gás ou sem gás
- `tampaAberta`: controla se a tampa está aberta ou fechada

---

## Métodos implementados

### `abrirTampa()`

**Função:**  
Abre a tampa da garrafinha.

**Regra:**  
Se a tampa já estiver aberta, o método apenas informa isso no console.

**Objetivo no sistema:**  
Permitir que outras ações, como `derramarLiquido()`, só funcionem quando a tampa estiver aberta.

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

---

### `fecharTampa()`

**Função:**  
Fecha a tampa da garrafinha.

**Regra:**  
Se a tampa já estiver fechada, o método informa isso ao usuário.

**Objetivo no sistema:**  
Garantir que a garrafinha volte ao estado fechado e impedir ações inadequadas, como derramar líquido com a tampa fechada.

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

---

### `derramarLiquido()`

**Função:**  
Esvazia completamente o conteúdo da garrafinha.

**Regras:**
- só pode derramar se a tampa estiver aberta
- se a garrafinha já estiver vazia, o sistema informa isso

**Objetivo no sistema:**  
Simular o comportamento de derramar o líquido de forma lógica, respeitando o estado atual do objeto.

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

---

### `verificarPureza()`

**Função:**  
Analisa se a água está adequada para consumo com base no valor de pureza.

**Regra:**
- se `pureza >= 0.90`, a água é considerada segura
- abaixo disso, não é considerada segura para beber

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

---

## Boas práticas aplicadas

Além da modelagem da classe, também foram realizados ajustes no arquivo `SistemaPrincipal.java` para melhorar a interação com o usuário e a validação dos dados.

### Validação de entrada

Foi utilizada uma estrutura de repetição para impedir valores inválidos no volume da garrafinha:

```java
while (volumeAtual < 0 || volumeAtual > 1) {
    System.out.println("\nERRO! Volume invalido!");

    System.out.print("Volume do liquido (0,00):\t");
    volumeAtual = scanner.nextDouble();
}
```

**Objetivo:**  
Garantir que o volume informado esteja dentro de um intervalo válido.

---

### Estrutura de menu com `switch`

Foi utilizado um `switch` simples e direto para tornar o código mais limpo e menos verboso:

```java
switch (opcao) {
    case 1: garrafinha.abrirTampa(); continue;
    case 2: garrafinha.fecharTampa(); continue;
    case 3: garrafinha.derramarLiquido(); continue;
    case 4: garrafinha.verificarPureza(); continue;
    case 5: System.exit(0); break;
}
```

**Objetivo:**  
Melhorar a organização das ações disponíveis para o usuário no sistema principal.

---

## Fluxograma

- [Link do Fluxograma (Miro)](https://miro.com/app/board/uXjVG6Zq1hI=/?share_link_id=874457607709)

---

## Resumo

Este exercício foi importante para praticar conceitos fundamentais de **orientação a objetos em Java**, como:

- definição de classes e atributos
- encapsulamento de estados
- criação de métodos com regras de negócio
- validação de entradas
- organização da lógica principal do programa

A modelagem da classe `GarrafinhaDAgua` buscou representar um objeto do mundo real de forma simples, funcional e coerente com a proposta da atividade.

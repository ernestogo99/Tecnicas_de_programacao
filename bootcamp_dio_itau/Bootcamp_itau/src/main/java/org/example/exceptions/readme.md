# ☕ Exceptions em Java

## 📑 Sumário

1. [Introdução](#-1-introdução)
2. [O que são Exceptions?](#-2-o-que-são-exceptions)
3. [Hierarquia de Exceptions](#-3-hierarquia-de-exceptions)
4. [Tipos de Exceptions](#-4-tipos-de-exceptions)
5. [Tratamento de Exceptions](#-5-tratamento-de-exceptions)
    - [try e catch](#51-try-e-catch)
    - [Múltiplos catch](#52-múltiplos-catch)
    - [finally](#53-finally)
    - [try-with-resources](#54-try-with-resources)
6. [Lançamento de Exceptions](#-6-lançamento-de-exceptions)
    - [throw](#61-throw)
    - [throws](#62-throws)
7. [Criando Exceptions Personalizadas](#-7-criando-exceptions-personalizadas)
8. [Propagação de Exceptions](#-8-propagação-de-exceptions)
9. [Boas Práticas](#-9-boas-práticas)
10. [Exemplo Prático](#-10-exemplo-prático)
11. [Exercícios para Fixação](#-11-exercícios-para-fixação)
12. [Referências](#-12-referências)

---

## 📌 1. Introdução

Durante a execução de um programa, podem ocorrer situações inesperadas que impedem a execução normal do código.

Alguns exemplos são:

- Divisão por zero.
- Tentativa de acessar uma posição inexistente de um array.
- Acesso a uma referência nula.
- Falha na leitura de um arquivo.
- Tentativa de converter um texto inválido em número.
- Falha na conexão com um banco de dados.

Em Java, esses problemas podem ser tratados por meio do mecanismo de **Exceptions (exceções)**.

O tratamento de exceções permite identificar situações inesperadas, controlar o fluxo da aplicação e evitar que erros sejam tratados de maneira inadequada.

## 📌 2. O que são Exceptions?

Uma `Exception` representa uma situação anormal que ocorre durante a execução de um programa e que pode interromper o fluxo normal das instruções.

Quando uma exceção acontece, o Java cria um objeto que representa o problema e procura um mecanismo capaz de tratá-lo.

Exemplo:

```java
public class Main {
    public static void main(String[] args) {

        int resultado = 10 / 0;

        System.out.println(resultado);
    }
}
```

Nesse exemplo, ocorre uma `ArithmeticException`, pois não é possível realizar uma divisão inteira por zero.

Consequentemente, a execução é interrompida antes que o resultado seja exibido.

### Por que tratar Exceptions?

O tratamento de exceções permite:

- Evitar encerramentos inesperados da aplicação.
- Apresentar mensagens mais claras ao usuário.
- Separar o fluxo normal do programa das situações excepcionais.
- Facilitar a identificação e correção de problemas.
- Garantir que determinados recursos sejam liberados adequadamente.

---

## 📌 3. Hierarquia de Exceptions

Em Java, as exceções fazem parte de uma hierarquia de classes que possui como classe principal `Throwable`.

A estrutura simplificada é:

```text
Object
  |
  Throwable
  |
  |----------------------|
  |                      |
 Error                Exception
                        |
                 RuntimeException
```

### Throwable

É a superclasse de todos os objetos que podem ser lançados com `throw` e capturados com `catch`.

Possui duas ramificações principais:

- `Error`: representa problemas graves relacionados ao ambiente de execução ou à JVM.
- `Exception`: representa situações que uma aplicação pode tratar.

### Error

Representa problemas geralmente graves, que normalmente não devem ser tratados pela aplicação.

Exemplos:

```java
OutOfMemoryError
StackOverflowError
```

**Importante:** embora `Error` possa ser capturado tecnicamente, normalmente não é recomendado tentar recuperar a aplicação desses problemas.

### Exception

Representa situações excepcionais que podem ser tratadas pela aplicação.

Exemplos:

```java
IOException
SQLException
ClassNotFoundException
```

A classe `Exception` possui uma divisão importante entre exceções verificadas e não verificadas.

---

## 📌 4. Tipos de Exceptions

Em Java, podemos classificar as exceções em dois grupos principais.

### 4.1 Checked Exceptions

São exceções verificadas pelo compilador.

Quando um método pode lançar uma Checked Exception, o código que o utiliza precisa:

- Tratar a exceção utilizando `try-catch`; ou
- Declarar sua propagação utilizando `throws`.

Exemplo:

```java
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {
            FileReader arquivo = new FileReader("dados.txt");

        } catch (IOException e) {
            System.out.println("Erro ao abrir o arquivo.");
        }
    }
}
```

Nesse caso, `FileReader` pode lançar uma `IOException`, pois o arquivo pode não existir ou não estar acessível.

Outros exemplos:

| Exception | Descrição |
|---|---|
| `IOException` | Erros relacionados à entrada e saída de dados. |
| `SQLException` | Erros relacionados ao banco de dados. |
| `ClassNotFoundException` | Classe não encontrada durante o carregamento. |
| `FileNotFoundException` | Arquivo não encontrado. |

### 4.2 Unchecked Exceptions

São exceções que não precisam ser declaradas ou tratadas obrigatoriamente pelo compilador.

Normalmente representam erros de programação, utilização incorreta de métodos ou situações inválidas durante a execução.

São subclasses de `RuntimeException`.

Exemplo:

```java
public class Main {

    public static void main(String[] args) {

        int[] numeros = {10, 20, 30};

        System.out.println(numeros[5]);
    }
}
```

Nesse exemplo, ocorre uma `ArrayIndexOutOfBoundsException`, pois tentamos acessar uma posição inexistente do array.

Outros exemplos:

| Exception | Descrição |
|---|---|
| `NullPointerException` | Tentativa de utilizar uma referência nula. |
| `ArithmeticException` | Operação aritmética inválida, como divisão inteira por zero. |
| `ArrayIndexOutOfBoundsException` | Acesso a uma posição inválida de um array. |
| `NumberFormatException` | Conversão de texto para número em formato inválido. |
| `IllegalArgumentException` | Argumento inválido fornecido a um método. |
| `ClassCastException` | Conversão incompatível entre tipos. |

### 4.3 Comparação entre Checked e Unchecked

| Característica | Checked | Unchecked |
|---|---|---|
| Verificada pelo compilador | Sim | Não |
| Obrigatório tratar ou declarar | Sim | Não |
| Classe principal | `Exception` (exceto RuntimeException) | `RuntimeException` |
| Exemplo | `IOException` | `NullPointerException` |

**Dica para memorizar:**

- Checked: o compilador exige tratamento ou declaração.
- Unchecked: o compilador não exige tratamento ou declaração.

---

## 📌 5. Tratamento de Exceptions

Java oferece algumas estruturas para tratar exceções e controlar o fluxo da aplicação.

### 5.1 try e catch

O bloco `try` contém o código que pode gerar uma exceção.

O bloco `catch` captura e trata uma exceção específica.

Exemplo:

```java
public class Main {

    public static void main(String[] args) {

        try {
            int resultado = 10 / 0;

            System.out.println(resultado);

        } catch (ArithmeticException e) {

            System.out.println("Não é possível dividir por zero.");
        }

        System.out.println("Programa continua executando.");
    }
}
```

Resultado:

```text
Não é possível dividir por zero.
Programa continua executando.
```

Quando a exceção acontece dentro do `try`, a execução daquele bloco é interrompida e o Java procura um `catch` compatível.

### 5.2 Múltiplos catch

Podemos utilizar vários blocos `catch` para tratar diferentes tipos de exceções.

Exemplo:

```java
public class Main {

    public static void main(String[] args) {

        try {
            String texto = null;

            System.out.println(texto.length());

            int resultado = 10 / 0;

        } catch (NullPointerException e) {

            System.out.println("Referência nula.");

        } catch (ArithmeticException e) {

            System.out.println("Erro matemático.");

        }
    }
}
```

**Atenção:** os blocos `catch` são avaliados na ordem em que aparecem. Quando um deles captura a exceção, os demais não são executados.

Também podemos utilizar múltiplas exceções em um mesmo `catch`:

```java
try {

    // Código que pode gerar exceções.

} catch (IOException | SQLException e) {

    System.out.println("Erro ao acessar os dados.");
}
```

Essa estrutura é chamada de *multi-catch*.

### 5.3 finally

O bloco `finally` é utilizado para executar instruções de finalização após o processamento do `try` e dos `catch`.

Normalmente, é utilizado para liberar recursos ou realizar operações de limpeza.

Exemplo:

```java
try {

    System.out.println("Executando operação.");

} catch (Exception e) {

    System.out.println("Ocorreu um erro.");

} finally {

    System.out.println("Finalizando operação.");
}
```

O `finally` normalmente é executado independentemente de ocorrer uma exceção.

Entretanto, existem situações excepcionais em que sua execução não é garantida, como encerramento forçado da JVM.

### 5.4 try-with-resources

O `try-with-resources` permite trabalhar com recursos que implementam `AutoCloseable`, realizando seu fechamento automaticamente ao final da operação.

É especialmente útil para:

- Arquivos.
- Conexões com banco de dados.
- Streams.
- Leitores e escritores.

Exemplo:

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try (BufferedReader reader =
                new BufferedReader(new FileReader("dados.txt"))) {

            System.out.println(reader.readLine());

        } catch (IOException e) {

            System.out.println("Erro ao ler arquivo.");
        }
    }
}
```

Nesse exemplo, o `BufferedReader` é fechado automaticamente, mesmo que ocorra uma exceção.

**Boa prática:** prefira `try-with-resources` para gerenciar recursos que precisam ser fechados.

---

## 📌 6. Lançamento de Exceptions

Além de tratar exceções, podemos lançá-las manualmente quando determinada condição não for atendida.

Para isso, utilizamos as palavras-chave `throw` e `throws`.

### 6.1 throw

A palavra-chave `throw` é utilizada para lançar explicitamente uma exceção.

Exemplo:

```java
public class Main {

    public static void verificarIdade(int idade) {

        if (idade < 18) {
            throw new IllegalArgumentException(
                "A idade deve ser maior ou igual a 18."
            );
        }

        System.out.println("Idade permitida.");
    }

    public static void main(String[] args) {

        verificarIdade(15);
    }
}
```

Nesse exemplo, caso a idade seja inferior a 18, o método lança uma `IllegalArgumentException`.

O `throw` lança um objeto de exceção.

### 6.2 throws

A palavra-chave `throws` é utilizada na assinatura de um método para declarar que ele pode propagar determinadas exceções.

Exemplo:

```java
import java.io.FileReader;
import java.io.IOException;

public class ArquivoService {

    public void lerArquivo() throws IOException {

        FileReader arquivo = new FileReader("dados.txt");

    }
}
```

Nesse caso, o método declara que pode lançar uma `IOException`.

Quem chamar esse método deverá tratar a exceção ou também declarar sua propagação, caso seja uma Checked Exception.

### Diferença entre throw e throws

| Palavra-chave | Finalidade |
|---|---|
| `throw` | Lança uma exceção. |
| `throws` | Declara que um método pode propagar exceções. |

Exemplo comparativo:

```java
// throw
throw new IllegalArgumentException("Valor inválido");

// throws
public void executar() throws IOException {
    // Código que pode gerar IOException.
}
```

---

## 📌 7. Criando Exceptions Personalizadas

Em aplicações maiores, podemos criar nossas próprias exceções para representar situações específicas do domínio da aplicação.

Por exemplo:

- Conta bancária sem saldo suficiente.
- Usuário não encontrado.
- Produto indisponível.
- Operação não permitida.

Para criar uma exceção personalizada, podemos estender `Exception` ou `RuntimeException`.

### 7.1 Custom Exception Checked

Ao estender `Exception`, criamos uma exceção verificada pelo compilador.

```java
public class SaldoInsuficienteException extends Exception {

    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
```

### 7.2 Custom Exception Unchecked

Ao estender `RuntimeException`, criamos uma exceção não verificada pelo compilador.

```java
public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
```

### 7.3 Utilizando uma Exception personalizada

```java
public class ContaBancaria {

    private double saldo;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }

    public void sacar(double valor) {

        if (valor <= 0) {
            throw new IllegalArgumentException(
                "O valor do saque deve ser positivo."
            );
        }

        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente para realizar o saque."
            );
        }

        saldo -= valor;
    }
}
```

Utilizando a classe:

```java
public class Main {

    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria(500);

        try {

            conta.sacar(700);

        } catch (SaldoInsuficienteException e) {

            System.out.println(e.getMessage());
        }
    }
}
```

O método `getMessage()` retorna a mensagem associada à exceção.

**Quando utilizar cada tipo?**

- Estenda `Exception` quando quiser obrigar os chamadores a tratar ou declarar a exceção.
- Estenda `RuntimeException` quando a exceção não precisar de tratamento obrigatório e representar uma condição excepcional da aplicação.

---

## 📌 8. Propagação de Exceptions

A propagação acontece quando um método não trata uma exceção e ela é encaminhada para o método que o chamou.

Exemplo:

```java
public class Main {

    public static void metodoA() {

        metodoB();
    }

    public static void metodoB() {

        metodoC();
    }

    public static void metodoC() {

        throw new RuntimeException("Erro na execução.");
    }

    public static void main(String[] args) {

        try {

            metodoA();

        } catch (RuntimeException e) {

            System.out.println(e.getMessage());
        }
    }
}
```

Nesse exemplo:

1. `main()` chama `metodoA()`.
2. `metodoA()` chama `metodoB()`.
3. `metodoB()` chama `metodoC()`.
4. `metodoC()` lança uma exceção.
5. Como os métodos intermediários não tratam a exceção, ela é propagada até `main()`.
6. O bloco `catch` captura e trata o problema.

Essa propagação permite que o tratamento aconteça em uma camada superior da aplicação.

---

## 📌 9. Boas Práticas

O tratamento de exceções deve ser utilizado para tornar a aplicação mais confiável e facilitar a identificação de problemas.

### 9.1 Evite capturar Exception sem necessidade

Evite capturar todas as exceções indiscriminadamente.

```java
// Evite
try {

    executarOperacao();

} catch (Exception e) {

    System.out.println("Erro.");
}
```

Prefira capturar o tipo específico de exceção quando possível.

### 9.2 Não ignore exceções

Evite blocos `catch` vazios.

```java
// Evite
try {

    executarOperacao();

} catch (Exception e) {

}
```

Ignorar uma exceção pode esconder problemas importantes.

### 9.3 Utilize mensagens claras

As mensagens devem ajudar a identificar o problema.

```java
throw new IllegalArgumentException(
    "O valor do produto deve ser maior que zero."
);
```

### 9.4 Utilize Exceptions personalizadas

Em sistemas maiores, exceções personalizadas ajudam a representar erros específicos das regras de negócio.

### 9.5 Não utilize Exceptions para controlar o fluxo normal

Evite utilizar exceções para situações que podem ser verificadas facilmente com condicionais.

### 9.6 Preserve a causa original

Ao converter uma exceção em outra, preserve a exceção original como causa.

```java
try {

    executarOperacao();

} catch (IOException e) {

    throw new RuntimeException(
        "Não foi possível concluir a operação.",
        e
    );
}
```

Isso permite investigar a origem do problema por meio da cadeia de causas.

### 9.7 Não confunda validação com tratamento de exceções

Sempre que possível, valide entradas antes de executar operações que possam falhar.

Entretanto, a validação não elimina a necessidade de tratar falhas externas, como problemas de rede, arquivos ou banco de dados.

---

## 📌 10. Exemplo Prático

Vamos construir um pequeno exemplo de transferência bancária utilizando uma exceção personalizada.

### Exception personalizada

```java
public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
```

### Classe ContaBancaria

```java
public class ContaBancaria {

    private double saldo;

    public ContaBancaria(double saldo) {
        this.saldo = saldo;
    }

    public void transferir(double valor) {

        if (valor <= 0) {
            throw new IllegalArgumentException(
                "O valor deve ser positivo."
            );
        }

        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                "Saldo insuficiente para transferência."
            );
        }

        saldo -= valor;

        System.out.println("Transferência realizada!");
    }

    public double getSaldo() {
        return saldo;
    }
}
```

### Classe Main

```java
public class Main {

    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria(1000);

        try {

            conta.transferir(1200);

        } catch (SaldoInsuficienteException e) {

            System.out.println(e.getMessage());

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println(
                "Saldo atual: " + conta.getSaldo()
            );
        }
    }
}
```

Resultado:

```text
Saldo insuficiente para transferência.
Saldo atual: 1000.0
```

Observe que:

- A regra de negócio fica dentro da classe `ContaBancaria`.
- A exceção personalizada representa uma situação específica.
- O `throw` lança a exceção quando a regra não é atendida.
- O `catch` realiza o tratamento.
- O `finally` executa a instrução de finalização.

---

## 📌 11. Exercícios para Fixação

1. Qual é a finalidade do mecanismo de Exceptions no Java?

2. Qual é a diferença entre Checked e Unchecked Exceptions?

3. Qual é a superclasse de todas as exceções e erros que podem ser lançados em Java?

4. Qual é a diferença entre `throw` e `throws`?

5. Qual é a finalidade do bloco `finally`?
r
6. O que acontece quando uma exceção não é tratada dentro de um método?

7. Qual é a diferença entre estender `Exception` e `RuntimeException` ao criar uma exceção personalizada?

8. Qual é a vantagem de utilizar `try-with-resources`?

9. Por que não é recomendado utilizar blocos `catch` vazios?

10. Qual é a diferença entre `Error` e `Exception`?

---

## 📌 12. Referências

- [Documentação oficial Java — Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/)
- [Oracle — The Java Tutorials: Catching and Handling Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/handling.html)
- [Oracle — The Java Tutorials: Creating Exception Classes](https://docs.oracle.com/javase/tutorial/essential/exceptions/creating.html)
- [Java API — Throwable](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Throwable.html)
- [Java API — Exception](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Exception.html)

---

**Bons estudos! ☕**
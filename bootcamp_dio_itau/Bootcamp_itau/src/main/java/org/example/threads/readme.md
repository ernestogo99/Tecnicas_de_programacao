# Threads e Runnable no Java

## Sumário

1. [Introdução à programação concorrente](#1-introdução-à-programação-concorrente)
2. [O que é uma Thread?](#2-o-que-é-uma-thread)
3. [Classe Thread](#3-classe-thread)
4. [Interface Runnable](#4-interface-runnable)
5. [Thread vs Runnable](#5-thread-vs-runnable)
6. [Ciclo de vida de uma Thread](#6-ciclo-de-vida-de-uma-thread)
7. [Principais métodos da classe Thread](#7-principais-métodos-da-classe-thread)
8. [Concorrência e compartilhamento de recursos](#8-concorrência-e-compartilhamento-de-recursos)
9. [Sincronização com synchronized](#9-sincronização-com-synchronized)
10. [Problemas comuns em programação concorrente](#10-problemas-comuns-em-programação-concorrente)
11. [Boas práticas](#11-boas-práticas)
12. [Exemplo prático](#12-exemplo-prático)
13. [Exercícios](#13-exercícios)
14. [Referências](#14-referências)

---

## 1. Introdução à programação concorrente

A programação concorrente permite que diferentes tarefas avancem durante períodos de tempo sobrepostos, em vez de executar todo o processamento de forma estritamente sequencial.

No Java, uma das principais ferramentas para isso é a **Thread**.

Imagine uma aplicação que precisa realizar três tarefas:

- Baixar um arquivo.
- Processar informações.
- Atualizar uma interface gráfica.

Em uma execução estritamente sequencial, uma tarefa precisa terminar antes que a próxima comece.

Com programação concorrente, essas atividades podem avançar de maneira independente.

### 1.1. Concorrência vs Paralelismo

Embora sejam conceitos relacionados, existe uma diferença:

| Conceito | Descrição |
|---|---|
| Concorrência | Diferentes tarefas avançam em períodos de tempo sobrepostos |
| Paralelismo | Diferentes tarefas são executadas simultaneamente, geralmente em núcleos distintos |

Uma aplicação pode ser concorrente sem necessariamente executar todas as tarefas ao mesmo tempo.

Por exemplo, um processador com apenas um núcleo pode alternar entre diferentes Threads, permitindo que várias tarefas avancem.

Já em um processador com múltiplos núcleos, diferentes Threads podem executar simultaneamente.

## 2. O que é uma Thread?

Uma Thread é uma unidade de execução dentro de um processo.

Um processo pode possuir várias Threads, que compartilham recursos como memória e objetos da aplicação, mas possuem suas próprias pilhas de execução.

Por padrão, toda aplicação Java inicia com pelo menos uma Thread: a `main`.

```java
public class Main {

    public static void main(String[] args) {

        System.out.println("Executando a Thread principal");

        System.out.println(
                Thread.currentThread().getName()
        );
    }
}
```

Saída:

```text
Executando a Thread principal
main
```

O método `Thread.currentThread()` retorna a Thread que está executando o código naquele momento.

### 2.1. Por que utilizar Threads?

Threads são úteis quando precisamos executar tarefas sem bloquear completamente o fluxo principal da aplicação.

Exemplos:

- Processamento de arquivos.
- Comunicação com serviços externos.
- Download de informações.
- Processamento de dados.
- Execução de tarefas em segundo plano.
- Aplicações com múltiplas atividades simultâneas.

## 3. Classe Thread

A classe `Thread`, presente no pacote `java.lang`, representa uma Thread de execução.

Uma maneira de criar uma Thread é estender a própria classe `Thread` e sobrescrever o método `run()`.

### 3.1. Criando uma Thread

```java
public class MinhaThread extends Thread {

    @Override
    public void run() {

        System.out.println("Executando uma nova Thread!");

    }
}
```

Para executar:

```java
public class Main {

    public static void main(String[] args) {

        MinhaThread thread = new MinhaThread();

        thread.start();

    }
}
```

Saída:

```text
Executando uma nova Thread!
```

O método `start()` inicia uma nova Thread, que executará o método `run()`.

### 3.2. Diferença entre start() e run()

Essa é uma das diferenças mais importantes no estudo de Threads.

**Utilizando start():**

```java
MinhaThread thread = new MinhaThread();

thread.start();
```

O método `start()` solicita a inicialização de uma nova Thread. A JVM executará o método `run()` nessa nova Thread.

**Utilizando run():**

```java
MinhaThread thread = new MinhaThread();

thread.run();
```

Nesse caso, o método `run()` é chamado como um método comum. Nenhuma nova Thread é criada.

Portanto:

| Método | Comportamento |
|---|---|
| `start()` | Inicia uma nova Thread e executa `run()` nela |
| `run()` | Executa o método diretamente na Thread atual |

**Importante:** uma mesma instância de `Thread` não pode ser iniciada mais de uma vez. Uma segunda chamada a `start()` gera `IllegalThreadStateException`.

### 3.3. Executando múltiplas Threads

Podemos criar várias Threads para executar tarefas independentes.

```java
public class MinhaThread extends Thread {

    private final String nome;

    public MinhaThread(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(nome + " - " + i);

        }
    }
}
```

Classe principal:

```java
public class Main {

    public static void main(String[] args) {

        MinhaThread thread1 = new MinhaThread("Thread 1");
        MinhaThread thread2 = new MinhaThread("Thread 2");

        thread1.start();
        thread2.start();

    }
}
```

Uma possível saída:

```text
Thread 1 - 1
Thread 2 - 1
Thread 1 - 2
Thread 1 - 3
Thread 2 - 2
Thread 2 - 3
Thread 1 - 4
Thread 2 - 4
Thread 2 - 5
Thread 1 - 5
```

A ordem pode variar em cada execução, pois o escalonamento das Threads é controlado pela JVM e pelo sistema operacional.

## 4. Interface Runnable

Outra maneira de trabalhar com Threads é implementar a interface `Runnable`.

Essa interface pertence ao pacote `java.lang` e define um contrato para representar uma tarefa que pode ser executada por uma Thread.

Ela possui o método:

```java
public interface Runnable {

    void run();

}
```

Diferentemente de estender `Thread`, implementar `Runnable` permite separar a tarefa da infraestrutura responsável por executá-la.

### 4.1. Implementando Runnable

```java
public class MinhaTarefa implements Runnable {

    @Override
    public void run() {

        System.out.println("Executando uma tarefa!");

    }
}
```

Para executar:

```java
public class Main {

    public static void main(String[] args) {

        MinhaTarefa tarefa = new MinhaTarefa();

        Thread thread = new Thread(tarefa);

        thread.start();

    }
}
```

Observe que criamos dois objetos com responsabilidades diferentes:

- `MinhaTarefa`: define o trabalho que será realizado.
- `Thread`: executa essa tarefa em uma nova Thread.

### 4.2. Utilizando expressão lambda

Como `Runnable` é uma interface funcional, podemos utilizar expressões lambda.

```java
public class Main {

    public static void main(String[] args) {

        Runnable tarefa = () -> {

            System.out.println("Executando com Lambda!");

        };

        Thread thread = new Thread(tarefa);

        thread.start();

    }
}
```

Também podemos passar a expressão diretamente ao construtor:

```java
Thread thread = new Thread(() -> {

    System.out.println("Executando uma tarefa!");

});

thread.start();
```

### 4.3. Passando parâmetros para Runnable

Podemos utilizar atributos e construtores para fornecer informações à tarefa.

```java
public class MinhaTarefa implements Runnable {

    private final String nome;

    public MinhaTarefa(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {

        System.out.println("Executando: " + nome);

    }
}
```

Utilização:

```java
Runnable tarefa = new MinhaTarefa("Processamento de dados");

Thread thread = new Thread(tarefa);

thread.start();
```

### 4.4. Reutilizando a mesma tarefa

Uma vantagem de separar a tarefa da Thread é poder utilizar a mesma implementação de `Runnable` para diferentes Threads.

```java
Runnable tarefa = () -> {

    System.out.println(
            "Executando na: " +
            Thread.currentThread().getName()
    );

};

Thread thread1 = new Thread(tarefa);
Thread thread2 = new Thread(tarefa);

thread1.start();
thread2.start();
```

As duas Threads executam a mesma lógica.

**Atenção:** compartilhar a mesma tarefa não significa que os dados acessados por ela sejam automaticamente seguros. Se houver compartilhamento de estado mutável, será necessário tratar a concorrência.

## 5. Thread vs Runnable

As duas abordagens permitem trabalhar com execução concorrente, mas possuem diferenças importantes.

| Característica | Estender Thread | Implementar Runnable |
|---|---|---|
| Tipo | Classe | Interface |
| Herança | Ocupa a herança da classe | Permite estender outra classe |
| Responsabilidade | Mistura tarefa e execução | Separa tarefa e execução |
| Reutilização | Menos flexível | Mais flexível |
| Uso com Thread | Herda diretamente | Passa a tarefa ao construtor |

### 5.1. Qual abordagem utilizar?

Na maioria dos casos, é recomendado implementar `Runnable`.

Isso acontece porque:

1. Java permite herança de apenas uma classe.
2. Implementar `Runnable` mantém a classe livre para estender outra classe.
3. A tarefa fica independente da Thread que irá executá-la.
4. A mesma tarefa pode ser executada por diferentes Threads.
5. Facilita a integração com executores e pools de Threads.

Exemplo recomendado:

```java
public class Processamento implements Runnable {

    @Override
    public void run() {

        System.out.println("Processando informações");

    }
}
```

## 6. Ciclo de vida de uma Thread

Uma Thread passa por diferentes estados durante sua execução.

O Java disponibiliza esses estados por meio do enum `Thread.State`.

Os estados são:

| Estado | Descrição |
|---|---|
| `NEW` | Thread criada, mas ainda não iniciada |
| `RUNNABLE` | Thread pronta para executar ou em execução |
| `BLOCKED` | Aguardando adquirir um monitor para entrar em uma região sincronizada |
| `WAITING` | Aguardando indefinidamente outra Thread realizar determinada ação |
| `TIMED_WAITING` | Aguardando por um período limitado |
| `TERMINATED` | Execução finalizada |

### 6.1. Representação do ciclo de vida

```text
        NEW
         |
       start()
         |
      RUNNABLE
         |
   +-----+------+
   |            |
 BLOCKED      WAITING
   |            |
   +-----+------+
         |
      RUNNABLE
         |
   Execução finalizada
         |
     TERMINATED
```

O estado `RUNNABLE` engloba tanto a Thread pronta para execução quanto a Thread efetivamente executando.

### 6.2. Verificando o estado

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Thread thread = new Thread(() -> {

            System.out.println("Executando tarefa");

        });

        System.out.println(thread.getState());

        thread.start();

        thread.join();

        System.out.println(thread.getState());

    }
}
```

Saída:

```text
NEW
Executando tarefa
TERMINATED
```

O método `join()` faz com que a Thread atual aguarde a finalização da Thread indicada.

## 7. Principais métodos da classe Thread

A classe `Thread` disponibiliza métodos para controlar e consultar a execução.

### 7.1. start()

Inicia a execução de uma nova Thread.

```java
Thread thread = new Thread(() -> {
    System.out.println("Executando");
});

thread.start();
```

### 7.2. run()

Contém a lógica executada pela Thread.

Normalmente, não devemos chamá-lo diretamente quando queremos iniciar uma nova Thread. Para isso, utilizamos `start()`.

### 7.3. sleep()

Faz a Thread atual suspender temporariamente sua execução.

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        for (int i = 1; i <= 5; i++) {

            System.out.println(i);

            Thread.sleep(1000);

        }
    }
}
```

O argumento representa milissegundos.

Nesse exemplo, a Thread principal aguarda aproximadamente um segundo entre cada impressão.

O método `sleep()` lança `InterruptedException`, por isso precisamos tratar ou declarar essa exceção.

**Importante:** `sleep()` não libera monitores que a Thread já possui por meio de blocos `synchronized`.

### 7.4. join()

Faz uma Thread aguardar a finalização de outra.

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Thread thread = new Thread(() -> {

            System.out.println("Executando tarefa...");

        });

        thread.start();

        thread.join();

        System.out.println("Tarefa finalizada!");

    }
}
```

A mensagem final será exibida somente depois que a Thread terminar.

Também existe a possibilidade de utilizar `join(long millis)` para aguardar por um tempo limitado.

### 7.5. currentThread()

Retorna a Thread que está executando o código atualmente.

```java
System.out.println(
        Thread.currentThread().getName()
);
```

### 7.6. getName() e setName()

Permitem consultar e alterar o nome de uma Thread.

```java
Thread thread = new Thread(() -> {
    System.out.println("Executando tarefa");
});

thread.setName("MinhaThread");

thread.start();
```

### 7.7. getPriority() e setPriority()

Permitem consultar e definir a prioridade de uma Thread.

```java
Thread thread = new Thread(() -> {
    System.out.println("Executando");
});

thread.setPriority(Thread.MAX_PRIORITY);

thread.start();
```

As prioridades normalmente variam de 1 a 10:

| Constante | Valor |
|---|---:|
| `Thread.MIN_PRIORITY` | 1 |
| `Thread.NORM_PRIORITY` | 5 |
| `Thread.MAX_PRIORITY` | 10 |

**Atenção:** prioridade não garante que uma Thread será executada primeiro. O escalonamento depende da JVM e do sistema operacional.

### 7.8. interrupt()

Solicita a interrupção de uma Thread.

O método não força a finalização imediata da execução. Ele sinaliza que a Thread deve interromper seu trabalho.

Exemplo:

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Thread thread = new Thread(() -> {

            while (!Thread.currentThread().isInterrupted()) {

                System.out.println("Executando...");

            }

            System.out.println("Interrupção identificada!");

        });

        thread.start();

        Thread.sleep(100);

        thread.interrupt();

    }
}
```

A Thread verifica periodicamente se recebeu uma solicitação de interrupção e encerra sua execução de maneira cooperativa.

Quando uma Thread está bloqueada em métodos interruptíveis, como `sleep()` ou `join()`, uma interrupção normalmente faz com que seja lançada `InterruptedException`.

### 7.9. isAlive()

Verifica se uma Thread já foi iniciada e ainda não terminou.

```java
Thread thread = new Thread(() -> {

    System.out.println("Executando");

});

thread.start();

System.out.println(thread.isAlive());
```

O resultado depende do momento em que a verificação acontece. Se a tarefa terminar rapidamente, o resultado poderá ser `false`.

### 7.10. Métodos que devem ser evitados

Alguns métodos antigos de controle de Threads não devem ser utilizados:

| Método | Motivo |
|---|---|
| `stop()` | Pode encerrar uma Thread abruptamente e deixar recursos em estado inconsistente |
| `suspend()` | Pode causar bloqueios e deadlocks |
| `resume()` | Associado ao mecanismo inseguro de suspensão |

Esses métodos estão obsoletos (*deprecated*). Prefira interrupção cooperativa com `interrupt()`.

## 8. Concorrência e compartilhamento de recursos

Quando várias Threads acessam os mesmos dados, podem ocorrer problemas de concorrência.

Imagine duas Threads incrementando a mesma variável.

```java
public class Contador {

    private int valor = 0;

    public void incrementar() {
        valor++;
    }

    public int getValor() {
        return valor;
    }
}
```

Utilização:

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Contador contador = new Contador();

        Runnable tarefa = () -> {

            for (int i = 0; i < 1000; i++) {
                contador.incrementar();
            }

        };

        Thread thread1 = new Thread(tarefa);
        Thread thread2 = new Thread(tarefa);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(contador.getValor());

    }
}
```

O resultado esperado seria:

```text
2000
```

Entretanto, o resultado pode ser menor.

Isso acontece porque `valor++` não é uma operação atômica. Ela envolve leitura, incremento e escrita.

Uma Thread pode interferir na operação da outra.

Esse problema é conhecido como **Race Condition** (condição de corrida).

## 9. Sincronização com synchronized

Para evitar condições de corrida em determinadas situações, podemos utilizar a palavra-chave `synchronized`.

Ela permite controlar o acesso simultâneo a regiões protegidas por um monitor.

### 9.1. Sincronizando um método

```java
public class Contador {

    private int valor = 0;

    public synchronized void incrementar() {
        valor++;
    }

    public int getValor() {
        return valor;
    }
}
```

Agora, apenas uma Thread por vez pode executar o método sincronizado sobre a mesma instância do objeto.

### 9.2. Sincronizando um bloco

Também podemos sincronizar somente uma parte do código.

```java
public class Contador {

    private int valor = 0;

    public void incrementar() {

        synchronized (this) {

            valor++;

        }

    }

    public int getValor() {
        return valor;
    }
}
```

O bloco sincronizado utiliza o monitor do objeto indicado.

### 9.3. Exemplo completo

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Contador contador = new Contador();

        Runnable tarefa = () -> {

            for (int i = 0; i < 1000; i++) {
                contador.incrementar();
            }

        };

        Thread thread1 = new Thread(tarefa);
        Thread thread2 = new Thread(tarefa);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println(contador.getValor());

    }
}
```

Resultado esperado:

```text
2000
```

A sincronização garante que as operações protegidas pelo mesmo monitor não sejam executadas simultaneamente por Threads diferentes.

**Importante:** `synchronized` também estabelece garantias de visibilidade de memória entre Threads que utilizam o mesmo monitor.

## 10. Problemas comuns em programação concorrente

### 10.1. Race Condition

Ocorre quando o resultado depende da ordem imprevisível de execução de Threads que acessam dados compartilhados.

**Solução:** utilizar sincronização, estruturas thread-safe ou operações atômicas, conforme a necessidade.

### 10.2. Deadlock

Ocorre quando duas ou mais Threads ficam esperando indefinidamente por recursos bloqueados umas pelas outras.

Exemplo conceitual:

- Thread A possui o recurso 1 e aguarda o recurso 2.
- Thread B possui o recurso 2 e aguarda o recurso 1.
- Nenhuma consegue continuar.

**Solução:** definir uma ordem consistente para aquisição de recursos, evitar bloqueios desnecessários e reduzir a dependência entre monitores.

### 10.3. Starvation

Ocorre quando uma Thread fica sem acesso aos recursos necessários por muito tempo porque outras Threads recebem preferência continuamente.

**Solução:** evitar dependência excessiva de prioridades e utilizar mecanismos de sincronização adequados.

### 10.4. Problemas de visibilidade

Uma Thread pode não observar imediatamente alterações realizadas por outra Thread quando não existem garantias adequadas de visibilidade de memória.

**Solução:** utilizar mecanismos como `synchronized`, `volatile` ou classes de sincronização apropriadas.

## 11. Boas práticas

1. **Prefira Runnable:** separe a tarefa da Thread responsável pela execução.
2. **Utilize start():** não chame `run()` diretamente quando quiser iniciar uma nova Thread.
3. **Evite compartilhar estado mutável:** quanto menos dados compartilhados, menor a possibilidade de problemas concorrentes.
4. **Utilize sincronização quando necessário:** proteja operações que precisam ser executadas de maneira coordenada.
5. **Trate InterruptedException corretamente:** respeite solicitações de interrupção.
6. **Evite métodos obsoletos:** não utilize `stop()`, `suspend()` ou `resume()`.
7. **Não dependa da ordem de execução:** Threads concorrentes podem executar em ordens diferentes.
8. **Evite criar Threads indiscriminadamente:** muitas Threads podem consumir recursos e prejudicar o desempenho.
9. **Considere ExecutorService:** para aplicações maiores, pools de Threads geralmente são mais adequados do que criar Threads manualmente.
10. **Prefira estruturas thread-safe quando apropriado:** exemplos incluem `AtomicInteger`, `ConcurrentHashMap` e `BlockingQueue`.

## 12. Exemplo prático

O exemplo abaixo demonstra duas tarefas independentes executadas por Threads diferentes.

### Classe MinhaTarefa

```java
public class MinhaTarefa implements Runnable {

    private final String nome;

    public MinhaTarefa(String nome) {
        this.nome = nome;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println(
                    nome + " - Execução " + i +
                    " - Thread: " +
                    Thread.currentThread().getName()
            );

            try {

                Thread.sleep(1000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println(nome + " foi interrompida.");

                return;
            }
        }
    }
}
```

### Classe Main

```java
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Runnable tarefa1 = new MinhaTarefa("Tarefa A");
        Runnable tarefa2 = new MinhaTarefa("Tarefa B");

        Thread thread1 = new Thread(tarefa1, "Thread-A");
        Thread thread2 = new Thread(tarefa2, "Thread-B");

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Todas as tarefas foram finalizadas!");

    }
}
```

### Entendendo o exemplo

1. Criamos duas tarefas que implementam `Runnable`.
2. Criamos duas Threads, cada uma responsável por executar uma tarefa.
3. Chamamos `start()` para iniciar as execuções.
4. Cada tarefa realiza cinco iterações.
5. `Thread.sleep(1000)` faz cada Thread aguardar aproximadamente um segundo entre as iterações.
6. `join()` faz a Thread principal aguardar as duas tarefas.
7. Ao final, a mensagem de conclusão é exibida.

## 13. Exercícios

1. Crie uma classe que estenda `Thread` e imprima os números de 1 a 10.
2. Crie uma classe que implemente `Runnable` e imprima os números de 10 a 1.
3. Execute duas Threads simultaneamente e observe a ordem das mensagens.
4. Crie uma tarefa que receba um nome pelo construtor e exiba o nome da Thread responsável pela execução.
5. Utilize `Thread.sleep()` para adicionar um intervalo de um segundo entre as execuções.
6. Utilize `join()` para garantir que a Thread principal aguarde a finalização de duas Threads.
7. Crie duas Threads que incrementem uma variável compartilhada e observe o problema de Race Condition.
8. Corrija o exercício anterior utilizando `synchronized`.
9. Utilize `interrupt()` para solicitar a interrupção de uma Thread.
10. Explique a diferença entre concorrência e paralelismo.
11. Explique a diferença entre estender `Thread` e implementar `Runnable`.
12. Explique por que chamar `run()` diretamente não cria uma nova Thread.

## 14. Referências

- [Documentação oficial - Thread](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Thread.html)
- [Documentação oficial - Runnable](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Runnable.html)
- [Documentação oficial - ExecutorService](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ExecutorService.html)
- [Documentação oficial - Java Concurrency](https://docs.oracle.com/javase/tutorial/essential/concurrency/)

---

## Resumo

- **Thread:** representa uma unidade de execução dentro de um processo.
- **Runnable:** interface que define uma tarefa executável por uma Thread.
- **start():** inicia uma nova Thread.
- **run():** contém a lógica da tarefa; chamado diretamente, não cria uma nova Thread.
- **sleep():** suspende temporariamente a Thread atual.
- **join():** faz uma Thread aguardar a finalização de outra.
- **interrupt():** solicita a interrupção de uma Thread.
- **synchronized:** controla o acesso concorrente a regiões protegidas por um monitor.
- **Race Condition:** ocorre quando o resultado depende da ordem de acesso concorrente a dados compartilhados.

**Recomendação:** prefira implementar `Runnable` para representar tarefas e utilizar `Thread` ou, em aplicações maiores, `ExecutorService` para gerenciar sua execução.
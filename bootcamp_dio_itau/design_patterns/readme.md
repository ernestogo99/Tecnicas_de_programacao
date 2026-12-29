# Padrões de Projeto (Design Patterns)

## 📑 Sumário

1. [Introdução](#-introdução)
2. [O que são Design Patterns?](#-o-que-são-design-patterns)
3. [Classificação dos padrões de projeto](#-classificação-dos-padrões-de-projeto)
4. [Padrões Criacionais](#-padrões-criacionais)
    - [Singleton](#1-singleton)
    - [Factory Method](#2-factory-method)
    - [Abstract Factory](#3-abstract-factory)
    - [Builder](#4-builder)
    - [Prototype](#5-prototype)
5. [Padrões Estruturais](#-padrões-estruturais)
    - [Adapter](#6-adapter)
    - [Decorator](#7-decorator)
    - [Facade](#8-facade)
    - [Proxy](#9-proxy)
    - [Composite](#10-composite)
6. [Padrões Comportamentais](#-padrões-comportamentais)
    - [Strategy](#11-strategy)
    - [Observer](#12-observer)
    - [Command](#13-command)
    - [Template Method](#14-template-method)
    - [State](#15-state)
    - [Chain of Responsibility](#16-chain-of-responsibility)
7. [Padrões de Projeto no Spring Boot](#-padrões-de-projeto-no-spring-boot)
8. [Diferença entre SOLID e Design Patterns](#-diferença-entre-solid-e-design-patterns)
9. [Quando utilizar padrões de projeto?](#-quando-utilizar-padrões-de-projeto)
10. [Resumo](#-resumo)
11. [Exercícios](#-exercícios)
12. [Referências](#-referências)

---

## 📌 Introdução

Durante o desenvolvimento de software, encontramos problemas que aparecem repetidamente em diferentes projetos.

Por exemplo:

- Como criar objetos sem deixar o código dependente de implementações específicas?
- Como permitir que diferentes comportamentos sejam utilizados de maneira intercambiável?
- Como simplificar a comunicação entre várias classes?
- Como adicionar funcionalidades a um objeto sem modificar sua implementação original?
- Como notificar automaticamente diferentes componentes quando determinado evento acontece?

Para solucionar problemas recorrentes como esses, existem os **Design Patterns**, ou padrões de projeto.

Eles representam soluções reutilizáveis para problemas comuns de desenvolvimento de software, ajudando a organizar o código e facilitar sua manutenção e evolução.

---

## 🧩 O que são Design Patterns?

Design Patterns são soluções gerais e reutilizáveis para problemas recorrentes no projeto de software.

Eles não representam códigos prontos que devem ser copiados para qualquer aplicação. São modelos de organização e interação entre classes e objetos que podem ser adaptados conforme a necessidade do sistema.

Por exemplo, imagine um sistema que possui diferentes formas de pagamento:

- PIX;
- Cartão de crédito;
- Boleto.

Uma implementação simples poderia utilizar vários `if/else` para identificar o tipo de pagamento.

Entretanto, conforme novas formas de pagamento forem adicionadas, esse código pode ficar cada vez mais complexo.

Um padrão como **Strategy** permite encapsular cada forma de pagamento em uma implementação independente, facilitando a inclusão de novos comportamentos.

### Origem dos padrões de projeto

O conceito ficou especialmente conhecido com o livro:

**Design Patterns: Elements of Reusable Object-Oriented Software**, publicado em 1994 por Erich Gamma, Richard Helm, Ralph Johnson e John Vlissides.

Os autores ficaram conhecidos como **Gang of Four (GoF)**.

O livro apresenta 23 padrões de projeto organizados em três categorias:

1. Criacionais;
2. Estruturais;
3. Comportamentais.

---

## 📚 Classificação dos padrões de projeto

Os padrões GoF são divididos de acordo com o tipo de problema que procuram resolver.

| Categoria | Objetivo |
|---|---|
| Criacionais | Controlar e simplificar a criação de objetos. |
| Estruturais | Organizar a composição e o relacionamento entre classes e objetos. |
| Comportamentais | Organizar a comunicação e a distribuição de responsabilidades entre objetos. |

### 1. Padrões Criacionais

Tratam de mecanismos de criação de objetos.

O objetivo é reduzir o acoplamento entre o código que solicita um objeto e a implementação concreta responsável por criá-lo.

Exemplos: Singleton, Factory Method, Abstract Factory, Builder e Prototype.

### 2. Padrões Estruturais

Tratam da organização e composição de classes e objetos.

O objetivo é facilitar a construção de estruturas maiores a partir de componentes menores.

Exemplos: Adapter, Decorator, Facade, Proxy e Composite.

### 3. Padrões Comportamentais

Tratam da comunicação e da distribuição de responsabilidades entre objetos.

O objetivo é organizar como os objetos colaboram e como determinados comportamentos são executados.

Exemplos: Strategy, Observer, Command, Template Method, State e Chain of Responsibility.

---

# 🏗️ Padrões Criacionais

## 1. Singleton

O padrão Singleton garante que uma classe tenha apenas uma instância e fornece um ponto de acesso global a essa instância.

É utilizado quando precisamos compartilhar um único objeto em determinado contexto da aplicação.

### Exemplo em Java

```java
public class Configuracao {

    private static Configuracao instancia;

    private Configuracao() {
    }

    public static Configuracao getInstancia() {

        if (instancia == null) {
            instancia = new Configuracao();
        }

        return instancia;
    }
}
```

Utilização:

```java
public class Main {

    public static void main(String[] args) {

        Configuracao config1 = Configuracao.getInstancia();
        Configuracao config2 = Configuracao.getInstancia();

        System.out.println(config1 == config2);
    }
}
```

Saída:

```text
true
```

As duas variáveis apontam para a mesma instância.

### Características

- Construtor privado para impedir instanciações externas.
- Atributo estático para armazenar a instância.
- Método estático para fornecer acesso à instância.
- Pode exigir cuidados adicionais em ambientes concorrentes.

### Quando utilizar?

Quando existe uma necessidade real de compartilhar uma única instância, como determinadas configurações ou recursos controlados da aplicação.

### Atenção

Singleton pode introduzir estado global, dificultar testes e criar problemas de concorrência.

A implementação apresentada é didática e não é thread-safe. Uma alternativa simples e segura para inicialização é utilizar um `enum`:

```java
public enum Configuracao {

    INSTANCE;

    public void exibir() {
        System.out.println("Configuração compartilhada");
    }
}
```

---

## 2. Factory Method

O padrão Factory Method define um método responsável por criar objetos, permitindo que subclasses ou implementações específicas determinem qual objeto concreto será instanciado.

Seu objetivo é desacoplar o código cliente da criação direta de implementações específicas.

### Exemplo em Java

Imagine um sistema que envia notificações por diferentes canais.

Primeiro, definimos uma interface:

```java
public interface Notificacao {

    void enviar(String mensagem);
}
```

Implementações:

```java
public class EmailNotificacao implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("E-mail: " + mensagem);
    }
}
```

```java
public class SmsNotificacao implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}
```

Agora criamos uma classe abstrata responsável por definir o método de criação:

```java
public abstract class NotificacaoFactory {

    public abstract Notificacao criarNotificacao();

    public void enviarNotificacao(String mensagem) {

        Notificacao notificacao = criarNotificacao();

        notificacao.enviar(mensagem);
    }
}
```

Implementações concretas da fábrica:

```java
public class EmailNotificacaoFactory
    extends NotificacaoFactory {

    @Override
    public Notificacao criarNotificacao() {
        return new EmailNotificacao();
    }
}
```

```java
public class SmsNotificacaoFactory
    extends NotificacaoFactory {

    @Override
    public Notificacao criarNotificacao() {
        return new SmsNotificacao();
    }
}
```

Utilização:

```java
public class Main {

    public static void main(String[] args) {

        NotificacaoFactory factory =
            new EmailNotificacaoFactory();

        factory.enviarNotificacao("Olá!");
    }
}
```

### Características

- Encapsula a criação dos objetos.
- Permite que diferentes implementações sejam utilizadas.
- Reduz a dependência do código cliente em classes concretas.

### Quando utilizar?

Quando a criação de objetos depende de diferentes implementações ou quando queremos permitir que subclasses determinem qual objeto será criado.

---

## 3. Abstract Factory

O padrão Abstract Factory fornece uma interface para criar famílias de objetos relacionados sem precisar especificar suas classes concretas.

Enquanto o Factory Method geralmente trata da criação de um produto, o Abstract Factory trabalha com famílias de produtos relacionados.

### Exemplo em Java

Imagine um sistema que possui componentes de interface para diferentes sistemas operacionais.

Primeiro, definimos os produtos:

```java
public interface Botao {
    void renderizar();
}
```

```java
public interface CaixaTexto {
    void renderizar();
}
```

Implementações para Windows:

```java
public class BotaoWindows implements Botao {

    @Override
    public void renderizar() {
        System.out.println("Botão Windows");
    }
}
```

```java
public class CaixaTextoWindows implements CaixaTexto {

    @Override
    public void renderizar() {
        System.out.println("Caixa de texto Windows");
    }
}
```

Implementações para Linux:

```java
public class BotaoLinux implements Botao {

    @Override
    public void renderizar() {
        System.out.println("Botão Linux");
    }
}
```

```java
public class CaixaTextoLinux implements CaixaTexto {

    @Override
    public void renderizar() {
        System.out.println("Caixa de texto Linux");
    }
}
```

Criamos a fábrica abstrata:

```java
public interface InterfaceFactory {

    Botao criarBotao();

    CaixaTexto criarCaixaTexto();
}
```

Fábricas concretas:

```java
public class WindowsFactory implements InterfaceFactory {

    @Override
    public Botao criarBotao() {
        return new BotaoWindows();
    }

    @Override
    public CaixaTexto criarCaixaTexto() {
        return new CaixaTextoWindows();
    }
}
```

```java
public class LinuxFactory implements InterfaceFactory {

    @Override
    public Botao criarBotao() {
        return new BotaoLinux();
    }

    @Override
    public CaixaTexto criarCaixaTexto() {
        return new CaixaTextoLinux();
    }
}
```

Utilização:

```java
InterfaceFactory factory = new WindowsFactory();

Botao botao = factory.criarBotao();
CaixaTexto caixa = factory.criarCaixaTexto();

botao.renderizar();
caixa.renderizar();
```

### Quando utilizar?

Quando precisamos criar conjuntos de objetos relacionados que devem ser compatíveis entre si.

---

## 4. Builder

O padrão Builder permite construir objetos complexos passo a passo, separando o processo de construção da representação final do objeto.

É especialmente útil quando uma classe possui muitos atributos ou parâmetros opcionais.

### Problema sem Builder

Imagine uma classe com muitos parâmetros:

```java
public class Usuario {

    private String nome;
    private String email;
    private int idade;
    private String telefone;
    private String endereco;

    public Usuario(
        String nome,
        String email,
        int idade,
        String telefone,
        String endereco
    ) {
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.telefone = telefone;
        this.endereco = endereco;
    }
}
```

Sua instanciação exige conhecer a ordem de todos os parâmetros:

```java
Usuario usuario = new Usuario(
    "João",
    "joao@email.com",
    25,
    "85999999999",
    "Fortaleza"
);
```

Conforme a quantidade de atributos cresce, a construção pode ficar menos legível.

### Aplicando Builder

```java
public class Usuario {

    private String nome;
    private String email;
    private int idade;

    private Usuario(Builder builder) {
        this.nome = builder.nome;
        this.email = builder.email;
        this.idade = builder.idade;
    }

    public static class Builder {

        private String nome;
        private String email;
        private int idade;

        public Builder nome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder idade(int idade) {
            this.idade = idade;
            return this;
        }

        public Usuario build() {
            return new Usuario(this);
        }
    }
}
```

Utilização:

```java
Usuario usuario = new Usuario.Builder()
    .nome("João")
    .email("joao@email.com")
    .idade(25)
    .build();
```

### Características

- Permite construir objetos gradualmente.
- Melhora a legibilidade da instanciação.
- Facilita o tratamento de parâmetros opcionais.
- Pode centralizar validações durante a construção.

### Quando utilizar?

Quando a construção de um objeto possui muitos parâmetros, opções ou etapas.

### Builder e Lombok

No Java, bibliotecas como Lombok oferecem a annotation `@Builder`, que gera automaticamente métodos para construção de objetos.

```java
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class Usuario {

    private String nome;
    private String email;
    private int idade;
}
```

Utilização:

```java
Usuario usuario = Usuario.builder()
    .nome("João")
    .email("joao@email.com")
    .idade(25)
    .build();
```

---

## 5. Prototype

O padrão Prototype permite criar novos objetos a partir da cópia de objetos existentes, evitando a necessidade de construir tudo novamente.

É útil quando a criação de um objeto é custosa ou quando precisamos gerar objetos semelhantes a um modelo existente.

### Exemplo em Java

```java
public class Documento implements Cloneable {

    private String titulo;

    public Documento(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public Documento clone() {

        try {
            return (Documento) super.clone();

        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public String getTitulo() {
        return titulo;
    }
}
```

Utilização:

```java
Documento original = new Documento("Relatório");

Documento copia = original.clone();

System.out.println(original.getTitulo());
System.out.println(copia.getTitulo());
```

### Cópia rasa e cópia profunda

É importante compreender a diferença:

- **Shallow Copy (cópia rasa):** copia os valores dos atributos, mas referências a objetos internos continuam compartilhadas.
- **Deep Copy (cópia profunda):** também copia os objetos internos, evitando compartilhar suas referências.

O método `clone()` de `Object` normalmente realiza uma cópia rasa. Portanto, objetos com atributos mutáveis exigem cuidados adicionais.

### Quando utilizar?

Quando precisamos criar objetos semelhantes a outros existentes ou quando a inicialização de um objeto é custosa.

---

# 🏛️ Padrões Estruturais

## 6. Adapter

O padrão Adapter permite que classes com interfaces incompatíveis trabalhem juntas.

Ele funciona como um adaptador entre duas interfaces diferentes.

### Exemplo em Java

Imagine que nosso sistema espera uma interface de pagamento:

```java
public interface Pagamento {

    void pagar(double valor);
}
```

Entretanto, temos uma biblioteca externa que utiliza outro método:

```java
public class GatewayExterno {

    public void realizarTransacao(double quantia) {
        System.out.println(
            "Transação realizada: " + quantia
        );
    }
}
```

Como as interfaces são diferentes, não podemos utilizar diretamente o gateway onde esperamos um `Pagamento`.

Criamos um Adapter:

```java
public class GatewayAdapter implements Pagamento {

    private final GatewayExterno gateway;

    public GatewayAdapter(GatewayExterno gateway) {
        this.gateway = gateway;
    }

    @Override
    public void pagar(double valor) {
        gateway.realizarTransacao(valor);
    }
}
```

Utilização:

```java
GatewayExterno gateway = new GatewayExterno();

Pagamento pagamento = new GatewayAdapter(gateway);

pagamento.pagar(100);
```

### Quando utilizar?

Quando precisamos integrar bibliotecas, sistemas ou componentes que possuem interfaces incompatíveis.

---

## 7. Decorator

O padrão Decorator permite adicionar funcionalidades a um objeto dinamicamente, sem modificar sua classe original.

Ele utiliza composição e mantém a mesma interface do objeto que está sendo decorado.

### Exemplo em Java

Imagine um sistema de notificações.

Interface:

```java
public interface Notificacao {

    void enviar(String mensagem);
}
```

Implementação básica:

```java
public class EmailNotificacao implements Notificacao {

    @Override
    public void enviar(String mensagem) {
        System.out.println("E-mail: " + mensagem);
    }
}
```

Criamos um Decorator:

```java
public abstract class NotificacaoDecorator
    implements Notificacao {

    protected final Notificacao notificacao;

    public NotificacaoDecorator(Notificacao notificacao) {
        this.notificacao = notificacao;
    }
}
```

Implementação que adiciona log:

```java
public class LogDecorator extends NotificacaoDecorator {

    public LogDecorator(Notificacao notificacao) {
        super(notificacao);
    }

    @Override
    public void enviar(String mensagem) {

        System.out.println("Registrando log...");

        notificacao.enviar(mensagem);
    }
}
```

Utilização:

```java
Notificacao notificacao = new LogDecorator(
    new EmailNotificacao()
);

notificacao.enviar("Olá!");
```

O objeto original continua realizando o envio, mas agora possui uma funcionalidade adicional.

### Quando utilizar?

Quando precisamos adicionar comportamentos a objetos sem alterar suas classes originais ou criar diversas subclasses para combinar funcionalidades.

---

## 8. Facade

O padrão Facade fornece uma interface simplificada para um conjunto de classes ou subsistemas complexos.

Seu objetivo é esconder detalhes de implementação e facilitar a utilização de funcionalidades que exigem várias etapas.

### Exemplo em Java

Imagine que para realizar um pedido seja necessário:

- Validar o estoque.
- Processar o pagamento.
- Enviar uma notificação.

Sem uma Facade, o código cliente precisaria conhecer todas essas classes.

Implementações:

```java
public class EstoqueService {

    public void verificarDisponibilidade() {
        System.out.println("Estoque validado");
    }
}
```

```java
public class PagamentoService {

    public void processarPagamento() {
        System.out.println("Pagamento processado");
    }
}
```

```java
public class NotificacaoService {

    public void notificar() {
        System.out.println("Cliente notificado");
    }
}
```

Criamos a Facade:

```java
public class PedidoFacade {

    private final EstoqueService estoque;
    private final PagamentoService pagamento;
    private final NotificacaoService notificacao;

    public PedidoFacade(
        EstoqueService estoque,
        PagamentoService pagamento,
        NotificacaoService notificacao
    ) {
        this.estoque = estoque;
        this.pagamento = pagamento;
        this.notificacao = notificacao;
    }

    public void finalizarPedido() {

        estoque.verificarDisponibilidade();

        pagamento.processarPagamento();

        notificacao.notificar();
    }
}
```

Utilização:

```java
PedidoFacade facade = new PedidoFacade(
    new EstoqueService(),
    new PagamentoService(),
    new NotificacaoService()
);

facade.finalizarPedido();
```

O cliente precisa conhecer apenas a Facade para executar o fluxo simplificado.

### Quando utilizar?

Quando um subsistema possui muitas classes e operações, e queremos oferecer um ponto de acesso mais simples.

---

## 9. Proxy

O padrão Proxy fornece um objeto intermediário que controla o acesso a outro objeto.

Esse intermediário pode adicionar funcionalidades como:

- Controle de acesso.
- Cache.
- Registro de logs.
- Carregamento sob demanda.
- Controle de comunicação com serviços externos.

### Exemplo em Java

Interface:

```java
public interface Documento {

    void abrir();
}
```

Implementação real:

```java
public class DocumentoReal implements Documento {

    @Override
    public void abrir() {
        System.out.println("Documento aberto");
    }
}
```

Proxy:

```java
public class DocumentoProxy implements Documento {

    private DocumentoReal documento;

    @Override
    public void abrir() {

        System.out.println("Verificando permissões...");

        if (documento == null) {
            documento = new DocumentoReal();
        }

        documento.abrir();
    }
}
```

Utilização:

```java
Documento documento = new DocumentoProxy();

documento.abrir();
```

O Proxy controla o acesso à implementação real e também pode realizar o carregamento sob demanda.

### Quando utilizar?

Quando precisamos controlar ou adicionar funcionalidades ao acesso a um objeto.

---

## 10. Composite

O padrão Composite permite organizar objetos em estruturas hierárquicas, tratando objetos individuais e grupos de objetos de maneira uniforme.

É bastante útil para estruturas em árvore.

### Exemplo em Java

Imagine um sistema de arquivos com arquivos e pastas.

Interface:

```java
public interface SistemaArquivo {

    void exibir();
}
```

Arquivo:

```java
public class Arquivo implements SistemaArquivo {

    private final String nome;

    public Arquivo(String nome) {
        this.nome = nome;
    }

    @Override
    public void exibir() {
        System.out.println("Arquivo: " + nome);
    }
}
```

Pasta:

```java
import java.util.ArrayList;
import java.util.List;

public class Pasta implements SistemaArquivo {

    private final String nome;

    private final List<SistemaArquivo> elementos =
        new ArrayList<>();

    public Pasta(String nome) {
        this.nome = nome;
    }

    public void adicionar(SistemaArquivo elemento) {
        elementos.add(elemento);
    }

    @Override
    public void exibir() {

        System.out.println("Pasta: " + nome);

        for (SistemaArquivo elemento : elementos) {
            elemento.exibir();
        }
    }
}
```

Utilização:

```java
Pasta documentos = new Pasta("Documentos");

documentos.adicionar(new Arquivo("relatorio.pdf"));
documentos.adicionar(new Arquivo("curriculo.pdf"));

documentos.exibir();
```

A pasta pode conter arquivos e outras pastas, formando uma estrutura hierárquica.

### Quando utilizar?

Quando precisamos representar estruturas compostas, como árvores de arquivos, menus, componentes gráficos ou categorias hierárquicas.

---

# 🔄 Padrões Comportamentais

## 11. Strategy

O padrão Strategy permite definir diferentes algoritmos ou comportamentos, encapsulá-los em classes separadas e torná-los intercambiáveis.

Assim, podemos modificar o comportamento utilizado sem precisar alterar a classe principal.

### Exemplo em Java

Imagine um sistema com diferentes formas de pagamento.

Interface:

```java
public interface EstrategiaPagamento {

    void pagar(double valor);
}
```

Implementação PIX:

```java
public class PagamentoPix implements EstrategiaPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento PIX: " + valor);
    }
}
```

Implementação cartão:

```java
public class PagamentoCartao implements EstrategiaPagamento {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento cartão: " + valor);
    }
}
```

Contexto:

```java
public class PagamentoService {

    private EstrategiaPagamento estrategia;

    public PagamentoService(EstrategiaPagamento estrategia) {
        this.estrategia = estrategia;
    }

    public void processar(double valor) {
        estrategia.pagar(valor);
    }

    public void alterarEstrategia(
        EstrategiaPagamento estrategia
    ) {
        this.estrategia = estrategia;
    }
}
```

Utilização:

```java
PagamentoService service =
    new PagamentoService(new PagamentoPix());

service.processar(100);

service.alterarEstrategia(new PagamentoCartao());

service.processar(200);
```

### Características

- Encapsula algoritmos em classes diferentes.
- Permite trocar comportamentos durante a execução.
- Reduz a necessidade de condicionais extensas.
- Favorece o polimorfismo.

### Quando utilizar?

Quando existem diferentes maneiras de executar uma operação e queremos escolher ou trocar o comportamento utilizado.

---

## 12. Observer

O padrão Observer define uma relação de dependência entre objetos, permitindo que vários observadores sejam notificados automaticamente quando determinado objeto sofre uma alteração ou evento.

É utilizado em sistemas orientados a eventos e mecanismos de notificação.

### Exemplo em Java

Primeiro, definimos a interface dos observadores:

```java
public interface Observador {

    void atualizar(String mensagem);
}
```

Implementações:

```java
public class EmailObserver implements Observador {

    @Override
    public void atualizar(String mensagem) {
        System.out.println("E-mail: " + mensagem);
    }
}
```

```java
public class SmsObserver implements Observador {

    @Override
    public void atualizar(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}
```

Agora criamos o objeto observado:

```java
import java.util.ArrayList;
import java.util.List;

public class Publicador {

    private final List<Observador> observadores =
        new ArrayList<>();

    public void adicionar(Observador observador) {
        observadores.add(observador);
    }

    public void remover(Observador observador) {
        observadores.remove(observador);
    }

    public void notificar(String mensagem) {

        for (Observador observador : observadores) {
            observador.atualizar(mensagem);
        }
    }
}
```

Utilização:

```java
Publicador publicador = new Publicador();

publicador.adicionar(new EmailObserver());
publicador.adicionar(new SmsObserver());

publicador.notificar("Novo pedido realizado!");
```

Todos os observadores registrados recebem a notificação.

### Quando utilizar?

Quando vários componentes precisam reagir a eventos ou mudanças em outro componente, sem que o objeto principal precise conhecer os detalhes de cada observador.

---

## 13. Command

O padrão Command encapsula uma solicitação como um objeto, permitindo parametrizar operações, armazená-las, executá-las posteriormente ou implementar mecanismos de desfazer ações.

### Exemplo em Java

Primeiro, definimos a interface:

```java
public interface Comando {

    void executar();
}
```

Implementação:

```java
public class AcenderLuzCommand implements Comando {

    @Override
    public void executar() {
        System.out.println("Luz acesa");
    }
}
```

Classe responsável por executar o comando:

```java
public class Controle {

    public void executarComando(Comando comando) {
        comando.executar();
    }
}
```

Utilização:

```java
Controle controle = new Controle();

Comando comando = new AcenderLuzCommand();

controle.executarComando(comando);
```

### Quando utilizar?

Quando queremos desacoplar quem solicita uma operação de quem realmente a executa.

Também é útil para filas de tarefas, histórico de operações e funcionalidades de desfazer e refazer.

---

## 14. Template Method

O padrão Template Method define a estrutura de um algoritmo em uma classe base, permitindo que subclasses implementem ou sobrescrevam determinadas etapas.

O fluxo principal permanece definido pela classe base.

### Exemplo em Java

Classe abstrata:

```java
public abstract class ProcessadorRelatorio {

    public final void processar() {

        carregarDados();

        gerarRelatorio();

        exportar();
    }

    protected abstract void gerarRelatorio();

    private void carregarDados() {
        System.out.println("Carregando dados");
    }

    private void exportar() {
        System.out.println("Exportando relatório");
    }
}
```

Implementação:

```java
public class RelatorioPDF extends ProcessadorRelatorio {

    @Override
    protected void gerarRelatorio() {
        System.out.println("Gerando relatório PDF");
    }
}
```

Utilização:

```java
ProcessadorRelatorio relatorio = new RelatorioPDF();

relatorio.processar();
```

A classe base define a sequência de execução, enquanto a subclasse fornece uma etapa específica.

### Quando utilizar?

Quando diferentes implementações precisam seguir a mesma estrutura de algoritmo, mas algumas etapas variam.

---

## 15. State

O padrão State permite que um objeto altere seu comportamento de acordo com seu estado interno.

Em vez de concentrar diversas condições em uma única classe, cada estado é representado por uma implementação específica.

### Exemplo em Java

Interface:

```java
public interface EstadoPedido {

    void avancar(Pedido pedido);
}
```

Estado pendente:

```java
public class PedidoPendente implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        System.out.println("Pedido aprovado");

        pedido.setEstado(new PedidoAprovado());
    }
}
```

Estado aprovado:

```java
public class PedidoAprovado implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        System.out.println("Pedido enviado");

        pedido.setEstado(new PedidoEnviado());
    }
}
```

Estado enviado:

```java
public class PedidoEnviado implements EstadoPedido {

    @Override
    public void avancar(Pedido pedido) {
        System.out.println("Pedido já foi enviado");
    }
}
```

Contexto:

```java
public class Pedido {

    private EstadoPedido estado;

    public Pedido() {
        this.estado = new PedidoPendente();
    }

    public void avancar() {
        estado.avancar(this);
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }
}
```

Utilização:

```java
Pedido pedido = new Pedido();

pedido.avancar();
pedido.avancar();
pedido.avancar();
```

O comportamento muda de acordo com o estado atual do pedido.

### Quando utilizar?

Quando um objeto possui diferentes estados e seu comportamento depende do estado em que se encontra.

---

## 16. Chain of Responsibility

O padrão Chain of Responsibility permite passar uma solicitação por uma sequência de objetos responsáveis por processá-la.

Cada objeto decide se processa a solicitação ou a encaminha para o próximo elemento da cadeia.

### Exemplo em Java

Classe base:

```java
public abstract class Validador {

    protected Validador proximo;

    public Validador definirProximo(Validador proximo) {
        this.proximo = proximo;
        return proximo;
    }

    public abstract boolean validar(String valor);
}
```

Validação de campo vazio:

```java
public class ValidadorVazio extends Validador {

    @Override
    public boolean validar(String valor) {

        if (valor == null || valor.isBlank()) {
            return false;
        }

        return proximo == null || proximo.validar(valor);
    }
}
```

Validação de tamanho:

```java
public class ValidadorTamanho extends Validador {

    @Override
    public boolean validar(String valor) {

        if (valor.length() < 5) {
            return false;
        }

        return proximo == null || proximo.validar(valor);
    }
}
```

Utilização:

```java
Validador vazio = new ValidadorVazio();

vazio.definirProximo(new ValidadorTamanho());

boolean valido = vazio.validar("usuario123");

System.out.println(valido);
```

A solicitação passa pelos validadores até que todos tenham sido executados ou algum deles interrompa o processamento.

### Quando utilizar?

Quando existem várias etapas de validação ou processamento que podem ser organizadas em uma cadeia.

---

# 🌱 Padrões de Projeto no Spring Boot

Os padrões de projeto não são utilizados apenas em exemplos acadêmicos. Muitos frameworks e bibliotecas aplicam esses conceitos internamente.

O Spring Framework, por exemplo, utiliza diferentes padrões para organizar a criação de objetos, a comunicação entre componentes e a integração com tecnologias externas.

| Padrão | Aplicação no ecossistema Spring |
|---|---|
| Singleton | Escopo padrão dos beans do Spring: uma instância por bean e por contêiner. |
| Factory | `BeanFactory` e `ApplicationContext` participam da criação e obtenção de beans. |
| Proxy | Spring AOP e mecanismos de `@Transactional` utilizam proxies em diversas configurações. |
| Template Method | `JdbcTemplate` e outras classes template encapsulam fluxos repetitivos. |
| Strategy | Diferentes implementações de uma interface podem ser injetadas conforme a necessidade. |
| Adapter | Adaptadores integram componentes e contratos distintos, como em integrações web. |
| Observer | Eventos da aplicação permitem que listeners reajam a acontecimentos. |

### Exemplos práticos

**1. Singleton no Spring**

Por padrão, os beans gerenciados pelo Spring possuem escopo `singleton`.

```java
@Service
public class UsuarioService {
}
```

Isso significa que o contêiner mantém uma instância compartilhada desse bean dentro do seu contexto.

Importante: o Singleton do Spring não é necessariamente o mesmo que implementar manualmente o padrão GoF com construtor privado e método estático. O ciclo de vida e o compartilhamento são gerenciados pelo contêiner.

**2. Strategy com injeção de dependência**

Podemos ter diferentes implementações de uma interface:

```java
public interface PagamentoStrategy {

    void pagar(double valor);
}
```

```java
@Service
public class PixStrategy implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento PIX");
    }
}
```

```java
@Service
public class CartaoStrategy implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento cartão");
    }
}
```

O Spring pode injetar essas implementações no serviço, permitindo selecionar a estratégia apropriada.

**3. Proxy com @Transactional**

```java
@Service
public class PedidoService {

    @Transactional
    public void finalizarPedido() {
        // Operações realizadas dentro de uma transação
    }
}
```

Em configurações tradicionais baseadas em proxy, o Spring intercepta a chamada ao método para aplicar o comportamento transacional.

Isso permite adicionar funcionalidades sem precisar implementar manualmente toda a lógica de abertura, confirmação e rollback da transação.

---

## 🔍 Diferença entre SOLID e Design Patterns

SOLID e Design Patterns estão relacionados, mas não são a mesma coisa.

| Aspecto | SOLID | Design Patterns |
|---|---|---|
| Natureza | Princípios de projeto. | Soluções reutilizáveis para problemas recorrentes. |
| Objetivo | Melhorar a estrutura e a qualidade do design. | Resolver problemas específicos de organização e interação. |
| Aplicação | Orienta decisões de arquitetura e implementação. | Fornece modelos de solução que podem ser adaptados. |
| Exemplos | SRP, OCP, LSP, ISP e DIP. | Strategy, Factory, Adapter, Observer etc. |

Os princípios SOLID ajudam a orientar a construção de um sistema, enquanto os Design Patterns oferecem soluções conhecidas para problemas específicos.

Por exemplo:

- **Strategy** pode ajudar a aplicar OCP, permitindo adicionar novos comportamentos sem modificar a classe que os utiliza.
- **Factory Method** pode ajudar a reduzir o acoplamento entre a criação de objetos e o código cliente.
- **Decorator** pode adicionar funcionalidades sem modificar a classe original.
- **Adapter** pode permitir a integração entre componentes com interfaces diferentes.

Um padrão de projeto não garante automaticamente que os princípios SOLID estejam sendo respeitados. Sua aplicação também precisa ser bem projetada.

---

## ⚠️ Quando utilizar padrões de projeto?

Padrões de projeto são ferramentas para resolver problemas, não objetivos do desenvolvimento.

Devemos utilizá-los quando existe uma necessidade real de organização, flexibilidade ou reutilização.

### Quando vale a pena utilizar?

- Quando um problema recorrente pode ser resolvido por um padrão conhecido.
- Quando existem diferentes implementações de um mesmo comportamento.
- Quando precisamos reduzir o acoplamento.
- Quando a criação de objetos está ficando complexa.
- Quando queremos facilitar a extensão de funcionalidades.
- Quando diferentes componentes precisam se comunicar de maneira organizada.

### Quando evitar?

- Quando a solução simples já atende ao problema.
- Quando o padrão adiciona mais classes e complexidade sem benefício concreto.
- Quando estamos criando abstrações antes de existir uma necessidade.
- Quando o padrão está sendo utilizado apenas porque é conhecido.

### KISS, YAGNI e DRY

Além de SOLID e Design Patterns, existem princípios complementares que ajudam a evitar complexidade desnecessária.

| Princípio | Significado | Ideia central |
|---|---|---|
| KISS | Keep It Simple, Stupid | Prefira soluções simples. |
| YAGNI | You Aren't Gonna Need It | Não implemente funcionalidades sem necessidade atual. |
| DRY | Don't Repeat Yourself | Evite duplicação de conhecimento e regras. |

Esses princípios ajudam a evitar o chamado **Overengineering**, que acontece quando uma solução é mais complexa do que o problema exige.

---

## 📝 Resumo

### Classificação dos padrões GoF

| Categoria | Padrão | Finalidade |
|---|---|---|
| Criacional | Singleton | Garantir uma única instância. |
| Criacional | Factory Method | Delegar a criação de objetos. |
| Criacional | Abstract Factory | Criar famílias de objetos relacionados. |
| Criacional | Builder | Construir objetos passo a passo. |
| Criacional | Prototype | Criar objetos por meio de cópias. |
| Estrutural | Adapter | Compatibilizar interfaces diferentes. |
| Estrutural | Decorator | Adicionar funcionalidades dinamicamente. |
| Estrutural | Facade | Simplificar o acesso a subsistemas. |
| Estrutural | Proxy | Controlar o acesso a um objeto. |
| Estrutural | Composite | Organizar objetos em estruturas hierárquicas. |
| Comportamental | Strategy | Alternar entre diferentes algoritmos. |
| Comportamental | Observer | Notificar objetos sobre eventos ou mudanças. |
| Comportamental | Command | Encapsular solicitações como objetos. |
| Comportamental | Template Method | Definir o esqueleto de um algoritmo. |
| Comportamental | State | Alterar o comportamento conforme o estado. |
| Comportamental | Chain of Responsibility | Encaminhar solicitações por uma cadeia. |

**Para memorizar:**

- Criacionais → Como criar objetos?
- Estruturais → Como organizar objetos?
- Comportamentais → Como os objetos interagem?

---

## 🧠 Exercícios

### 1. Qual é o principal objetivo dos Design Patterns?

- A) Substituir completamente os princípios SOLID.
- B) Fornecer soluções reutilizáveis para problemas recorrentes no desenvolvimento de software.
- C) Garantir que todas as classes utilizem herança.
- D) Eliminar a necessidade de interfaces.

### 2. Qual é a principal característica do padrão Singleton?

- A) Permitir a criação de várias instâncias de uma classe.
- B) Garantir que uma classe tenha apenas uma instância e fornecer acesso a ela.
- C) Criar famílias de objetos relacionados.
- D) Permitir que objetos sejam copiados automaticamente.

### 3. Qual padrão permite criar objetos sem deixar o código cliente diretamente dependente das classes concretas?

- A) Observer.
- B) Decorator.
- C) Factory Method.
- D) Composite.

### 4. Qual é a diferença entre Factory Method e Abstract Factory?

- A) Factory Method trabalha exclusivamente com interfaces, enquanto Abstract Factory trabalha exclusivamente com classes abstratas.
- B) Factory Method delega a criação de um produto, enquanto Abstract Factory permite criar famílias de produtos relacionados.
- C) Ambos possuem exatamente a mesma finalidade e implementação.
- D) Abstract Factory é utilizado apenas para objetos imutáveis.

### 5. Qual padrão é recomendado para construir objetos com muitos parâmetros opcionais?

- A) Builder.
- B) Proxy.
- C) Observer.
- D) Adapter.

### 6. Qual padrão permite que classes com interfaces incompatíveis trabalhem juntas?

- A) Singleton.
- B) Strategy.
- C) Adapter.
- D) State.

### 7. Qual padrão permite adicionar funcionalidades a um objeto sem modificar sua classe original?

- A) Factory Method.
- B) Decorator.
- C) Composite.
- D) Command.

### 8. Qual padrão fornece uma interface simplificada para acessar um subsistema complexo?

- A) Facade.
- B) Prototype.
- C) Observer.
- D) Builder.

### 9. Qual padrão permite controlar o acesso a outro objeto por meio de um intermediário?

- A) Strategy.
- B) Template Method.
- C) Proxy.
- D) Adapter.

### 10. Qual padrão permite tratar objetos individuais e grupos de objetos de maneira uniforme?

- A) Composite.
- B) Factory Method.
- C) Singleton.
- D) Command.

### 11. Qual padrão permite encapsular diferentes algoritmos e alternar entre eles?

- A) Observer.
- B) Strategy.
- C) Facade.
- D) Prototype.

### 12. Qual padrão estabelece uma relação na qual vários objetos são notificados quando ocorre uma mudança ou evento?

- A) Builder.
- B) Adapter.
- C) Observer.
- D) Singleton.

### 13. Qual padrão encapsula uma solicitação como um objeto?

- A) Command.
- B) State.
- C) Composite.
- D) Factory Method.

### 14. Qual padrão define a estrutura de um algoritmo em uma classe base, permitindo que subclasses implementem etapas específicas?

- A) Proxy.
- B) Template Method.
- C) Strategy.
- D) Observer.

### 15. Qual padrão permite que um objeto altere seu comportamento de acordo com seu estado interno?

- A) Adapter.
- B) Facade.
- C) State.
- D) Builder.

### 16. Qual padrão permite encaminhar uma solicitação por uma sequência de objetos que podem processá-la?

- A) Singleton.
- B) Chain of Responsibility.
- C) Decorator.
- D) Prototype.

---

## 📚 Referências

- [Design Patterns: Elements of Reusable Object-Oriented Software — Gang of Four](https://www.pearson.com/en-us/subject-catalog/p/design-patterns-elements-of-reusable-object-oriented-software/P200000009454)
- [Refactoring.Guru — Design Patterns](https://refactoring.guru/design-patterns)
- [SourceMaking — Design Patterns](https://sourcemaking.com/design_patterns)
- [Spring Framework Documentation](https://docs.spring.io/spring-framework/reference/)
- [Oracle — Java Documentation](https://docs.oracle.com/en/java/)
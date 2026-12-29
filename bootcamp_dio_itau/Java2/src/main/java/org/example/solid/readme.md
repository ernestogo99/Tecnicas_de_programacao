# SOLID e Clean Code

## 📑 Sumário

1. [Introdução](#-introdução)
2. [O que é Clean Code?](#-o-que-é-clean-code)
3. [Os princípios SOLID](#-os-princípios-solid)
    - [S — Single Responsibility Principle](#1-single-responsibility-principle-srp)
    - [O — Open/Closed Principle](#2-openclosed-principle-ocp)
    - [L — Liskov Substitution Principle](#3-liskov-substitution-principle-lsp)
    - [I — Interface Segregation Principle](#4-interface-segregation-principle-isp)
    - [D — Dependency Inversion Principle](#5-dependency-inversion-principle-dip)
4. [Práticas de Clean Code](#-práticas-de-clean-code)
5. [SOLID vs Clean Code](#-solid-vs-clean-code)
6. [Exemplo prático](#-exemplo-prático)
7. [Erros comuns](#-erros-comuns)
8. [Boas práticas](#-boas-práticas)
9. [Resumo](#-resumo)
10. [Exercícios](#-exercícios)
11. [Referências](#-referências)

---

## 📌 Introdução

Durante o desenvolvimento de software, não basta que um programa funcione corretamente. Também é importante que seu código seja fácil de compreender, manter, testar e modificar.

À medida que um sistema cresce, algumas dificuldades começam a aparecer:

- Classes com responsabilidades demais.
- Métodos muito extensos e difíceis de compreender.
- Código duplicado em diferentes partes do sistema.
- Alto acoplamento entre classes.
- Alterações simples que acabam afetando várias funcionalidades.
- Dificuldade para realizar testes automatizados.

Para lidar com esses problemas, existem princípios e práticas que ajudam a construir software de melhor qualidade.

Dois conceitos importantes nesse contexto são:

- **SOLID:** conjunto de cinco princípios de orientação a objetos que ajudam a desenvolver sistemas mais flexíveis, coesos e de baixo acoplamento.
- **Clean Code:** conjunto de práticas e recomendações para escrever código legível, compreensível e fácil de manter.

Eles não são concorrentes. Na realidade, são complementares.

---

## 🧹 O que é Clean Code?

Clean Code, ou código limpo, é uma abordagem de desenvolvimento que busca produzir código simples, legível, organizado e fácil de modificar.

Um código limpo deve permitir que outro desenvolvedor compreenda sua intenção sem precisar gastar muito tempo investigando sua implementação.

Por exemplo, considere os dois métodos:

**Código pouco legível:**

```java
public double calc(double a, double b) {
    return a * b * 0.1;
}
```

**Código mais legível:**

```java
public double calcularDesconto(
    double preco,
    double percentual
) {
    return preco * percentual;
}
```

O segundo exemplo comunica melhor a intenção do método por meio de nomes mais descritivos.

Entretanto, Clean Code não se resume a escolher bons nomes. Também envolve organização, simplicidade, tratamento de erros, coesão, redução de duplicação e facilidade de manutenção.

### Características de um código limpo

| Característica | Descrição |
|---|---|
| Legibilidade | O código é fácil de ler e compreender. |
| Simplicidade | Evita complexidade desnecessária. |
| Organização | Classes e métodos possuem estrutura clara. |
| Coesão | Elementos relacionados ficam agrupados. |
| Baixo acoplamento | Componentes dependem pouco uns dos outros. |
| Manutenibilidade | Alterações podem ser realizadas com menor esforço. |
| Testabilidade | É possível testar as funcionalidades isoladamente. |

---

## 🧩 Os princípios SOLID

SOLID é um acrônimo que representa cinco princípios fundamentais do projeto orientado a objetos.

| Letra | Princípio | Ideia central |
|---|---|---|
| S | Single Responsibility Principle | Uma responsabilidade por classe. |
| O | Open/Closed Principle | Aberto para extensão, fechado para modificação. |
| L | Liskov Substitution Principle | Subtipos devem substituir seus tipos base. |
| I | Interface Segregation Principle | Interfaces específicas e menores. |
| D | Dependency Inversion Principle | Depender de abstrações, não de implementações concretas. |

### 1. Single Responsibility Principle (SRP)

**Princípio da Responsabilidade Única**

Uma classe deve possuir apenas uma responsabilidade, ou seja, deve ter um único motivo para mudar.

Isso não significa que uma classe deve possuir apenas um método. Significa que seus métodos devem estar relacionados a uma responsabilidade bem definida.

**Exemplo de violação:**

Imagine uma classe responsável por representar um usuário, salvar seus dados no banco e enviar e-mails.

```java
public class Usuario {

    public void cadastrar() {
        // Cadastra o usuário
    }

    public void salvarNoBanco() {
        // Salva os dados no banco
    }

    public void enviarEmail() {
        // Envia um e-mail
    }
}
```

Essa classe possui responsabilidades diferentes:

- Gerenciar os dados do usuário.
- Persistir informações.
- Enviar notificações.

Uma alteração na forma de enviar e-mails, por exemplo, pode exigir mudanças nessa classe mesmo que sua representação de usuário não tenha mudado.

**Aplicando SRP:**

```java
public class Usuario {

    public void cadastrar() {
        // Regras de cadastro do usuário
    }
}
```

```java
public class UsuarioRepository {

    public void salvar(Usuario usuario) {
        // Persistência no banco de dados
    }
}
```

```java
public class EmailService {

    public void enviarEmail(Usuario usuario) {
        // Envio de e-mail
    }
}
```

Agora cada classe possui uma responsabilidade mais bem definida.

**Benefícios:**

- Facilita a manutenção.
- Reduz o acoplamento.
- Facilita os testes unitários.
- Evita classes excessivamente grandes.

**Quando aplicar?**

Quando uma classe começa a concentrar funcionalidades que pertencem a diferentes áreas do sistema.

---

### 2. Open/Closed Principle (OCP)

**Princípio Aberto/Fechado**

Uma entidade de software deve estar aberta para extensão, mas fechada para modificação.

Isso significa que devemos conseguir adicionar novos comportamentos sem precisar alterar constantemente o código existente.

**Exemplo de violação:**

Imagine um sistema que calcula descontos de acordo com o tipo de cliente.

```java
public class DescontoService {

    public double calcular(
        String tipoCliente,
        double valor
    ) {

        if (tipoCliente.equals("COMUM")) {
            return valor * 0.05;
        }

        if (tipoCliente.equals("VIP")) {
            return valor * 0.10;
        }

        return 0;
    }
}
```

Se surgir um novo tipo de cliente, será necessário modificar a classe e adicionar outra condição.

Com o crescimento do sistema, esse código pode se tornar difícil de manter.

**Aplicando OCP:**

Primeiro, criamos uma abstração:

```java
public interface Desconto {

    double calcular(double valor);
}
```

Depois, implementamos os diferentes comportamentos:

```java
public class DescontoComum implements Desconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.05;
    }
}
```

```java
public class DescontoVip implements Desconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.10;
    }
}
```

O serviço passa a depender da abstração:

```java
public class DescontoService {

    public double calcular(
        Desconto desconto,
        double valor
    ) {
        return desconto.calcular(valor);
    }
}
```

Para adicionar um novo desconto, basta criar outra implementação da interface:

```java
public class DescontoPremium implements Desconto {

    @Override
    public double calcular(double valor) {
        return valor * 0.20;
    }
}
```

O serviço não precisa ser modificado.

**Benefícios:**

- Facilita a inclusão de novas funcionalidades.
- Reduz alterações em códigos já existentes.
- Favorece o uso de interfaces e polimorfismo.
- Diminui o risco de introduzir erros em funcionalidades existentes.

**Quando aplicar?**

Quando existe uma tendência de adicionar novos comportamentos a uma funcionalidade, como diferentes formas de pagamento, cálculo de impostos ou tipos de desconto.

---

### 3. Liskov Substitution Principle (LSP)

**Princípio da Substituição de Liskov**

Objetos de uma classe derivada devem poder substituir objetos da classe base sem comprometer o comportamento esperado do programa.

Em outras palavras, uma classe filha deve respeitar o contrato estabelecido pela classe pai.

**Exemplo de violação:**

Imagine uma classe `Ave` que define um comportamento de voar:

```java
public class Ave {

    public void voar() {
        System.out.println("A ave está voando");
    }
}
```

Agora, criamos uma classe `Pinguim` que herda de `Ave`:

```java
public class Pinguim extends Ave {

    @Override
    public void voar() {
        throw new UnsupportedOperationException(
            "Pinguins não voam"
        );
    }
}
```

O problema é que o pinguim não consegue cumprir o comportamento esperado da classe base.

Qualquer código que espere receber uma `Ave` e execute `voar()` pode falhar ao receber um `Pinguim`.

**Aplicando LSP:**

Podemos separar o comportamento de voar em uma interface específica:

```java
public interface Ave {
    void comer();
}
```

```java
public interface AveVoadora extends Ave {
    void voar();
}
```

Uma ave que voa implementa `AveVoadora`:

```java
public class Aguia implements AveVoadora {

    @Override
    public void comer() {
        System.out.println("Águia comendo");
    }

    @Override
    public void voar() {
        System.out.println("Águia voando");
    }
}
```

O pinguim implementa apenas `Ave`:

```java
public class Pinguim implements Ave {

    @Override
    public void comer() {
        System.out.println("Pinguim comendo");
    }
}
```

Agora não obrigamos o pinguim a implementar um comportamento que não faz parte de suas características.

**Benefícios:**

- Evita comportamentos inesperados.
- Torna a herança mais consistente.
- Melhora a confiabilidade do sistema.
- Facilita o uso do polimorfismo.

**Quando aplicar?**

Quando uma classe filha precisa sobrescrever métodos da classe pai de maneira incompatível, lançar exceções inesperadas ou alterar as regras estabelecidas pela classe base.

---

### 4. Interface Segregation Principle (ISP)

**Princípio da Segregação de Interfaces**

Uma classe não deve ser obrigada a implementar métodos que não utiliza.

Em vez de criar interfaces grandes e genéricas, devemos preferir interfaces menores e específicas.

**Exemplo de violação:**

Imagine uma interface que representa todos os tipos de funcionários:

```java
public interface Funcionario {

    void trabalhar();

    void programar();

    void gerenciar();
}
```

Uma classe que representa um desenvolvedor e outra que representa um gerente seriam obrigadas a implementar todos os métodos, mesmo que alguns não façam sentido.

```java
public class Desenvolvedor implements Funcionario {

    @Override
    public void trabalhar() {
        System.out.println("Trabalhando");
    }

    @Override
    public void programar() {
        System.out.println("Programando");
    }

    @Override
    public void gerenciar() {
        throw new UnsupportedOperationException();
    }
}
```

**Aplicando ISP:**

Dividimos a interface em contratos menores:

```java
public interface Trabalhador {
    void trabalhar();
}
```

```java
public interface Programador {
    void programar();
}
```

```java
public interface Gerenciador {
    void gerenciar();
}
```

Agora cada classe implementa apenas o que realmente precisa.

```java
public class Desenvolvedor
    implements Trabalhador, Programador {

    @Override
    public void trabalhar() {
        System.out.println("Trabalhando");
    }

    @Override
    public void programar() {
        System.out.println("Programando");
    }
}
```

```java
public class Gerente
    implements Trabalhador, Gerenciador {

    @Override
    public void trabalhar() {
        System.out.println("Trabalhando");
    }

    @Override
    public void gerenciar() {
        System.out.println("Gerenciando equipe");
    }
}
```

**Benefícios:**

- Evita implementações desnecessárias.
- Reduz o acoplamento.
- Facilita a evolução das interfaces.
- Torna os contratos mais específicos.

**Quando aplicar?**

Quando interfaces possuem muitos métodos e obrigam implementações a fornecer comportamentos que não fazem sentido para determinadas classes.

---

### 5. Dependency Inversion Principle (DIP)

**Princípio da Inversão de Dependência**

Módulos de alto nível não devem depender diretamente de módulos de baixo nível. Ambos devem depender de abstrações.

Além disso, abstrações não devem depender de detalhes. Detalhes devem depender de abstrações.

Para compreender esse princípio, precisamos entender dois conceitos:

- **Módulo de alto nível:** contém regras de negócio e decisões importantes do sistema.
- **Módulo de baixo nível:** contém detalhes de implementação, como acesso ao banco de dados, envio de e-mails ou comunicação com APIs externas.

**Exemplo de violação:**

Imagine um serviço que depende diretamente de uma implementação específica de banco de dados:

```java
public class UsuarioService {

    private final MySQLRepository repository =
        new MySQLRepository();

    public void cadastrar(Usuario usuario) {
        repository.salvar(usuario);
    }
}
```

O serviço está fortemente acoplado ao `MySQLRepository`.

Se futuramente quisermos utilizar PostgreSQL, será necessário modificar a implementação do serviço.

**Aplicando DIP:**

Primeiro, criamos uma abstração:

```java
public interface UsuarioRepository {

    void salvar(Usuario usuario);
}
```

A implementação MySQL passa a depender dessa abstração:

```java
public class MySQLRepository
    implements UsuarioRepository {

    @Override
    public void salvar(Usuario usuario) {
        System.out.println("Salvando no MySQL");
    }
}
```

O serviço também depende da abstração:

```java
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Usuario usuario) {
        repository.salvar(usuario);
    }
}
```

Agora podemos fornecer outra implementação sem modificar o serviço:

```java
public class PostgreSQLRepository
    implements UsuarioRepository {

    @Override
    public void salvar(Usuario usuario) {
        System.out.println("Salvando no PostgreSQL");
    }
}
```

A implementação concreta é fornecida externamente por meio do construtor.

**Benefícios:**

- Reduz o acoplamento entre componentes.
- Facilita a substituição de implementações.
- Melhora a testabilidade.
- Facilita a manutenção e evolução do sistema.

**Quando aplicar?**

Quando regras de negócio dependem diretamente de tecnologias ou implementações específicas, como bancos de dados, serviços externos ou bibliotecas.

#### DIP vs Dependency Injection

É importante não confundir esses dois conceitos.

| Conceito | Significado |
|---|---|
| DIP | Princípio de arquitetura que orienta a dependência de abstrações. |
| Dependency Injection (DI) | Técnica utilizada para fornecer dependências a um objeto externamente. |

A injeção de dependência é uma das maneiras de aplicar o princípio da inversão de dependência.

Por exemplo, no Spring Boot:

```java
@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }
}
```

O Spring pode fornecer automaticamente uma implementação compatível com a interface `UsuarioRepository`.

---

## 🧹 Práticas de Clean Code

Além dos princípios SOLID, existem diversas práticas que ajudam a produzir código mais legível e sustentável.

### 1. Utilize nomes significativos

Os nomes de variáveis, métodos e classes devem comunicar claramente sua finalidade.

**Evite:**

```java
double x = 100;
double y = 0.1;
double z = x * y;
```

**Prefira:**

```java
double preco = 100;
double percentualDesconto = 0.1;
double valorDesconto = preco * percentualDesconto;
```

O objetivo é reduzir a necessidade de comentários explicando o significado de cada variável.

### 2. Métodos devem ter responsabilidades claras

Um método deve executar uma tarefa bem definida.

**Evite:**

```java
public void processarPedido() {
    // Validar pedido
    // Calcular total
    // Salvar no banco
    // Enviar e-mail
    // Gerar relatório
}
```

Esse método concentra diversas responsabilidades.

**Prefira:**

```java
public void processarPedido(Pedido pedido) {
    validarPedido(pedido);
    calcularTotal(pedido);
    salvarPedido(pedido);
    notificarCliente(pedido);
}
```

A implementação pode ser dividida em métodos específicos, facilitando a leitura e os testes.

### 3. Evite métodos muito extensos

Métodos muito grandes geralmente indicam que existem responsabilidades que poderiam ser separadas.

Não existe um limite universal de linhas para um método. O mais importante é que ele seja fácil de compreender e tenha uma finalidade clara.

### 4. Evite duplicação de código (DRY)

DRY significa **Don't Repeat Yourself**.

A ideia é evitar duplicar regras e conhecimentos em diferentes partes do sistema.

**Evite:**

```java
public double calcularDescontoClienteA(double valor) {
    return valor * 0.10;
}

public double calcularDescontoClienteB(double valor) {
    return valor * 0.10;
}
```

**Prefira:**

```java
public double calcularDesconto(double valor) {
    return valor * 0.10;
}
```

A regra fica centralizada e pode ser reutilizada.

Entretanto, nem toda repetição de código exige abstração. Criar uma abstração prematuramente pode tornar o sistema mais complexo do que necessário.

### 5. Evite comentários desnecessários

Comentários devem explicar informações relevantes que não são evidentes pelo código.

**Evite:**

```java
// Incrementa o contador
contador++;
```

O código já comunica essa informação.

**Prefira:**

```java
// Considera apenas tentativas válidas para o limite de acesso.
contadorTentativasValidas++;
```

Comentários são úteis para explicar decisões, regras de negócio e limitações que não podem ser facilmente expressas no código.

### 6. Trate erros adequadamente

Evite esconder exceções ou retornar valores que mascaram falhas.

**Evite:**

```java
try {
    salvarUsuario(usuario);
} catch (Exception e) {
    System.out.println("Erro");
}
```

Esse tratamento não fornece informações suficientes e pode esconder a causa do problema.

**Prefira:**

```java
try {
    salvarUsuario(usuario);
} catch (SQLException e) {
    throw new IllegalStateException(
        "Não foi possível salvar o usuário",
        e
    );
}
```

A exceção original é preservada como causa, facilitando o diagnóstico.

### 7. Prefira composição quando fizer sentido

A herança estabelece uma relação de especialização entre classes. Entretanto, utilizá-la em excesso pode gerar hierarquias rígidas.

A composição permite construir objetos utilizando outros objetos, delegando responsabilidades.

Por exemplo:

```java
public class Motor {
    public void ligar() {
        System.out.println("Motor ligado");
    }
}
```

```java
public class Carro {

    private final Motor motor;

    public Carro(Motor motor) {
        this.motor = motor;
    }

    public void ligar() {
        motor.ligar();
    }
}
```

O carro utiliza um motor por composição, sem precisar herdar de `Motor`.

### 8. Evite números e textos mágicos

Valores diretamente espalhados pelo código podem dificultar a compreensão e a manutenção.

**Evite:**

```java
if (idade >= 18) {
    // ...
}
```

**Prefira:**

```java
private static final int IDADE_MINIMA = 18;

if (idade >= IDADE_MINIMA) {
    // ...
}
```

O mesmo cuidado vale para textos utilizados repetidamente.

### 9. Prefira código simples

Evite criar abstrações, classes e estruturas desnecessárias.

Um código não se torna melhor apenas por utilizar muitos padrões de projeto ou interfaces.

A melhor solução geralmente é aquela que resolve o problema com clareza e sem complexidade desnecessária.

### 10. Escreva testes automatizados

Testes ajudam a verificar se o comportamento esperado continua funcionando após alterações.

Exemplo com JUnit:

```java
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraTest {

    @Test
    void deveSomarDoisNumeros() {
        Calculadora calculadora = new Calculadora();

        int resultado = calculadora.somar(10, 20);

        assertEquals(30, resultado);
    }
}
```

Testes também ajudam a identificar classes muito acopladas ou difíceis de utilizar isoladamente.

---

## 🔍 SOLID vs Clean Code

Embora estejam relacionados, SOLID e Clean Code possuem objetivos e abrangências diferentes.

| Aspecto | SOLID | Clean Code |
|---|---|---|
| Natureza | Princípios de projeto orientado a objetos. | Práticas de escrita e organização de código. |
| Foco | Estrutura, responsabilidades e dependências. | Legibilidade, simplicidade e manutenção. |
| Aplicação | Principalmente no design de classes e componentes. | Em todo o código-fonte. |
| Objetivo | Facilitar evolução e reduzir acoplamento. | Facilitar compreensão e manutenção. |

**Como eles se complementam?**

Imagine uma classe que possui muitos métodos, concentra regras de negócio, acessa diretamente o banco de dados e envia notificações.

- SRP ajuda a separar as responsabilidades.
- OCP ajuda a permitir novas funcionalidades sem modificar constantemente o código existente.
- LSP ajuda a garantir que implementações substitutas respeitem os contratos.
- ISP ajuda a evitar interfaces grandes e genéricas.
- DIP ajuda a reduzir o acoplamento com implementações concretas.
- Clean Code ajuda a manter nomes, métodos, organização e tratamento de erros claros.

Portanto, SOLID contribui para o design da aplicação, enquanto Clean Code orienta a qualidade do código em sua implementação.

---

## 💻 Exemplo prático

Vamos considerar um sistema simples de processamento de pagamentos.

O objetivo é permitir que o sistema processe pagamentos utilizando diferentes formas de pagamento, sem precisar alterar constantemente a lógica principal.

### Estrutura sugerida

```text
src/
└── main/
    └── java/
        └── pagamento/
            ├── interfaces/
            │   └── Pagamento.java
            ├── implementations/
            │   ├── PagamentoPix.java
            │   └── PagamentoCartao.java
            └── services/
                └── PagamentoService.java
```

**Interface:**

```java
public interface Pagamento {

    void pagar(double valor);
}
```

**Implementação PIX:**

```java
public class PagamentoPix implements Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println(
            "Pagamento PIX realizado: " + valor
        );
    }
}
```

**Implementação cartão:**

```java
public class PagamentoCartao implements Pagamento {

    @Override
    public void pagar(double valor) {
        System.out.println(
            "Pagamento com cartão realizado: " + valor
        );
    }
}
```

**Serviço:**

```java
public class PagamentoService {

    private final Pagamento pagamento;

    public PagamentoService(Pagamento pagamento) {
        this.pagamento = pagamento;
    }

    public void processarPagamento(double valor) {

        if (valor <= 0) {
            throw new IllegalArgumentException(
                "Valor do pagamento inválido"
            );
        }

        pagamento.pagar(valor);
    }
}
```

**Execução:**

```java
public class Main {

    public static void main(String[] args) {

        Pagamento pagamento = new PagamentoPix();

        PagamentoService service =
            new PagamentoService(pagamento);

        service.processarPagamento(150.00);
    }
}
```

### Quais princípios foram aplicados?

| Princípio | Aplicação |
|---|---|
| SRP | O serviço processa pagamentos, enquanto cada implementação representa uma forma de pagamento. |
| OCP | Novas formas de pagamento podem ser adicionadas por meio de novas implementações. |
| LSP | As implementações devem respeitar o contrato definido por `Pagamento`. |
| ISP | A interface possui apenas o método necessário para o contrato de pagamento. |
| DIP | `PagamentoService` depende da abstração `Pagamento`, não de uma implementação específica. |

Também foram utilizadas práticas de Clean Code:

- Nomes descritivos.
- Métodos com responsabilidades claras.
- Tratamento explícito de valores inválidos.
- Separação de responsabilidades.
- Código organizado e legível.

**Observação:** o exemplo é didático. Em um sistema real, também seria necessário considerar transações, integração com provedores, segurança, idempotência, tratamento de falhas e regras específicas de cada meio de pagamento.

---

## ⚠️ Erros comuns

Alguns equívocos podem surgir ao tentar aplicar esses princípios:

| Equívoco | Entendimento correto |
|---|---|
| SRP significa uma classe com apenas um método. | Significa uma responsabilidade bem definida. |
| OCP proíbe modificar qualquer código existente. | Busca evitar modificações recorrentes para adicionar novos comportamentos. |
| Toda classe filha deve herdar de outra classe. | Herança deve representar uma relação válida de substituição. |
| ISP significa criar uma interface para cada método. | Interfaces devem representar contratos coesos e específicos. |
| DIP é a mesma coisa que injeção de dependência. | DIP é um princípio; DI é uma técnica. |
| Clean Code significa escrever o menor código possível. | O objetivo é escrever código claro, simples e sustentável. |
| Todo código duplicado precisa virar uma abstração. | A abstração deve trazer benefício real e evitar complexidade desnecessária. |
| Aplicar SOLID sempre exige mais classes e interfaces. | A aplicação deve ser proporcional à complexidade do problema. |

---

## ✅ Boas práticas

- Dê nomes claros para classes, métodos e variáveis.
- Mantenha cada classe com uma responsabilidade bem definida.
- Evite métodos extensos e com múltiplas finalidades.
- Utilize interfaces quando houver contratos e necessidade real de abstração.
- Prefira composição quando a herança não representar uma relação adequada.
- Evite dependências desnecessárias entre classes.
- Centralize regras de negócio para evitar duplicação.
- Trate exceções sem esconder erros.
- Escreva testes automatizados.
- Evite abstrações prematuras e padrões de projeto sem necessidade.
- Refatore continuamente, sem alterar o comportamento esperado do sistema.

**Importante:** SOLID e Clean Code são diretrizes, não regras absolutas. A aplicação deve considerar o contexto, o tamanho e a complexidade do projeto.

---

## 📝 Resumo

| Conceito | Resumo |
|---|---|
| Clean Code | Código legível, simples e fácil de manter. |
| SRP | Uma classe deve ter um único motivo para mudar. |
| OCP | Aberto para extensão e fechado para modificação. |
| LSP | Classes derivadas devem substituir suas classes base corretamente. |
| ISP | Interfaces específicas devem evitar métodos desnecessários. |
| DIP | Módulos devem depender de abstrações, não de implementações concretas. |
| DRY | Evitar duplicação de conhecimento e regras. |
| Composição | Construir objetos utilizando outros objetos. |
| Refatoração | Melhorar a estrutura interna sem alterar o comportamento externo. |

### 💡 Para memorizar SOLID

- **S:** Uma responsabilidade.
- **O:** Extensão sem modificação recorrente.
- **L:** Substituição sem quebrar o comportamento.
- **I:** Interfaces menores e específicas.
- **D:** Dependência de abstrações.

---

## 🧠 Exercícios

### 1. Qual é o objetivo principal do princípio SRP?

- A) Fazer com que uma classe possua apenas um método.
- B) Garantir que uma classe tenha apenas um motivo para mudar.
- C) Impedir que uma classe utilize outras classes.
- D) Garantir que todos os métodos sejam estáticos.

### 2. O que significa dizer que uma classe deve estar aberta para extensão e fechada para modificação?

- A) O código não pode ser alterado depois de compilado.
- B) Novas funcionalidades devem ser adicionadas preferencialmente sem modificar o código existente.
- C) Todas as classes devem ser abstratas.
- D) Uma classe não pode implementar interfaces.

### 3. Qual princípio SOLID está relacionado à substituição de objetos de classes derivadas por objetos de suas classes base?

- A) SRP.
- B) OCP.
- C) LSP.
- D) ISP.

### 4. Qual é o principal objetivo do ISP?

- A) Evitar que classes dependam de interfaces.
- B) Garantir que todas as classes implementem os mesmos métodos.
- C) Impedir a utilização de herança.
- D) Evitar que classes sejam obrigadas a implementar métodos que não utilizam.

### 5. Qual alternativa representa corretamente o DIP?

- A) Classes devem depender diretamente das implementações concretas.
- B) Módulos de alto e baixo nível devem depender de abstrações.
- C) Toda dependência deve ser criada utilizando `new`.
- D) Interfaces devem depender das classes concretas.

### 6. Qual é a diferença entre DIP e Dependency Injection?

- A) São exatamente o mesmo conceito.
- B) DIP é uma técnica de programação e DI é um princípio.
- C) DIP é um princípio de projeto e DI é uma técnica para fornecer dependências.
- D) DI é utilizada exclusivamente no Spring Boot.

### 7. O que significa DRY?

- A) Don't Repeat Yourself.
- B) Design Reusable Yield.
- C) Don't Return Yourself.
- D) Design Repeated Yield.

### 8. Qual alternativa representa uma prática de Clean Code?

- A) Criar métodos com várias responsabilidades para reduzir a quantidade de métodos.
- B) Utilizar nomes curtos e sem significado para economizar espaço.
- C) Duplicar regras de negócio para evitar dependências.
- D) Utilizar nomes significativos e manter métodos com responsabilidades claras.

---

## 📚 Referências

- [Robert C. Martin — Clean Code](https://www.pearson.com/en-us/subject-catalog/p/clean-code-a-handbook-of-agile-software-craftsmanship/P200000009528)
- [Robert C. Martin — The Principles of OOD](https://butunclebob.com/ArticleS.UncleBob.PrinciplesOfOod)
- [Martin Fowler — Refactoring](https://refactoring.com/)
- [Martin Fowler — Dependency Injection](https://martinfowler.com/articles/injection.html)
- [Oracle — Java Documentation](https://docs.oracle.com/en/java/)
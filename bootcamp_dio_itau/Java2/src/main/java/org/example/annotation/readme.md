# 🏷️ Annotations (Anotações) em Java

## 📑 Sumário

1. [Introdução](#-1-introdução)
2. [O que são Annotations?](#-2-o-que-são-annotations)
3. [Como funcionam?](#-3-como-funcionam)
4. [Annotations nativas do Java](#-4-annotations-nativas-do-java)
5. [Meta-Annotations](#-5-meta-annotations)
6. [Criando Annotations personalizadas](#-6-criando-annotations-personalizadas)
7. [Parâmetros e valores padrão](#-7-parâmetros-e-valores-padrão)
8. [Retention Policy](#-8-retention-policy)
9. [Target](#-9-target)
10. [Annotations repetíveis](#-10-annotations-repetíveis)
11. [Lendo Annotations com Reflection](#-11-lendo-annotations-com-reflection)
12. [Annotations e Processamento em tempo de compilação](#-12-annotations-e-processamento-em-tempo-de-compilação)
13. [Annotations em frameworks](#-13-annotations-em-frameworks)
14. [Boas práticas](#-14-boas-práticas)
15. [Resumo](#-15-resumo)
16. [Exercícios](#-16-exercícios)
17. [Referências](#-17-referências)

---

## 🏷️ 1. Introdução

Durante o desenvolvimento Java, encontramos frequentemente estruturas como:

```java
@Override
public String toString() {
    return "Usuario";
}
```

Ou:

```java
@Entity
@Table(name = "usuarios")
public class Usuario {
}
```

Essas estruturas são chamadas de **Annotations**.

Elas permitem adicionar metadados ao código, fornecendo informações que podem ser utilizadas pelo compilador, ferramentas de desenvolvimento, bibliotecas e frameworks.

São amplamente utilizadas em:

- Spring Boot.
- Hibernate.
- JUnit.
- Jakarta Persistence (JPA).
- Lombok.
- Jakarta Validation.

Compreender annotations é importante porque muitos frameworks Java utilizam esse mecanismo para configurar e controlar o comportamento das aplicações.

## 🔎 2. O que são Annotations?

Annotations são estruturas da linguagem Java utilizadas para adicionar metadados a elementos do código.

Esses metadados podem estar associados a:

- Classes.
- Interfaces.
- Métodos.
- Atributos.
- Construtores.
- Parâmetros.
- Variáveis locais.
- Outros elementos da linguagem.

Uma annotation é identificada pelo símbolo `@`, seguido pelo seu nome.

Exemplo:

```java
@Override
public void executar() {
    System.out.println("Executando...");
}
```

Nesse exemplo, `@Override` informa que o método está sobrescrevendo um método herdado.

### 2.1. Qual é a finalidade?

Annotations permitem adicionar informações sem precisar modificar diretamente a lógica do método ou da classe.

Por exemplo, podemos utilizar uma annotation para:

- Informar que um método sobrescreve outro.
- Indicar que um método está obsoleto.
- Configurar o mapeamento de uma entidade para uma tabela.
- Definir regras de validação.
- Identificar métodos que devem ser executados como testes.
- Configurar endpoints de uma API.
- Indicar configurações de segurança.

### 2.2. Annotation não é um comentário

Embora annotations adicionem informações ao código, elas não são simplesmente comentários.

Compare:

```java
// Este método sobrescreve um método da classe pai.
public void executar() {
}
```

Com:

```java
@Override
public void executar() {
}
```

No primeiro exemplo, temos apenas um comentário, que não possui efeito sobre a verificação do compilador.

No segundo, a annotation possui significado para o compilador. Se o método não estiver realmente sobrescrevendo outro método, o código apresentará um erro de compilação.

Portanto, annotations podem participar efetivamente do funcionamento e da validação de uma aplicação.

## ⚙️ 3. Como funcionam?

Annotations funcionam como metadados que podem ser interpretados em diferentes momentos do ciclo de desenvolvimento e execução.

De maneira geral, existem três possibilidades:

1. **Tempo de compilação:** o compilador verifica informações e pode emitir avisos ou erros.
2. **Tempo de compilação por ferramentas:** processadores de annotations podem analisar o código e gerar novos arquivos.
3. **Tempo de execução:** a aplicação pode consultar annotations por meio de Reflection.

### 3.1. Exemplo com @Override

```java
class Animal {

    public void emitirSom() {
        System.out.println("Som do animal");
    }
}

class Cachorro extends Animal {

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }
}
```

O `@Override` informa ao compilador que o método deve sobrescrever um método herdado.

Se escrevermos:

```java
@Override
public void emitirSomm() {
}
```

O compilador identificará que não existe um método correspondente para sobrescrever.

### 3.2. Fluxo simplificado

```text
CÓDIGO JAVA
     |
     ▼
ANNOTATIONS
     |
     ▼
COMPILAÇÃO
     |
     ├── Verificação pelo compilador
     |
     ├── Processamento por ferramentas
     |
     ▼
ARQUIVOS COMPILADOS
     |
     ▼
EXECUÇÃO
     |
     └── Leitura por Reflection,
         quando disponível
```

**Importante:** nem toda annotation é processada em todas essas etapas. Isso depende de sua finalidade e configuração.

## ☕ 4. Annotations nativas do Java

O Java disponibiliza diversas annotations prontas para utilização.

As mais importantes para começar são:

### 4.1. @Override

Indica que um método sobrescreve um método declarado em uma superclasse ou implementa um método de uma interface.

```java
class Animal {

    public void emitirSom() {
        System.out.println("Som");
    }
}

class Gato extends Animal {

    @Override
    public void emitirSom() {
        System.out.println("Miau");
    }
}
```

**Vantagem:** permite que o compilador identifique erros de sobrescrita.

### 4.2. @Deprecated

Indica que um elemento não é mais recomendado para utilização.

```java
class Calculadora {

    @Deprecated
    public int multiplicarAntigo(int a, int b) {
        return a * b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }
}
```

Ao utilizar o método obsoleto, o compilador pode emitir um aviso.

Também podemos informar o motivo da descontinuação:

```java
@Deprecated(since = "2.0", forRemoval = true)
public void metodoAntigo() {
}
```

- `since`: versão em que o elemento foi marcado como obsoleto.
- `forRemoval`: indica se ele está previsto para remoção.

A annotation não remove automaticamente o método.

### 4.3. @SuppressWarnings

Suprime determinados avisos do compilador.

```java
@SuppressWarnings("unchecked")
public void executar() {

    List lista = new ArrayList();

    lista.add("Java");

    List<String> linguagens = lista;
}
```

Nesse caso, a annotation suprime o aviso relacionado à conversão não verificada.

Podemos utilizar diferentes categorias:

| Categoria | Finalidade |
|---|---|
| `"unchecked"` | Operações de tipo não verificadas |
| `"deprecation"` | Utilização de elementos obsoletos |
| `"rawtypes"` | Utilização de tipos genéricos sem parâmetros |
| `"unused"` | Elementos não utilizados, quando reconhecido pela ferramenta |

**Boa prática:** utilize `@SuppressWarnings` apenas quando necessário e no menor escopo possível. Ela não corrige o problema, apenas suprime o aviso.

### 4.4. @FunctionalInterface

Indica que uma interface deve possuir exatamente um método abstrato.

```java
@FunctionalInterface
interface Operacao {

    int executar(int a, int b);
}
```

Isso permite sua utilização com expressões lambda:

```java
public class Main {

    public static void main(String[] args) {

        Operacao soma = (a, b) -> a + b;

        System.out.println(soma.executar(10, 20));
    }
}
```

Se adicionarmos outro método abstrato à interface, o compilador apresentará um erro.

Métodos `default` e `static` não contam como métodos abstratos para essa regra.

### 4.5. @SafeVarargs

Indica que um método com parâmetro varargs genérico não realiza operações potencialmente inseguras com seu array de argumentos.

```java
public class Utilitario {

    @SafeVarargs
    public static <T> void imprimir(T... valores) {

        for (T valor : valores) {
            System.out.println(valor);
        }
    }
}
```

Essa annotation deve ser utilizada somente quando o método realmente respeitar as garantias de segurança esperadas.

Ela não torna automaticamente uma implementação segura.

### 4.6. Comparação

| Annotation | Finalidade |
|---|---|
| `@Override` | Verificar sobrescrita de métodos |
| `@Deprecated` | Indicar elementos obsoletos |
| `@SuppressWarnings` | Suprimir avisos do compilador |
| `@FunctionalInterface` | Indicar uma interface funcional |
| `@SafeVarargs` | Indicar segurança em determinados usos de varargs genérico |

## 🧩 5. Meta-Annotations

Meta-Annotations são annotations utilizadas para configurar outras annotations.

Elas permitem definir características como:

- Onde uma annotation pode ser utilizada.
- Por quanto tempo ela estará disponível.
- Se pode ser repetida.
- Se pode ser herdada em determinadas situações.

As principais são:

- `@Retention`
- `@Target`
- `@Documented`
- `@Inherited`
- `@Repeatable`

Vamos entender cada uma.

## 🛠️ 6. Criando Annotations personalizadas

Além das annotations nativas, podemos criar nossas próprias annotations.

Para isso, utilizamos a palavra-chave `@interface`.

Exemplo:

```java
public @interface MinhaAnnotation {
}
```

Essa declaração cria uma annotation personalizada chamada `MinhaAnnotation`.

Podemos utilizá-la em uma classe:

```java
@MinhaAnnotation
public class Usuario {
}
```

### 6.1. Exemplo prático

Imagine que estamos desenvolvendo um sistema e queremos identificar classes que representam funcionalidades experimentais.

Podemos criar uma annotation:

```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Experimental {
}
```

Agora podemos utilizá-la:

```java
@Experimental
public class NovaFuncionalidade {

    public void executar() {
        System.out.println("Funcionalidade experimental");
    }
}
```

Nesse exemplo:

- `@interface` cria a annotation.
- `@Retention` define sua disponibilidade em tempo de execução.
- `@Target` determina que ela pode ser utilizada em tipos, como classes e interfaces.

Mais adiante, veremos como consultar essa annotation.

## 📝 7. Parâmetros e valores padrão

Annotations personalizadas podem possuir elementos que funcionam de maneira semelhante a parâmetros.

Exemplo:

```java
public @interface Informacao {

    String autor();

    String versao();

}
```

Utilização:

```java
@Informacao(
    autor = "Ernesto",
    versao = "1.0"
)
public class Sistema {
}
```

Observe que os valores são informados pelos nomes dos elementos.

### 7.1. Valores padrão

Podemos definir valores padrão utilizando `default`.

```java
public @interface Informacao {

    String autor();

    String versao() default "1.0";

}
```

Agora, podemos omitir a versão:

```java
@Informacao(autor = "Ernesto")
public class Sistema {
}
```

### 7.2. Elemento chamado value

Quando uma annotation possui um único elemento chamado `value`, podemos omitir o nome do elemento na utilização.

```java
public @interface Permissao {

    String value();

}
```

Utilização:

```java
@Permissao("ADMIN")
public class UsuarioController {
}
```

Também poderíamos escrever:

```java
@Permissao(value = "ADMIN")
public class UsuarioController {
}
```

As duas formas são válidas.

### 7.3. Tipos permitidos

Os elementos de uma annotation possuem tipos específicos.

Podem utilizar:

- Tipos primitivos (`int`, `boolean`, `double` etc.).
- `String`.
- `Class` e seus parâmetros.
- Tipos enum.
- Outras annotations.
- Arrays dos tipos permitidos.

Não podemos utilizar tipos arbitrários como `List`, `Map` ou objetos comuns como elementos de uma annotation.

Exemplo:

```java
public @interface Configuracao {

    String nome();

    int quantidade() default 10;

    boolean ativo() default true;

    Class<?> tipo();

}
```

Utilização:

```java
@Configuracao(
    nome = "Processamento",
    quantidade = 20,
    tipo = String.class
)
public class Processador {
}
```

## ⏳ 8. Retention Policy

`@Retention` define até quando uma annotation estará disponível.

Existem três políticas principais:

### 8.1. SOURCE

A annotation existe apenas no código-fonte.

Ela não é mantida no arquivo `.class`.

```java
@Retention(RetentionPolicy.SOURCE)
public @interface MinhaAnnotation {
}
```

É utilizada em situações em que a informação só é necessária durante a compilação.

### 8.2. CLASS

A annotation é armazenada no arquivo `.class`, mas não precisa estar disponível em tempo de execução por Reflection.

É o comportamento padrão quando não especificamos `@Retention`.

```java
@Retention(RetentionPolicy.CLASS)
public @interface MinhaAnnotation {
}
```

### 8.3. RUNTIME

A annotation permanece disponível durante a execução da aplicação.

Isso permite consultá-la utilizando Reflection.

```java
@Retention(RetentionPolicy.RUNTIME)
public @interface MinhaAnnotation {
}
```

### 8.4. Comparação

| Retention Policy | Código-fonte | Arquivo `.class` | Reflection em execução |
|---|---|---|---|
| SOURCE | Sim | Não | Não |
| CLASS | Sim | Sim | Não |
| RUNTIME | Sim | Sim | Sim |

**Dica:** se você precisa consultar uma annotation durante a execução da aplicação, normalmente deve utilizar `RetentionPolicy.RUNTIME`.

## 🎯 9. Target

`@Target` determina em quais elementos uma annotation pode ser utilizada.

Exemplo:

```java
@Target(ElementType.METHOD)
public @interface Executavel {
}
```

Essa annotation só poderá ser aplicada a métodos.

```java
public class Tarefa {

    @Executavel
    public void executar() {
        System.out.println("Executando tarefa");
    }
}
```

Se tentarmos utilizá-la em uma classe, teremos um erro de compilação.

### 9.1. Principais ElementTypes

| ElementType | Onde pode ser utilizado |
|---|---|
| TYPE | Classes, interfaces, enums e records |
| FIELD | Atributos |
| METHOD | Métodos |
| PARAMETER | Parâmetros |
| CONSTRUCTOR | Construtores |
| LOCAL_VARIABLE | Variáveis locais |
| ANNOTATION_TYPE | Outras annotations |
| PACKAGE | Pacotes |
| TYPE_PARAMETER | Parâmetros de tipos genéricos |
| TYPE_USE | Utilizações de tipos |
| MODULE | Módulos Java |
| RECORD_COMPONENT | Componentes de records |

### 9.2. Múltiplos targets

Uma annotation pode ser utilizada em mais de um elemento.

```java
@Target({
    ElementType.TYPE,
    ElementType.METHOD,
    ElementType.FIELD
})
public @interface Identificador {
}
```

Agora podemos utilizá-la em classes, métodos e atributos.

## 🔁 10. Annotations repetíveis

Normalmente, uma annotation não pode ser repetida no mesmo elemento.

Porém, Java permite criar annotations repetíveis utilizando `@Repeatable`.

Exemplo:

```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Repeatable(Tags.class)
public @interface Tag {

    String value();

}
```

Precisamos criar uma annotation de agrupamento:

```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Tags {

    Tag[] value();

}
```

Agora podemos utilizar a mesma annotation várias vezes:

```java
@Tag("Java")
@Tag("Spring")
@Tag("Backend")
public class Sistema {
}
```

Isso permite associar múltiplos metadados do mesmo tipo a um elemento.

## 🔍 11. Lendo Annotations com Reflection

Reflection é um recurso do Java que permite inspecionar e interagir com classes, métodos, atributos e outras estruturas durante a execução.

Podemos utilizá-lo para consultar annotations marcadas com `RetentionPolicy.RUNTIME`.

### 11.1. Exemplo completo

Primeiro, criamos uma annotation:

```java
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.annotation.ElementType;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Informacao {

    String autor();

    String versao();

}
```

Agora, aplicamos a annotation em uma classe:

```java
@Informacao(
    autor = "Ernesto",
    versao = "1.0"
)
public class Sistema {
}
```

Podemos consultar seus valores utilizando Reflection:

```java
public class Main {

    public static void main(String[] args) {

        Class<Sistema> classe = Sistema.class;

        if (classe.isAnnotationPresent(Informacao.class)) {

            Informacao informacao =
                classe.getAnnotation(Informacao.class);

            System.out.println(informacao.autor());
            System.out.println(informacao.versao());
        }
    }
}
```

Saída:

```text
Ernesto
1.0
```

### 11.2. Métodos importantes

| Método | Finalidade |
|---|---|
| `isAnnotationPresent()` | Verifica se uma annotation está presente |
| `getAnnotation()` | Obtém uma annotation específica |
| `getAnnotations()` | Obtém as annotations disponíveis, incluindo as herdadas quando aplicável |
| `getDeclaredAnnotations()` | Obtém as annotations declaradas diretamente no elemento |

Também podemos consultar annotations de métodos:

```java
Method metodo = Sistema.class.getDeclaredMethod("executar");

if (metodo.isAnnotationPresent(Executavel.class)) {
    System.out.println("Método executável");
}
```

Para esse exemplo, a classe `Sistema` precisa possuir o método `executar()` e a annotation `Executavel` deve estar configurada com `RetentionPolicy.RUNTIME` e `ElementType.METHOD`.

**Importante:** Reflection permite inspecionar metadados, mas não significa que toda annotation executa automaticamente alguma ação. É necessário que algum componente interprete essas informações.

## 🧰 12. Annotations e Processamento em tempo de compilação

Além da Reflection, Java possui um mecanismo chamado *Annotation Processing*.

Ele permite criar ferramentas que analisam annotations durante a compilação.

Essas ferramentas são chamadas de **Annotation Processors**.

Podem ser utilizadas para:

- Validar estruturas do código.
- Gerar classes automaticamente.
- Criar implementações.
- Gerar arquivos de configuração.
- Verificar convenções.

### 12.1. Como funciona?

Imagine que criamos uma annotation:

```java
@GerarImplementacao
public interface UsuarioService {
}
```

Um processador pode identificar essa annotation durante a compilação e gerar automaticamente um arquivo Java.

O processo pode ser representado assim:

```text
CÓDIGO-FONTE
     |
     ▼
ANNOTATION PROCESSOR
     |
     ▼
ANÁLISE DAS ANNOTATIONS
     |
     ▼
GERAÇÃO DE CÓDIGO
     |
     ▼
COMPILAÇÃO
```

### 12.2. Diferença entre Reflection e Annotation Processing

| Característica | Reflection | Annotation Processing |
|---|---|---|
| Momento | Execução | Compilação |
| Objetivo | Inspecionar estruturas | Analisar e processar metadados |
| Pode gerar código | Não diretamente | Sim |
| Utilização | Frameworks e mecanismos dinâmicos | Ferramentas de geração e validação |

Um exemplo conhecido de ferramenta que utiliza processamento de annotations é o Lombok.

## 🚀 13. Annotations em frameworks

Annotations são muito utilizadas em frameworks Java porque permitem configurar comportamentos de maneira declarativa.

Em vez de escrever manualmente toda a infraestrutura, podemos utilizar annotations para informar ao framework como determinados componentes devem funcionar.

### 13.1. Spring Boot

O Spring utiliza annotations para configurar componentes, dependências, rotas HTTP e outras funcionalidades.

Exemplos:

| Annotation | Finalidade |
|---|---|
| `@Component` | Identifica um componente gerenciado pelo Spring |
| `@Service` | Identifica um componente de serviço |
| `@Repository` | Identifica um componente de persistência |
| `@Controller` | Define um Controller MVC |
| `@RestController` | Define um Controller REST |
| `@Autowired` | Solicita injeção de dependência |
| `@Configuration` | Identifica uma classe de configuração |
| `@Bean` | Declara um objeto gerenciado pelo Spring |
| `@SpringBootApplication` | Define a configuração principal da aplicação |
| `@GetMapping` | Mapeia requisições HTTP GET |
| `@PostMapping` | Mapeia requisições HTTP POST |
| `@RequestBody` | Obtém dados do corpo da requisição |
| `@PathVariable` | Obtém parâmetros do caminho da URL |
| `@RequestParam` | Obtém parâmetros de consulta |

Exemplo:

```java
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return service.buscar(id);
    }
}
```

Nesse exemplo, o Spring interpreta as annotations para identificar o Controller e mapear a rota HTTP.

**Observação:** `@Autowired` existe e é bastante conhecido, mas a injeção por construtor costuma ser preferível quando temos dependências obrigatórias.

### 13.2. JPA e Hibernate

Annotations também são utilizadas para mapear objetos Java para tabelas do banco de dados.

Exemplo:

```java
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true)
    private String email;
}
```

Principais annotations:

| Annotation | Finalidade |
|---|---|
| `@Entity` | Identifica uma entidade persistente |
| `@Table` | Configura a tabela |
| `@Id` | Identifica a chave primária |
| `@GeneratedValue` | Configura a geração de identificadores |
| `@Column` | Configura uma coluna |
| `@OneToOne` | Relacionamento um para um |
| `@OneToMany` | Relacionamento um para muitos |
| `@ManyToOne` | Relacionamento muitos para um |
| `@ManyToMany` | Relacionamento muitos para muitos |
| `@JoinColumn` | Configura uma coluna de associação |

### 13.3. Jakarta Validation

Permite definir regras de validação utilizando annotations.

Exemplo:

```java
public record UsuarioRequest(

    @NotBlank
    String nome,

    @NotBlank
    @Email
    String email,

    @Positive
    int idade

) {
}
```

Principais annotations:

| Annotation | Finalidade |
|---|---|
| `@NotNull` | Não permite nulo |
| `@NotBlank` | Não permite texto nulo, vazio ou composto por espaços |
| `@NotEmpty` | Não permite valor nulo ou vazio |
| `@Email` | Valida o formato de e-mail |
| `@Size` | Define tamanho mínimo e máximo |
| `@Min` | Define valor mínimo |
| `@Max` | Define valor máximo |
| `@Positive` | Exige valor positivo |
| `@Past` | Exige data no passado |
| `@Future` | Exige data no futuro |

### 13.4. JUnit

JUnit utiliza annotations para estruturar testes automatizados.

Exemplo:

```java
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculadoraTest {

    @Test
    void deveSomarDoisNumeros() {

        int resultado = 10 + 20;

        assertEquals(30, resultado);
    }
}
```

Principais annotations do JUnit 5:

| Annotation | Finalidade |
|---|---|
| `@Test` | Identifica um método de teste |
| `@BeforeEach` | Executa antes de cada teste |
| `@AfterEach` | Executa depois de cada teste |
| `@BeforeAll` | Executa uma vez antes dos testes da classe |
| `@AfterAll` | Executa uma vez depois dos testes da classe |
| `@Disabled` | Desabilita um teste |
| `@ParameterizedTest` | Executa um teste com diferentes parâmetros |
| `@DisplayName` | Define um nome descritivo para o teste |

### 13.5. Lombok

Lombok utiliza annotations e processamento de código para reduzir código repetitivo.

Exemplo:

```java
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    private Long id;

    private String nome;

    private String email;
}
```

Nesse exemplo, o Lombok gera automaticamente métodos como getters, setters e construtores durante o processamento do projeto.

Algumas annotations conhecidas:

| Annotation | Finalidade |
|---|---|
| `@Getter` | Gera getters |
| `@Setter` | Gera setters |
| `@NoArgsConstructor` | Gera construtor sem argumentos |
| `@AllArgsConstructor` | Gera construtor com todos os campos |
| `@RequiredArgsConstructor` | Gera construtor para campos obrigatórios |
| `@ToString` | Gera método `toString()` |
| `@EqualsAndHashCode` | Gera `equals()` e `hashCode()` |
| `@Builder` | Disponibiliza o padrão Builder |
| `@Data` | Combina várias funcionalidades de geração de código |

**Importante:** annotations de frameworks não são necessariamente annotations nativas do Java. Por exemplo, `@Entity` pertence à especificação Jakarta Persistence, enquanto `@Test` pertence ao JUnit.

## 🧠 14. Boas práticas

Ao trabalhar com annotations, considere:

### 14.1. Utilize annotations com propósito

Não crie annotations apenas para substituir comentários.

Elas devem representar informações que serão utilizadas por compiladores, ferramentas ou componentes da aplicação.

### 14.2. Escolha corretamente a Retention Policy

- `SOURCE`: quando a informação só é necessária durante a compilação.
- `CLASS`: quando precisa permanecer no bytecode, mas não ser consultada em execução.
- `RUNTIME`: quando precisa ser consultada durante a execução.

### 14.3. Restrinja os elementos com Target

Defina onde a annotation poderá ser utilizada.

Isso evita aplicações incorretas e melhora a clareza do código.

### 14.4. Evite annotations redundantes

Não adicione annotations sem necessidade.

Exemplo: não é necessário utilizar `@Override` em métodos que não sobrescrevem outros métodos.

### 14.5. Entenda o comportamento do framework

Uma annotation não executa necessariamente uma funcionalidade sozinha.

Por exemplo, `@Transactional` depende da infraestrutura do Spring ou de outro mecanismo de gerenciamento de transações para produzir seu efeito.

### 14.6. Tenha cuidado com Reflection

Reflection oferece flexibilidade, mas pode introduzir:

- Maior complexidade.
- Dificuldade de depuração.
- Dependência de detalhes internos.
- Custos adicionais de execução.

Utilize quando houver uma necessidade real.

## 📚 15. Resumo

| Conceito | Definição |
|---|---|
| Annotation | Metadado associado a elementos do código |
| `@interface` | Sintaxe para criar annotations personalizadas |
| `@Override` | Indica sobrescrita de método |
| `@Deprecated` | Indica elemento obsoleto |
| `@SuppressWarnings` | Suprime avisos do compilador |
| `@FunctionalInterface` | Indica uma interface funcional |
| `@Retention` | Define a disponibilidade da annotation |
| `@Target` | Define onde a annotation pode ser aplicada |
| `@Documented` | Inclui a annotation na documentação gerada |
| `@Inherited` | Permite herança de determinadas annotations de classe |
| `@Repeatable` | Permite repetir uma annotation |
| Reflection | Permite inspecionar estruturas durante a execução |
| Annotation Processing | Processa annotations durante a compilação |

### Fluxo geral

```text
CRIAÇÃO DA ANNOTATION
          |
          ▼
APLICAÇÃO NO CÓDIGO
          |
          ▼
INTERPRETAÇÃO
          |
          ├── Compilador
          |
          ├── Annotation Processor
          |
          └── Reflection
                   |
                   ▼
          COMPORTAMENTO OU
          PROCESSAMENTO DEFINIDO
```

**Ideia central:** annotations são metadados associados ao código Java. Elas permitem que compiladores, ferramentas e frameworks identifiquem informações e utilizem essas informações para validar, configurar, gerar ou executar funcionalidades.

---

## 📝 16. Exercícios

### Exercícios conceituais

1. O que são annotations em Java?
2. Qual é a diferença entre uma annotation e um comentário?
3. Para que serve a annotation `@Override`?
4. Qual é a finalidade de `@Deprecated`?
5. O que acontece quando utilizamos `@SuppressWarnings`?
6. O que é uma meta-annotation?
7. Para que serve `@Retention`?
8. Qual é a diferença entre `SOURCE`, `CLASS` e `RUNTIME`?
9. Para que serve `@Target`?
10. Qual é a finalidade de `@Repeatable`?
11. Como podemos criar uma annotation personalizada?
12. O que é Reflection?
13. Qual é a diferença entre Reflection e Annotation Processing?
14. Por que frameworks como Spring Boot utilizam annotations?
15. Uma annotation executa automaticamente uma funcionalidade? Explique.

### Exercícios práticos

**1. Criando uma annotation**

Crie uma annotation chamada `Autor` com os seguintes elementos:

- `nome`.
- `email`.
- `versao`.

Configure para que ela possa ser utilizada em classes e permaneça disponível durante a execução.

**2. Consultando uma annotation**

Crie uma classe que utilize a annotation `Autor`.

Utilize Reflection para recuperar e imprimir seus valores.

**3. Criando uma annotation de validação**

Crie uma annotation chamada `Obrigatorio`, que possa ser aplicada a atributos.

Pesquise como utilizar Reflection para identificar quais atributos possuem essa annotation.

**4. Trabalhando com annotations repetíveis**

Crie uma annotation chamada `Tecnologia` que possa ser repetida em uma classe.

Utilize-a para identificar as tecnologias utilizadas em um projeto.

**5. Explorando frameworks**

Crie uma pequena API com Spring Boot e identifique:

- Quais classes possuem `@RestController`.
- Quais classes possuem `@Service`.
- Quais interfaces estendem `JpaRepository`.
- Quais métodos possuem `@GetMapping`.
- Quais atributos utilizam annotations de validação.

---

## 📚 17. Referências

- [Oracle — Annotations](https://docs.oracle.com/javase/tutorial/java/annotations/)
- [Oracle — Annotations in Java](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/annotation/package-summary.html)
- [Oracle — Reflection](https://docs.oracle.com/javase/tutorial/reflect/)
- [Oracle — Annotation Processing](https://docs.oracle.com/en/java/javase/21/docs/api/java.compiler/javax/annotation/processing/package-summary.html)
- [Spring Framework Documentation](https://docs.spring.io/spring-framework/reference/)
- [Jakarta Persistence](https://jakarta.ee/specifications/persistence/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Project Lombok](https://projectlombok.org/)

---

**Fim do material — Annotations em Java.**
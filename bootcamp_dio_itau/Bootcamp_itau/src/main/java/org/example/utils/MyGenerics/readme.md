# Java Generics

## Índice

1. [Introdução](#introdução)
2. [O que são Generics?](#o-que-são-generics)
3. [Por que utilizar Generics?](#por-que-utilizar-generics)
4. [Classes Genéricas](#classes-genéricas)
5. [Interfaces Genéricas](#interfaces-genéricas)
6. [Métodos Genéricos](#métodos-genéricos)
7. [Múltiplos Parâmetros de Tipo](#múltiplos-parâmetros-de-tipo)
8. [Bounded Types](#bounded-types)
9. [Wildcards](#wildcards)
10. [Regra PECS](#regra-pecs)
11. [Type Erasure](#type-erasure)
12. [Generics e Collections](#generics-e-collections)
13. [Limitações dos Generics](#limitações-dos-generics)
14. [Boas Práticas](#boas-práticas)
15. [Resumo](#resumo)

---

## Introdução

Generics foram introduzidos no Java 5 e permitem desenvolver classes, interfaces e métodos que trabalham com diferentes tipos de dados, mantendo a segurança de tipos (*type safety*).

Com Generics, podemos reutilizar implementações sem precisar criar uma classe específica para cada tipo de dado.

```java
List<String> names = new ArrayList<>();

names.add("Ana");
names.add("Carlos");

String name = names.get(0);
```

Nesse exemplo, `String` é o tipo definido para os elementos da lista.

Isso garante que a lista aceite apenas objetos do tipo `String` e evita conversões explícitas ao recuperar os elementos.

## O que são Generics?

Generics permitem parametrizar tipos, utilizando parâmetros de tipo que são definidos durante a declaração ou utilização de uma classe, interface ou método.

Em vez de criar uma implementação específica para cada tipo:

```java
class StringBox {
    private String value;
}

class IntegerBox {
    private Integer value;
}
```

Podemos criar uma única implementação genérica:

```java
class Box<T> {
    private T value;

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}
```

Utilização:

```java
Box<String> stringBox = new Box<>();
stringBox.setValue("Java");

Box<Integer> integerBox = new Box<>();
integerBox.setValue(100);
```

O parâmetro `T` representa o tipo que será definido durante a instanciação.

## Por que utilizar Generics?

Os principais benefícios são:

| Benefício | Descrição |
|---|---|
| Type Safety | Garante compatibilidade de tipos em tempo de compilação. |
| Reutilização | Permite utilizar a mesma implementação com diferentes tipos. |
| Menos Casts | Evita conversões explícitas ao recuperar objetos. |
| Legibilidade | Deixa explícito quais tipos uma estrutura aceita e retorna. |
| Manutenibilidade | Reduz erros relacionados à utilização incorreta de tipos. |

### Sem Generics

```java
List list = new ArrayList();

list.add("Java");
list.add(100);

String value = (String) list.get(0);
```

Nesse caso, a lista aceita qualquer tipo de objeto. Um cast incorreto pode gerar `ClassCastException` em tempo de execução.

### Com Generics

```java
List<String> list = new ArrayList<>();

list.add("Java");

// Erro de compilação:
list.add(100);

String value = list.get(0);
```

O compilador impede a inserção de tipos incompatíveis.

---

## Classes Genéricas

Uma classe genérica utiliza um ou mais parâmetros de tipo em sua declaração.

### Exemplo básico

```java
public class Repository<T> {

    private T entity;

    public void save(T entity) {
        this.entity = entity;
    }

    public T find() {
        return entity;
    }
}
```

Utilização:

```java
Repository<String> repository = new Repository<>();

repository.save("Java");

String result = repository.find();
```

Outro exemplo:

```java
Repository<Integer> repository = new Repository<>();

repository.save(100);

Integer result = repository.find();
```

A implementação é reutilizada, mas o tipo é definido conforme a necessidade.

### Diamond Operator

O operador diamante (`<>`) permite que o compilador infira o tipo genérico a partir do contexto.

```java
List<String> names = new ArrayList<>();
```

É equivalente a:

```java
List<String> names = new ArrayList<String>();
```

O operador reduz a repetição de informações.

---

## Interfaces Genéricas

Interfaces também podem receber parâmetros de tipo.

```java
public interface Repository<T> {

    void save(T entity);

    T findById(Long id);

    void delete(T entity);
}
```

Uma implementação pode definir o tipo:

```java
public class UserRepository implements Repository<User> {

    @Override
    public void save(User user) {
        // Implementação
    }

    @Override
    public User findById(Long id) {
        // Implementação
        return null;
    }

    @Override
    public void delete(User user) {
        // Implementação
    }
}
```

Nesse caso, o parâmetro `T` passa a representar `User` na implementação.

Isso é bastante utilizado em arquiteturas que possuem contratos genéricos para repositórios, serviços e estruturas de dados.

---

## Métodos Genéricos

Um método genérico define seu próprio parâmetro de tipo, independentemente de a classe ser genérica.

A declaração do parâmetro de tipo acontece antes do tipo de retorno.

### Exemplo básico

```java
public class Utils {

    public static <T> void print(T value) {
        System.out.println(value);
    }
}
```

Utilização:

```java
Utils.print("Java");
Utils.print(100);
Utils.print(10.5);
```

O compilador infere o tipo de acordo com o argumento recebido.

### Método que retorna um tipo genérico

```java
public static <T> T getFirst(List<T> list) {
    return list.get(0);
}
```

Utilização:

```java
List<String> names = List.of("Ana", "Carlos");

String name = getFirst(names);
```

### Diferença entre classe genérica e método genérico

| Classe genérica | Método genérico |
|---|---|
| Define o tipo na classe | Define o tipo no método |
| O tipo pode ser utilizado em atributos e métodos da classe | O tipo é utilizado no escopo do método |
| Exemplo: `class Box<T>` | Exemplo: `<T> T getValue()` |

Uma classe não precisa ser genérica para possuir métodos genéricos.

---

## Múltiplos Parâmetros de Tipo

Uma classe ou método pode trabalhar com mais de um parâmetro genérico.

Por convenção, utilizamos letras maiúsculas para representar os parâmetros.

| Convenção | Significado |
|---|---|
| `T` | Type: tipo genérico |
| `E` | Element: elemento |
| `K` | Key: chave |
| `V` | Value: valor |
| `N` | Number: número |
| `R` | Return: retorno |

### Exemplo com dois parâmetros

```java
public class Pair<K, V> {

    private K key;
    private V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}
```

Utilização:

```java
Pair<String, Integer> pair = new Pair<>("idade", 25);

String key = pair.getKey();
Integer value = pair.getValue();
```

### Exemplo com três parâmetros

```java
public class Triple<T, U, V> {

    private T first;
    private U second;
    private V third;
}
```

---

## Bounded Types

Bounded Types permitem restringir quais tipos podem ser utilizados como argumentos genéricos.

Isso é útil quando precisamos garantir que determinado tipo possua características específicas.

### Upper Bound

Utiliza `extends` para restringir o parâmetro genérico a um tipo ou seus subtipos.

```java
public class Calculator<T extends Number> {

    public double sum(T first, T second) {
        return first.doubleValue() + second.doubleValue();
    }
}
```

Utilização:

```java
Calculator<Integer> integerCalculator = new Calculator<>();

double result = integerCalculator.sum(10, 20);
```

Também aceita:

```java
Calculator<Double> doubleCalculator = new Calculator<>();
Calculator<Long> longCalculator = new Calculator<>();
```

Mas não aceita:

```java
// Erro de compilação:
Calculator<String> calculator = new Calculator<>();
```

Isso acontece porque `String` não herda de `Number`.

### Multiple Bounds

Um parâmetro pode possuir múltiplos limites.

```java
public class Processor<T extends Number & Comparable<T>> {

    public int compare(T first, T second) {
        return first.compareTo(second);
    }
}
```

Nesse caso, `T` precisa:

- Ser um subtipo de `Number`.
- Implementar `Comparable<T>`.

**Importante:** quando existem múltiplos limites, a classe deve aparecer primeiro, seguida pelas interfaces.

---

## Wildcards

Wildcards são representados pelo caractere `?` e permitem trabalhar com tipos genéricos desconhecidos.

São especialmente úteis quando queremos receber Collections de diferentes tipos.

### Unbounded Wildcard (?)

Representa qualquer tipo.

```java
public static void printList(List<?> list) {
    list.forEach(System.out::println);
}
```

Utilização:

```java
List<String> names = List.of("Ana", "Carlos");
List<Integer> numbers = List.of(1, 2, 3);

printList(names);
printList(numbers);
```

Como o tipo é desconhecido, não podemos adicionar elementos arbitrários à lista.

```java
List<?> list = new ArrayList<String>();

// Erro de compilação:
list.add("Java");
```

A exceção é `null`, pois ele pode representar qualquer tipo de referência.

### Upper Bounded Wildcard (? extends T)

Aceita um tipo `T` ou qualquer subtipo de `T`.

```java
public static double sum(List<? extends Number> numbers) {
    return numbers.stream()
        .mapToDouble(Number::doubleValue)
        .sum();
}
```

Utilização:

```java
List<Integer> integers = List.of(1, 2, 3);
List<Double> doubles = List.of(1.5, 2.5);

sum(integers);
sum(doubles);
```

Podemos ler os elementos como `Number`, mas não adicionar um `Integer`, `Double` ou outro subtipo arbitrário, pois não sabemos o tipo exato da lista.

### Lower Bounded Wildcard (? super T)

Aceita o tipo `T` ou qualquer supertipo de `T`.

```java
public static void addNumbers(List<? super Integer> numbers) {
    numbers.add(10);
    numbers.add(20);
    numbers.add(30);
}
```

Utilização:

```java
List<Integer> integers = new ArrayList<>();
List<Number> numbers = new ArrayList<>();
List<Object> objects = new ArrayList<>();

addNumbers(integers);
addNumbers(numbers);
addNumbers(objects);
```

Podemos adicionar valores do tipo `Integer`, mas ao recuperar elementos, o tipo seguro conhecido é `Object`.

### Comparação dos Wildcards

| Wildcard | Aceita | Leitura | Escrita |
|---|---|---|---|
| `<?>` | Qualquer tipo | `Object` | Apenas `null` |
| `<? extends T>` | T e subtipos | Como `T` | Apenas `null` |
| `<? super T>` | T e supertipos | Como `Object` | Valores de T e seus subtipos |

---

## Regra PECS

PECS significa:

**Producer Extends, Consumer Super.**

É uma regra utilizada para decidir qual wildcard utilizar em parâmetros genéricos.

- **Producer Extends:** se a estrutura fornece elementos para o processamento, utilize `extends`.
- **Consumer Super:** se a estrutura recebe elementos do processamento, utilize `super`.

### Exemplo

```java
public static <T> void copy(
    List<? extends T> source,
    List<? super T> destination
) {
    for (T element : source) {
        destination.add(element);
    }
}
```

Utilização:

```java
List<Integer> source = List.of(1, 2, 3);

List<Number> destination = new ArrayList<>();

copy(source, destination);
```

Nesse exemplo:

- `source` é uma produtora de elementos: `? extends T`.
- `destination` é uma consumidora de elementos: `? super T`.

Essa regra é especialmente importante ao desenvolver métodos reutilizáveis que recebem Collections.

---

## Type Erasure

O Java utiliza um mecanismo chamado **Type Erasure** para implementar Generics.

Durante a compilação, as informações de tipos genéricos são removidas ou substituídas pelos seus limites, quando aplicável.

Isso permite manter compatibilidade com código Java anterior à introdução dos Generics.

### Exemplo

Código:

```java
List<String> names = new ArrayList<>();

names.add("Java");

String name = names.get(0);
```

De maneira simplificada, após o Type Erasure, o processamento se aproxima de:

```java
List names = new ArrayList();

names.add("Java");

String name = (String) names.get(0);
```

O compilador insere as conversões necessárias para preservar a segurança de tipos.

### Consequências do Type Erasure

- Não é possível verificar diretamente o tipo genérico em runtime.
- Não é possível criar arrays de tipos parametrizados.
- Não é possível utilizar tipos primitivos diretamente como argumentos genéricos.
- Não é possível instanciar diretamente um parâmetro genérico com `new T()`.

---

## Generics e Collections

A API de Collections utiliza Generics extensivamente.

Exemplos:

```java
List<String> names = new ArrayList<>();

Set<Integer> numbers = new HashSet<>();

Map<String, Integer> ages = new HashMap<>();

Queue<Double> values = new LinkedList<>();
```

Sem Generics, seria necessário realizar casts e lidar com a possibilidade de tipos incompatíveis.

### Exemplo com Map

```java
Map<String, List<Integer>> grades = new HashMap<>();

grades.put("Ana", List.of(10, 9, 8));
grades.put("Carlos", List.of(7, 8, 9));

List<Integer> anaGrades = grades.get("Ana");
```

Observe como podemos combinar diferentes estruturas genéricas.

---

## Limitações dos Generics

Existem algumas restrições importantes.

### 1. Tipos primitivos não são permitidos

Não podemos utilizar tipos primitivos diretamente como parâmetros genéricos.

```java
// Inválido:
List<int> numbers;
```

Devemos utilizar os Wrappers:

```java
List<Integer> numbers;
List<Double> values;
List<Boolean> flags;
```

### 2. Não é possível instanciar T diretamente

```java
class Box<T> {

    // Inválido:
    // T value = new T();
}
```

Isso acontece devido ao Type Erasure.

### 3. Não é possível criar arrays genéricos diretamente

```java
// Inválido:
T[] values = new T[10];
```

### 4. Tipos parametrizados não são covariantes

Mesmo que `Integer` seja subtipo de `Number`, `List<Integer>` não é subtipo de `List<Number>`.

```java
List<Integer> integers = new ArrayList<>();

// Erro de compilação:
List<Number> numbers = integers;
```

Isso evita situações em que seria possível inserir um `Double` em uma lista originalmente destinada a armazenar apenas `Integer`.

### 5. Não é possível utilizar instanceof com tipos parametrizados específicos

```java
// Inválido:
if (list instanceof List<String>) {
}
```

É possível verificar o tipo genérico sem especificá-lo:

```java
if (list instanceof List<?>) {
}
```

---

## Boas Práticas

1. Utilize Generics sempre que trabalhar com estruturas que armazenam objetos de tipos específicos.
2. Prefira tipos parametrizados em vez de Collections raw.
3. Utilize nomes convencionais como `T`, `E`, `K` e `V`.
4. Utilize Bounded Types quando precisar restringir os tipos aceitos.
5. Utilize Wildcards quando o tipo exato não for importante para o processamento.
6. Aplique PECS para definir corretamente os limites de leitura e escrita.
7. Evite casts desnecessários.
8. Prefira métodos genéricos quando a generalização for necessária apenas em uma operação.
9. Evite utilizar Generics excessivamente quando isso prejudicar a legibilidade.
10. Evite raw types, pois eles eliminam parte da segurança oferecida pelo compilador.

---

## Resumo

| Conceito | Exemplo | Finalidade |
|---|---|---|
| Classe genérica | `class Box<T>` | Parametrizar uma classe |
| Interface genérica | `interface Repository<T>` | Parametrizar contratos |
| Método genérico | `<T> T getValue()` | Criar métodos reutilizáveis |
| Múltiplos parâmetros | `Pair<K, V>` | Trabalhar com diferentes tipos |
| Upper Bound | `T extends Number` | Restringir a tipos e subtipos |
| Unbounded Wildcard | `<?>` | Aceitar qualquer tipo |
| Upper Bounded Wildcard | `<? extends T>` | Receber produtores de T |
| Lower Bounded Wildcard | `<? super T>` | Receber consumidores de T |
| PECS | Producer Extends, Consumer Super | Orientar o uso de Wildcards |
| Type Erasure | Remoção de informações genéricas | Implementação dos Generics |



## Referências

- [Documentação oficial — Generics](https://docs.oracle.com/javase/tutorial/java/generics/)
- [Documentação oficial — Java Language Specification: Types](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html)
- [Documentação oficial — Type Erasure](https://docs.oracle.com/javase/tutorial/java/generics/erasure.html)
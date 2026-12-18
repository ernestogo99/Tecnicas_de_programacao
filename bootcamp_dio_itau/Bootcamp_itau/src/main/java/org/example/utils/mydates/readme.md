# Java Date e Calendar

## Índice

1. [Introdução](#introdução)
2. [Classe Date](#classe-date)
3. [Instanciando Date](#instanciando-date)
4. [Principais métodos da classe Date](#principais-métodos-da-classe-date)
5. [Classe Calendar](#classe-calendar)
6. [Instanciando Calendar](#instanciando-calendar)
7. [Acessando campos do Calendar](#acessando-campos-do-calendar)
8. [Modificando datas com Calendar](#modificando-datas-com-calendar)
9. [add() vs roll()](#add-vs-roll)
10. [Comparando datas](#comparando-datas)
11. [Convertendo Date e Calendar](#convertendo-date-e-calendar)
12. [Formatando datas](#formatando-datas)
13. [TimeZone](#timezone)
14. [Date vs Calendar](#date-vs-calendar)
15. [Limitações](#limitações)
16. [Boas práticas](#boas-práticas)
17. [Exemplo prático](#exemplo-prático)
18. [Resumo](#resumo)

---

## Introdução

O Java disponibiliza classes para trabalhar com datas e horários. Entre as classes tradicionais, destacam-se `Date` e `Calendar`, ambas pertencentes ao pacote `java.util`.

- `Date`: representa um instante no tempo.
- `Calendar`: permite manipular e interpretar um instante no tempo por meio de campos como ano, mês, dia, hora e minuto.

Essas classes foram bastante utilizadas antes da introdução da API `java.time`, no Java 8.

```java
import java.util.Date;
import java.util.Calendar;
```

---

## Classe Date

A classe `Date` representa um instante no tempo, armazenado internamente como uma quantidade de milissegundos desde o Epoch.

<text color="success" weight="medium">Epoch:</text> 1º de janeiro de 1970, às 00:00:00 UTC.

Por exemplo, um valor de `1000` milissegundos representa um segundo após o Epoch.

```java
Date date = new Date();

System.out.println(date);
```

Ao instanciar `Date` dessa maneira, o objeto representa o instante atual.

### Como Date funciona?

Internamente, a classe trabalha com uma representação numérica de tempo baseada em milissegundos.

```java
Date date = new Date();

long milliseconds = date.getTime();

System.out.println(milliseconds);
```

O método `getTime()` retorna a quantidade de milissegundos desde o Epoch.

Isso permite representar instantes no tempo por meio de um valor numérico.

---

## Instanciando Date

### 1. Data e horário atual

```java
Date date = new Date();

System.out.println(date);
```

O construtor sem argumentos cria um objeto que representa o instante atual.

### 2. Utilizando milissegundos

```java
Date date = new Date(1000);

System.out.println(date);
```

Nesse caso, o objeto representa um instante de um segundo após o Epoch.

```java
Date date = new Date(0);

System.out.println(date);
```

Representa o Epoch, ou seja, 1º de janeiro de 1970, às 00:00:00 UTC.

### 3. Utilizando timestamps

Um timestamp representa um instante no tempo por meio de uma referência numérica.

```java
long timestamp = System.currentTimeMillis();

Date date = new Date(timestamp);
```

O método `System.currentTimeMillis()` retorna a quantidade de milissegundos desde o Epoch.

---

## Principais métodos da classe Date

| Método | Descrição |
|---|---|
| `getTime()` | Retorna o instante em milissegundos desde o Epoch. |
| `setTime(long time)` | Modifica o instante representado pelo objeto. |
| `before(Date date)` | Verifica se o instante é anterior a outra data. |
| `after(Date date)` | Verifica se o instante é posterior a outra data. |
| `compareTo(Date date)` | Compara dois instantes. |
| `equals(Object obj)` | Verifica se dois objetos representam o mesmo instante. |

### getTime()

Retorna o timestamp do objeto.

```java
Date date = new Date();

long timestamp = date.getTime();
```

### setTime()

Modifica o instante representado pelo objeto.

```java
Date date = new Date();

date.setTime(0);
```

Após essa operação, `date` passa a representar o Epoch.

### before()

Verifica se uma data é anterior a outra.

```java
Date first = new Date(1000);
Date second = new Date(2000);

boolean result = first.before(second);

// true
```

### after()

Verifica se uma data é posterior a outra.

```java
Date first = new Date(1000);
Date second = new Date(2000);

boolean result = second.after(first);

// true
```

### compareTo()

Compara dois instantes.

```java
Date first = new Date(1000);
Date second = new Date(2000);

int result = first.compareTo(second);
```

Retornos:

| Retorno | Significado |
|---|---|
| Negativo | A data atual do objeto é anterior à data comparada. |
| Zero | Os instantes são iguais. |
| Positivo | A data atual do objeto é posterior à data comparada. |

---

## Classe Calendar

A classe `Calendar` permite manipular datas e horários por meio de campos como:

- Ano.
- Mês.
- Dia.
- Hora.
- Minuto.
- Segundo.
- Milissegundo.

Diferentemente de `Date`, que representa principalmente um instante no tempo, `Calendar` permite manipular esse instante utilizando campos de calendário.

A classe `Calendar` é abstrata, portanto não pode ser instanciada diretamente com `new Calendar()`.

Para obter uma instância, utilizamos `Calendar.getInstance()`.

```java
Calendar calendar = Calendar.getInstance();
```

O método `getInstance()` retorna uma instância de Calendar configurada de acordo com o calendário, localização e fuso horário utilizados pelo ambiente, geralmente um `GregorianCalendar`.

---

## Instanciando Calendar

### 1. Data e horário atual

```java
Calendar calendar = Calendar.getInstance();

System.out.println(calendar.getTime());
```

O método `getTime()` retorna um objeto `Date` correspondente ao instante representado pelo Calendar.

### 2. Definindo uma data

Podemos definir os campos de uma data utilizando o método `set()`.

```java
Calendar calendar = Calendar.getInstance();

calendar.set(Calendar.YEAR, 2025);
calendar.set(Calendar.MONTH, Calendar.JANUARY);
calendar.set(Calendar.DAY_OF_MONTH, 15);
```

Nesse exemplo, definimos a data para 15 de janeiro de 2025.

### 3. Definindo data e horário

```java
Calendar calendar = Calendar.getInstance();

calendar.set(
    2025,
    Calendar.JANUARY,
    15,
    14,
    30,
    0
);
```

Os parâmetros representam:

| Parâmetro | Valor |
|---|---|
| Ano | 2025 |
| Mês | Janeiro |
| Dia | 15 |
| Hora | 14 |
| Minuto | 30 |
| Segundo | 0 |

---

## Acessando campos do Calendar

O método `get()` permite recuperar os valores dos campos de uma data.

```java
Calendar calendar = Calendar.getInstance();

int year = calendar.get(Calendar.YEAR);
int month = calendar.get(Calendar.MONTH);
int day = calendar.get(Calendar.DAY_OF_MONTH);

System.out.println(year);
System.out.println(month);
System.out.println(day);
```

### Principais constantes

| Constante | Descrição |
|---|---|
| `Calendar.YEAR` | Ano |
| `Calendar.MONTH` | Mês |
| `Calendar.DAY_OF_MONTH` | Dia do mês |
| `Calendar.DAY_OF_WEEK` | Dia da semana |
| `Calendar.DAY_OF_YEAR` | Dia do ano |
| `Calendar.HOUR` | Hora no formato de 12 horas |
| `Calendar.HOUR_OF_DAY` | Hora no formato de 24 horas |
| `Calendar.MINUTE` | Minuto |
| `Calendar.SECOND` | Segundo |
| `Calendar.MILLISECOND` | Milissegundo |
| `Calendar.AM_PM` | Indicador AM ou PM |
| `Calendar.WEEK_OF_YEAR` | Semana do ano |

### Atenção ao MONTH

Uma das particularidades mais importantes do `Calendar` é que os meses começam em zero.

| Mês | Valor |
|---|---|
| Janeiro | 0 |
| Fevereiro | 1 |
| Março | 2 |
| Abril | 3 |
| Maio | 4 |
| Junho | 5 |
| Julho | 6 |
| Agosto | 7 |
| Setembro | 8 |
| Outubro | 9 |
| Novembro | 10 |
| Dezembro | 11 |

Por exemplo:

```java
Calendar calendar = Calendar.getInstance();

calendar.set(Calendar.MONTH, Calendar.JANUARY);
```

Utilizar `Calendar.JANUARY` evita confusão com os valores numéricos dos meses.

### DAY_OF_MONTH vs DAY_OF_WEEK

Essas constantes representam conceitos diferentes.

| Constante | Descrição |
|---|---|
| `DAY_OF_MONTH` | Dia do mês, de 1 até o último dia do mês. |
| `DAY_OF_WEEK` | Dia da semana, com valores definidos pelas constantes do Calendar. |

Exemplo:

```java
Calendar calendar = Calendar.getInstance();

int dayOfMonth = calendar.get(Calendar.DAY_OF_MONTH);
int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
```

O valor de `DAY_OF_WEEK` segue as constantes:

| Dia | Valor |
|---|---|
| Domingo | 1 |
| Segunda-feira | 2 |
| Terça-feira | 3 |
| Quarta-feira | 4 |
| Quinta-feira | 5 |
| Sexta-feira | 6 |
| Sábado | 7 |

---

## Modificando datas com Calendar

O método `set()` permite definir campos específicos de uma data.

### set()

```java
Calendar calendar = Calendar.getInstance();

calendar.set(Calendar.YEAR, 2025);
calendar.set(Calendar.MONTH, Calendar.JUNE);
calendar.set(Calendar.DAY_OF_MONTH, 10);
```

Podemos também utilizar uma única chamada:

```java
calendar.set(2025, Calendar.JUNE, 10);
```

### Alterando o horário

```java
calendar.set(Calendar.HOUR_OF_DAY, 15);
calendar.set(Calendar.MINUTE, 45);
calendar.set(Calendar.SECOND, 30);
```

### Alterando múltiplos campos

```java
calendar.set(
    2025,
    Calendar.JUNE,
    10,
    15,
    45,
    30
);
```

---

## add() vs roll()

Os métodos `add()` e `roll()` permitem modificar campos de uma data.

### add()

O método `add()` modifica um campo e ajusta os demais campos quando necessário.

```java
Calendar calendar = Calendar.getInstance();

calendar.set(2025, Calendar.JANUARY, 31);

calendar.add(Calendar.MONTH, 1);

System.out.println(calendar.getTime());
```

Ao adicionar um mês, o Calendar ajustará a data de acordo com as regras do calendário. Nesse exemplo, a data resultante será ajustada para fevereiro, respeitando a quantidade de dias do mês.

Outros exemplos:

```java
calendar.add(Calendar.DAY_OF_MONTH, 10);

calendar.add(Calendar.YEAR, 1);

calendar.add(Calendar.HOUR_OF_DAY, 2);
```

Podemos utilizar valores negativos para subtrair.

```java
calendar.add(Calendar.DAY_OF_MONTH, -5);
```

### roll()

O método `roll()` modifica um campo sem alterar os campos maiores relacionados.

```java
Calendar calendar = Calendar.getInstance();

calendar.set(2025, Calendar.JANUARY, 31);

calendar.roll(Calendar.MONTH, 1);
```

Ao utilizar `roll()` para avançar o mês, o ano não é incrementado automaticamente quando a alteração do campo ultrapassa seu limite.

### Diferença

| `add()` | `roll()` |
|---|---|
| Modifica o campo e ajusta campos maiores quando necessário. | Modifica o campo sem ajustar os campos maiores. |
| Considera a progressão normal do calendário. | Mantém os campos maiores, quando aplicável. |
| Pode alterar ano, mês, dia etc. como consequência da operação. | Não propaga a alteração para campos maiores. |

---

## Comparando datas

Podemos comparar datas utilizando os métodos da classe `Date` ou os métodos de `Calendar`.

### Utilizando Date

```java
Date first = new Date(1000);
Date second = new Date(2000);

System.out.println(first.before(second)); // true
System.out.println(first.after(second));  // false
System.out.println(first.compareTo(second)); // negativo
```

### Utilizando Calendar

O `Calendar` também implementa `Comparable<Calendar>`.

```java
Calendar first = Calendar.getInstance();
Calendar second = Calendar.getInstance();

first.set(2025, Calendar.JANUARY, 10);
second.set(2025, Calendar.JANUARY, 20);

int result = first.compareTo(second);
```

Também podemos utilizar:

```java
boolean result = first.before(second);
```

E:

```java
boolean result = first.after(second);
```

---

## Convertendo Date e Calendar

As duas classes podem ser utilizadas em conjunto.

### Calendar para Date

Utilizamos `getTime()`.

```java
Calendar calendar = Calendar.getInstance();

Date date = calendar.getTime();
```

### Date para Calendar

Utilizamos `setTime()`.

```java
Date date = new Date();

Calendar calendar = Calendar.getInstance();

calendar.setTime(date);
```

### Conversão utilizando timestamp

```java
Date date = new Date();

Calendar calendar = Calendar.getInstance();

calendar.setTimeInMillis(date.getTime());
```

O método `setTimeInMillis()` define o instante representado pelo Calendar a partir de milissegundos.

---

## Formatando datas

As classes `Date` e `Calendar` não são responsáveis diretamente por definir como uma data será exibida.

Na API tradicional, podemos utilizar `SimpleDateFormat` para formatar e interpretar datas.

### SimpleDateFormat

```java
Date date = new Date();

SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

String formattedDate = formatter.format(date);

System.out.println(formattedDate);
```

Resultado:

```text
29/11/2026
```

<caption>Exemplo ilustrativo: o resultado depende da data em que o código é executado.</caption>

### Principais padrões

| Padrão | Significado | Exemplo |
|---|---|---|
| `dd` | Dia | 29 |
| `MM` | Mês | 11 |
| `yyyy` | Ano | 2026 |
| `HH` | Hora 24h | 14 |
| `hh` | Hora 12h | 02 |
| `mm` | Minuto | 30 |
| `ss` | Segundo | 45 |
| `SSS` | Milissegundo | 123 |
| `EEE` | Dia da semana abreviado | Sun |
| `MMMM` | Nome completo do mês | November |

### Formatação completa

```java
Date date = new Date();

SimpleDateFormat formatter = new SimpleDateFormat(
    "dd/MM/yyyy HH:mm:ss"
);

String formattedDate = formatter.format(date);

System.out.println(formattedDate);
```

### Formatando em português

Podemos utilizar `Locale` para definir o idioma da formatação.

```java
Date date = new Date();

SimpleDateFormat formatter = new SimpleDateFormat(
    "dd 'de' MMMM 'de' yyyy",
    new Locale("pt", "BR")
);

System.out.println(formatter.format(date));
```

Exemplo de resultado:

```text
29 de novembro de 2026
```

### Parse

O método `parse()` permite converter uma String em um objeto Date.

```java
String dateString = "29/11/2026";

SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");

Date date = formatter.parse(dateString);
```

O método `parse()` pode lançar `ParseException`, portanto é necessário tratar ou declarar a exceção.

```java
try {
    Date date = formatter.parse(dateString);
} catch (ParseException e) {
    System.out.println("Formato de data inválido");
}
```

### Atenção ao SimpleDateFormat

`SimpleDateFormat` não é thread-safe.

Isso significa que compartilhar a mesma instância entre múltiplas threads sem sincronização pode gerar problemas.

Em aplicações concorrentes, evite compartilhar uma instância mutável de `SimpleDateFormat` sem mecanismos de proteção.

---

## TimeZone

O fuso horário influencia a interpretação e a apresentação de datas e horários.

Um mesmo instante no tempo pode ser representado por horários diferentes dependendo do fuso.

### Utilizando Calendar

```java
Calendar calendar = Calendar.getInstance();

calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
```

### Utilizando TimeZone

```java
TimeZone timeZone = TimeZone.getTimeZone("America/Fortaleza");

Calendar calendar = Calendar.getInstance(timeZone);
```

### Exemplo com SimpleDateFormat

```java
Date date = new Date();

SimpleDateFormat formatter = new SimpleDateFormat(
    "dd/MM/yyyy HH:mm:ss"
);

formatter.setTimeZone(
    TimeZone.getTimeZone("America/Fortaleza")
);

System.out.println(formatter.format(date));
```

### UTC vs horário local

| UTC | Horário local |
|---|---|
| Referência global de tempo. | Depende do fuso horário. |
| Não depende de um país específico. | Pode sofrer alterações de regras regionais. |
| Utilizado em sistemas distribuídos. | Utilizado para apresentação ao usuário. |

---

## Date vs Calendar

| Característica | Date | Calendar |
|---|---|---|
| Pacote | `java.util` | `java.util` |
| Representação | Instante no tempo | Instante e campos de calendário |
| Manipulação de campos | Limitada | Permite manipular campos |
| Ano, mês, dia | Não possui acesso moderno e intuitivo a esses campos | Acessa por constantes |
| Alteração de data | `setTime()` altera o instante | `set()` e `add()` manipulam campos |
| Comparação | `before()`, `after()`, `compareTo()` | `before()`, `after()`, `compareTo()` |
| Mutabilidade | Mutável | Mutável |
| Uso atual | Sistemas legados e interoperabilidade | Sistemas legados e interoperabilidade |

---

## Limitações

As classes `Date` e `Calendar` possuem algumas limitações que motivaram a introdução de uma API moderna de datas e horários.

### 1. Date é mutável

O objeto pode ter seu instante alterado após a criação.

```java
Date date = new Date();

date.setTime(0);
```

Isso pode gerar problemas quando objetos Date são compartilhados entre diferentes partes de uma aplicação.

### 2. Calendar é complexo

A manipulação de campos exige atenção a constantes, regras de calendário, fusos e particularidades como o mês iniciado em zero.

```java
calendar.set(Calendar.MONTH, 0); // Janeiro
```

### 3. SimpleDateFormat não é thread-safe

O compartilhamento de instâncias entre threads pode gerar problemas de concorrência.

### 4. Date não representa diretamente uma data civil

`Date` representa um instante, não uma data civil como "29 de novembro de 2026" sem horário ou fuso.

### 5. API moderna

O Java 8 introduziu o pacote `java.time`, que oferece classes mais claras, especializadas e, em muitos casos, imutáveis.

| Classe | Finalidade |
|---|---|
| `LocalDate` | Data sem horário e sem fuso. |
| `LocalTime` | Horário sem data e sem fuso. |
| `LocalDateTime` | Data e horário sem fuso. |
| `Instant` | Instante na linha do tempo. |
| `ZonedDateTime` | Data e horário com fuso. |
| `DateTimeFormatter` | Formatação e interpretação de datas. |

Exemplo com `LocalDate`:

```java
LocalDate date = LocalDate.now();

System.out.println(date);
```

Exemplo com `LocalDateTime`:

```java
LocalDateTime dateTime = LocalDateTime.now();

System.out.println(dateTime);
```

Exemplo com `DateTimeFormatter`:

```java
LocalDate date = LocalDate.now();

DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
    "dd/MM/yyyy"
);

String formattedDate = date.format(formatter);
```

<text color="success" weight="medium">Recomendação:</text> para novos projetos, prefira a API `java.time` em vez de `Date`, `Calendar` e `SimpleDateFormat`.

---

## Boas práticas

1. Evite utilizar os métodos antigos de `Date` para manipular campos, pois muitos foram depreciados.
2. Utilize `Calendar` quando precisar manipular campos de datas em sistemas legados.
3. Prefira `Calendar.getInstance()` em vez de instanciar implementações diretamente quando não houver necessidade específica.
4. Tenha cuidado com os meses iniciados em zero no `Calendar`.
5. Utilize `Calendar.HOUR_OF_DAY` para trabalhar com horas no formato de 24 horas.
6. Tenha cuidado ao compartilhar instâncias mutáveis entre threads.
7. Utilize `SimpleDateFormat` com atenção à concorrência.
8. Considere os fusos horários quando trabalhar com datas e horários.
9. Prefira `java.time` para novos projetos.
10. Utilize UTC para armazenar ou representar instantes de maneira consistente quando isso for adequado ao contexto da aplicação.

---

## Exemplo prático

Considere uma aplicação que precisa definir a data atual, adicionar cinco dias, converter para Date e formatar o resultado.

```java
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Calendar calendar = Calendar.getInstance();

        // Data atual
        System.out.println(calendar.getTime());

        // Adicionando cinco dias
        calendar.add(Calendar.DAY_OF_MONTH, 5);

        // Convertendo para Date
        Date date = calendar.getTime();

        // Formatando
        SimpleDateFormat formatter =
            new SimpleDateFormat("dd/MM/yyyy");

        String formattedDate = formatter.format(date);

        System.out.println("Data após cinco dias: " + formattedDate);
    }
}
```

### Fluxo do exemplo

1. `Calendar.getInstance()` cria um calendário com a data e horário atuais.
2. `add()` adiciona cinco dias ao calendário.
3. `getTime()` converte o instante representado pelo Calendar em Date.
4. `SimpleDateFormat` formata o Date para apresentação.

---

## Resumo

| Conceito | Descrição |
|---|---|
| `Date` | Representa um instante no tempo em milissegundos desde o Epoch. |
| Epoch | Referência temporal em 1º de janeiro de 1970, às 00:00:00 UTC. |
| `getTime()` | Retorna o instante em milissegundos. |
| `setTime()` | Modifica o instante representado pelo Date. |
| `Calendar` | Permite manipular campos de calendário. |
| `getInstance()` | Obtém uma instância de Calendar. |
| `get()` | Recupera o valor de um campo. |
| `set()` | Define o valor de um campo. |
| `add()` | Adiciona ou subtrai valores ajustando outros campos. |
| `roll()` | Modifica um campo sem propagar a alteração para campos maiores. |
| `SimpleDateFormat` | Formata e interpreta datas na API tradicional. |
| `TimeZone` | Define o fuso horário utilizado na interpretação e apresentação. |
| `java.time` | API moderna de datas e horários introduzida no Java 8. |

---



## Referências

- [Documentação oficial — Date](https://docs.oracle.com/javase/8/docs/api/java/util/Date.html)
- [Documentação oficial — Calendar](https://docs.oracle.com/javase/8/docs/api/java/util/Calendar.html)
- [Documentação oficial — SimpleDateFormat](https://docs.oracle.com/javase/8/docs/api/java/text/SimpleDateFormat.html)
- [Documentação oficial — TimeZone](https://docs.oracle.com/javase/8/docs/api/java/util/TimeZone.html)
- [Documentação oficial — java.time](https://docs.oracle.com/javase/8/docs/api/java/time/package-summary.html)
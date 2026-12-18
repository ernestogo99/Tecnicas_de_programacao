# API Date and Time do Java (`java.time`)

## Sumário

1. [Introdução](#1-introdução)
2. [Pacote java.time](#2-pacote-javatime)
3. [LocalDate](#3-localdate)
4. [LocalTime](#4-localtime)
5. [LocalDateTime](#5-localdatetime)
6. [OffsetTime](#6-offsettime)
7. [OffsetDateTime](#7-offsetdatetime)
8. [Comparação entre as classes](#8-comparação-entre-as-classes)
9. [Operações com datas e horários](#9-operações-com-datas-e-horários)
10. [Formatação e parsing](#10-formatação-e-parsing)
11. [Conversões entre as classes](#11-conversões-entre-as-classes)
12. [Boas práticas](#12-boas-práticas)
13. [Exemplo prático](#13-exemplo-prático)
14. [Referências](#14-referências)

---

## 1. Introdução

A partir do Java 8, foi introduzida a API `java.time`, que oferece uma maneira moderna de trabalhar com datas, horários, fusos e instantes.

Essa API foi desenvolvida para solucionar limitações das antigas classes `Date` e `Calendar`, oferecendo:

- Classes mais específicas para cada necessidade.
- Objetos imutáveis.
- Métodos mais intuitivos para manipulação de datas e horários.
- Melhor suporte a fusos horários e deslocamentos UTC.
- Maior segurança em aplicações concorrentes.

As principais classes estudadas neste README são:

| Classe | Representa |
|---|---|
| `LocalDate` | Data, sem horário ou fuso |
| `LocalTime` | Horário, sem data ou fuso |
| `LocalDateTime` | Data e horário, sem fuso |
| `OffsetTime` | Horário com deslocamento UTC |
| `OffsetDateTime` | Data e horário com deslocamento UTC |

**Importante:** todas essas classes são imutáveis. Quando utilizamos métodos como `plusDays()` ou `withHour()`, um novo objeto é retornado. O objeto original permanece inalterado.

## 2. Pacote java.time

Todas as classes estudadas pertencem ao pacote:

```java
import java.time.*;
```

Também podemos importar individualmente:

```java
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.OffsetTime;
import java.time.OffsetDateTime;
```

A API `java.time` foi introduzida no Java 8 e é a abordagem recomendada para trabalhar com datas e horários em aplicações modernas.

## 3. LocalDate

A classe `LocalDate` representa uma data sem horário e sem informação de fuso horário.

Ela armazena:

- Ano.
- Mês.
- Dia.

### 3.1. Criando objetos

```java
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        LocalDate dataAtual = LocalDate.now();

        LocalDate dataEspecifica = LocalDate.of(2026, 12, 8);

        LocalDate dataTexto = LocalDate.parse("2026-12-08");

        System.out.println(dataAtual);
        System.out.println(dataEspecifica);
        System.out.println(dataTexto);
    }
}
```

Também podemos utilizar `Month` para representar o mês:

```java
import java.time.LocalDate;
import java.time.Month;

LocalDate data = LocalDate.of(2026, Month.DECEMBER, 8);
```

### 3.2. Obtendo informações

```java
LocalDate data = LocalDate.of(2026, 12, 8);

System.out.println(data.getYear());       // 2026
System.out.println(data.getMonth());      // DECEMBER
System.out.println(data.getMonthValue()); // 12
System.out.println(data.getDayOfMonth()); // 8
System.out.println(data.getDayOfWeek());  // TUESDAY
System.out.println(data.getDayOfYear());  // 342
```

Diferentemente de `Calendar`, os meses começam em 1, não em 0.

### 3.3. Manipulando datas

```java
LocalDate data = LocalDate.of(2026, 12, 8);

LocalDate amanha = data.plusDays(1);
LocalDate ontem = data.minusDays(1);

LocalDate proximaSemana = data.plusWeeks(1);
LocalDate proximoMes = data.plusMonths(1);
LocalDate proximoAno = data.plusYears(1);

System.out.println(amanha);
System.out.println(ontem);
System.out.println(proximaSemana);
System.out.println(proximoMes);
System.out.println(proximoAno);
```

### 3.4. Alterando componentes

```java
LocalDate data = LocalDate.of(2026, 12, 8);

LocalDate novoDia = data.withDayOfMonth(15);
LocalDate novoMes = data.withMonth(6);
LocalDate novoAno = data.withYear(2030);
```

### 3.5. Comparando datas

```java
LocalDate data1 = LocalDate.of(2026, 12, 8);
LocalDate data2 = LocalDate.of(2026, 12, 10);

System.out.println(data1.isBefore(data2)); // true
System.out.println(data1.isAfter(data2));  // false
System.out.println(data1.isEqual(data2));  // false
System.out.println(data1.equals(data2));   // false
```

Podemos verificar se um ano é bissexto:

```java
LocalDate data = LocalDate.of(2024, 1, 1);

System.out.println(data.isLeapYear()); // true
```

## 4. LocalTime

A classe `LocalTime` representa um horário sem data e sem fuso horário.

Ela armazena:

- Hora.
- Minuto.
- Segundo.
- Nanosegundo.

### 4.1. Criando objetos

```java
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {

        LocalTime horarioAtual = LocalTime.now();

        LocalTime horarioEspecifico = LocalTime.of(14, 30);

        LocalTime horarioCompleto = LocalTime.of(14, 30, 45);

        LocalTime horarioTexto = LocalTime.parse("14:30:45");

        System.out.println(horarioAtual);
        System.out.println(horarioEspecifico);
        System.out.println(horarioCompleto);
        System.out.println(horarioTexto);
    }
}
```

Também podemos informar os nanossegundos:

```java
LocalTime horario = LocalTime.of(14, 30, 45, 500000000);
```

### 4.2. Obtendo informações

```java
LocalTime horario = LocalTime.of(14, 30, 45);

System.out.println(horario.getHour());   // 14
System.out.println(horario.getMinute()); // 30
System.out.println(horario.getSecond()); // 45
System.out.println(horario.getNano());   // 0
```

### 4.3. Manipulando horários

```java
LocalTime horario = LocalTime.of(14, 30);

LocalTime maisUmaHora = horario.plusHours(1);
LocalTime menosTrintaMinutos = horario.minusMinutes(30);

LocalTime maisDezSegundos = horario.plusSeconds(10);
LocalTime maisMilissegundo = horario.plusNanos(1_000_000);

System.out.println(maisUmaHora);
System.out.println(menosTrintaMinutos);
System.out.println(maisDezSegundos);
```

As operações respeitam a passagem de um dia para o outro:

```java
LocalTime horario = LocalTime.of(23, 30);

System.out.println(horario.plusHours(2)); // 01:30
```

O resultado não armazena a data seguinte, pois `LocalTime` representa somente o horário.

### 4.4. Comparando horários

```java
LocalTime horario1 = LocalTime.of(10, 30);
LocalTime horario2 = LocalTime.of(14, 30);

System.out.println(horario1.isBefore(horario2)); // true
System.out.println(horario1.isAfter(horario2));  // false
System.out.println(horario1.equals(horario2));   // false
```

## 5. LocalDateTime

A classe `LocalDateTime` combina uma data e um horário, mas não possui informação de fuso ou deslocamento UTC.

Ela armazena:

- Ano.
- Mês.
- Dia.
- Hora.
- Minuto.
- Segundo.
- Nanosegundo.

### 5.1. Criando objetos

```java
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        LocalDateTime dataHoraAtual = LocalDateTime.now();

        LocalDateTime dataHoraEspecifica =
                LocalDateTime.of(2026, 12, 8, 14, 30);

        LocalDateTime dataHoraTexto =
                LocalDateTime.parse("2026-12-08T14:30:00");

        System.out.println(dataHoraAtual);
        System.out.println(dataHoraEspecifica);
        System.out.println(dataHoraTexto);
    }
}
```

O separador `T` é utilizado no formato ISO padrão para separar a data do horário.

### 5.2. Obtendo informações

```java
LocalDateTime dataHora = LocalDateTime.of(2026, 12, 8, 14, 30, 45);

System.out.println(dataHora.getYear());        // 2026
System.out.println(dataHora.getMonthValue());  // 12
System.out.println(dataHora.getDayOfMonth());  // 8
System.out.println(dataHora.getHour());        // 14
System.out.println(dataHora.getMinute());      // 30
System.out.println(dataHora.getSecond());      // 45
```

### 5.3. Manipulando data e horário

```java
LocalDateTime dataHora = LocalDateTime.of(2026, 12, 8, 14, 30);

LocalDateTime amanha = dataHora.plusDays(1);
LocalDateTime proximaHora = dataHora.plusHours(1);
LocalDateTime proximoMes = dataHora.plusMonths(1);

LocalDateTime anterior = dataHora.minusDays(5);
```

### 5.4. Separando data e horário

Podemos extrair um `LocalDate` e um `LocalTime` de um `LocalDateTime`:

```java
LocalDateTime dataHora = LocalDateTime.of(2026, 12, 8, 14, 30);

LocalDate data = dataHora.toLocalDate();
LocalTime horario = dataHora.toLocalTime();

System.out.println(data);    // 2026-12-08
System.out.println(horario); // 14:30
```

### 5.5. Quando utilizar?

`LocalDateTime` é útil quando precisamos representar uma data e um horário, mas não precisamos associá-los a um deslocamento UTC.

Exemplos:

- Data e horário de uma reunião.
- Horário de funcionamento de uma empresa.
- Data de vencimento com horário.
- Agendamento de uma atividade em um contexto local.

**Atenção:** `LocalDateTime` não identifica sozinho um instante único no mundo. Por exemplo, `2026-12-08T14:30` não informa se esse horário corresponde a Fortaleza, São Paulo ou Lisboa.

## 6. OffsetTime

A classe `OffsetTime` representa um horário associado a um deslocamento em relação ao UTC.

Ela armazena:

- Hora.
- Minuto.
- Segundo.
- Nanosegundo.
- Deslocamento UTC (`ZoneOffset`).

Diferentemente de `LocalTime`, ela possui informação sobre o deslocamento.

### 6.1. O que é UTC Offset?

O UTC Offset representa a diferença entre o horário local e o UTC.

Exemplos:

| Deslocamento | Significado |
|---|---|
| `Z` | UTC +00:00 |
| `+01:00` | Uma hora à frente do UTC |
| `-03:00` | Três horas atrás do UTC |
| `+05:30` | Cinco horas e trinta minutos à frente |

Por exemplo, o deslocamento `-03:00` significa que o horário informado está três horas atrás do UTC.

### 6.2. Criando objetos

```java
import java.time.OffsetTime;
import java.time.ZoneOffset;

public class Main {
    public static void main(String[] args) {

        OffsetTime horarioAtual = OffsetTime.now();

        OffsetTime horarioEspecifico =
                OffsetTime.of(14, 30, 0, 0, ZoneOffset.of("-03:00"));

        OffsetTime horarioTexto =
                OffsetTime.parse("14:30:00-03:00");

        System.out.println(horarioAtual);
        System.out.println(horarioEspecifico);
        System.out.println(horarioTexto);
    }
}
```

Também podemos utilizar:

```java
OffsetTime horario = OffsetTime.of(
        14, 30, 0, 0,
        ZoneOffset.UTC
);
```

### 6.3. Obtendo informações

```java
OffsetTime horario =
        OffsetTime.parse("14:30:00-03:00");

System.out.println(horario.getHour());       // 14
System.out.println(horario.getMinute());     // 30
System.out.println(horario.getOffset());     // -03:00
System.out.println(horario.getOffset().getTotalSeconds()); // -10800
```

### 6.4. Manipulando horários

```java
OffsetTime horario =
        OffsetTime.parse("14:30:00-03:00");

OffsetTime maisUmaHora = horario.plusHours(1);

OffsetTime menosTrintaMinutos = horario.minusMinutes(30);

System.out.println(maisUmaHora);
System.out.println(menosTrintaMinutos);
```

As operações mantêm o deslocamento UTC do objeto.

### 6.5. Alterando o deslocamento

Podemos alterar o deslocamento mantendo o mesmo horário local:

```java
OffsetTime horario =
        OffsetTime.parse("14:30:00-03:00");

OffsetTime novoOffset =
        horario.withOffsetSameLocal(ZoneOffset.of("-04:00"));

System.out.println(novoOffset); // 14:30-04:00
```

Ou podemos alterar o deslocamento mantendo o mesmo horário equivalente em UTC:

```java
OffsetTime horario =
        OffsetTime.parse("14:30:00-03:00");

OffsetTime novoOffset =
        horario.withOffsetSameInstant(ZoneOffset.of("-04:00"));

System.out.println(novoOffset); // 13:30-04:00
```

**Diferença importante:**

- `withOffsetSameLocal()`: mantém o horário exibido e altera o deslocamento.
- `withOffsetSameInstant()`: mantém o mesmo instante de referência no UTC e ajusta o horário exibido.

### 6.6. Quando utilizar?

`OffsetTime` pode ser utilizado quando precisamos representar um horário com deslocamento UTC, mas não precisamos armazenar uma data.

Entretanto, em aplicações que trabalham com eventos reais, normalmente é mais útil armazenar data e horário juntos, utilizando `OffsetDateTime` ou `Instant`.

## 7. OffsetDateTime

A classe `OffsetDateTime` representa uma data e um horário associados a um deslocamento UTC.

Ela combina as informações de `LocalDateTime` com um `ZoneOffset`.

Armazena:

- Ano.
- Mês.
- Dia.
- Hora.
- Minuto.
- Segundo.
- Nanosegundo.
- Deslocamento UTC.

### 7.1. Criando objetos

```java
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class Main {
    public static void main(String[] args) {

        OffsetDateTime dataHoraAtual = OffsetDateTime.now();

        OffsetDateTime dataHoraEspecifica =
                OffsetDateTime.of(
                        2026, 12, 8,
                        14, 30, 0, 0,
                        ZoneOffset.of("-03:00")
                );

        OffsetDateTime dataHoraTexto =
                OffsetDateTime.parse("2026-12-08T14:30:00-03:00");

        System.out.println(dataHoraAtual);
        System.out.println(dataHoraEspecifica);
        System.out.println(dataHoraTexto);
    }
}
```

### 7.2. Obtendo informações

```java
OffsetDateTime dataHora =
        OffsetDateTime.parse("2026-12-08T14:30:00-03:00");

System.out.println(dataHora.getYear());       // 2026
System.out.println(dataHora.getMonthValue()); // 12
System.out.println(dataHora.getDayOfMonth()); // 8
System.out.println(dataHora.getHour());       // 14
System.out.println(dataHora.getMinute());     // 30
System.out.println(dataHora.getOffset());     // -03:00
```

### 7.3. Manipulando data e horário

```java
OffsetDateTime dataHora =
        OffsetDateTime.parse("2026-12-08T14:30:00-03:00");

OffsetDateTime amanha = dataHora.plusDays(1);

OffsetDateTime proximaHora = dataHora.plusHours(1);

OffsetDateTime proximoMes = dataHora.plusMonths(1);

OffsetDateTime anterior = dataHora.minusDays(5);
```

As operações preservam o deslocamento UTC.

### 7.4. Alterando o deslocamento

Assim como `OffsetTime`, `OffsetDateTime` permite duas operações importantes.

**Manter o horário local:**

```java
OffsetDateTime dataHora =
        OffsetDateTime.parse("2026-12-08T14:30:00-03:00");

OffsetDateTime novoOffset =
        dataHora.withOffsetSameLocal(ZoneOffset.of("-04:00"));

System.out.println(novoOffset);
// 2026-12-08T14:30-04:00
```

**Manter o mesmo instante:**

```java
OffsetDateTime dataHora =
        OffsetDateTime.parse("2026-12-08T14:30:00-03:00");

OffsetDateTime novoOffset =
        dataHora.withOffsetSameInstant(ZoneOffset.of("-04:00"));

System.out.println(novoOffset);
// 2026-12-08T13:30-04:00
```

### 7.5. Comparando OffsetDateTime

É importante entender que dois objetos podem apresentar horários diferentes e representar o mesmo instante.

```java
OffsetDateTime dataHora1 =
        OffsetDateTime.parse("2026-12-08T14:00:00-03:00");

OffsetDateTime dataHora2 =
        OffsetDateTime.parse("2026-12-08T17:00:00Z");

System.out.println(dataHora1.isEqual(dataHora2)); // true
System.out.println(dataHora1.equals(dataHora2));  // false
```

Por quê?

Os dois objetos representam o mesmo instante:

- `14:00` no deslocamento `-03:00`.
- `17:00` no deslocamento `+00:00`.

Entretanto, `equals()` considera também os componentes locais e o deslocamento. Já `isEqual()` verifica se representam o mesmo instante.

### 7.6. Quando utilizar?

`OffsetDateTime` é útil em aplicações que precisam registrar data e horário com uma referência explícita ao UTC.

Exemplos:

- Registro de operações bancárias.
- Data e horário de transações.
- Comunicação entre sistemas distribuídos.
- APIs que recebem e retornam datas com deslocamento.
- Auditoria de operações.

## 8. Comparação entre as classes

As cinco classes possuem finalidades diferentes.

| Classe | Data | Horário | Offset UTC |
|---|---|---|---|
| `LocalDate` | Sim | Não | Não |
| `LocalTime` | Não | Sim | Não |
| `LocalDateTime` | Sim | Sim | Não |
| `OffsetTime` | Não | Sim | Sim |
| `OffsetDateTime` | Sim | Sim | Sim |

### 8.1. Diferença entre Local e Offset

A principal diferença está na informação de deslocamento UTC.

**Classes Local:**

- `LocalDate`
- `LocalTime`
- `LocalDateTime`

Representam informações de data e horário sem associá-las a um deslocamento UTC.

**Classes Offset:**

- `OffsetTime`
- `OffsetDateTime`

Representam informações de horário ou data e horário acompanhadas de um deslocamento UTC.

### 8.2. Exemplos práticos

| Situação | Classe recomendada |
|---|---|
| Data de nascimento | `LocalDate` |
| Horário de funcionamento | `LocalTime` |
| Data e horário de uma reunião local | `LocalDateTime` |
| Horário acompanhado de deslocamento UTC | `OffsetTime` |
| Data e horário de uma transação com offset | `OffsetDateTime` |

**Atenção:** quando precisamos trabalhar com fusos horários reais, incluindo regras históricas e alterações de horário de verão, devemos conhecer também a classe `ZonedDateTime`. Um `ZoneOffset` representa somente um deslocamento fixo, não todas as regras de uma região geográfica.

## 9. Operações com datas e horários

As classes estudadas possuem diversos métodos em comum.

### 9.1. Adição e subtração

| Método | Finalidade |
|---|---|
| `plusDays()` | Adiciona dias |
| `minusDays()` | Subtrai dias |
| `plusWeeks()` | Adiciona semanas |
| `minusWeeks()` | Subtrai semanas |
| `plusMonths()` | Adiciona meses |
| `minusMonths()` | Subtrai meses |
| `plusYears()` | Adiciona anos |
| `minusYears()` | Subtrai anos |
| `plusHours()` | Adiciona horas |
| `minusHours()` | Subtrai horas |
| `plusMinutes()` | Adiciona minutos |
| `minusMinutes()` | Subtrai minutos |
| `plusSeconds()` | Adiciona segundos |
| `minusSeconds()` | Subtrai segundos |

A disponibilidade depende da classe: por exemplo, `LocalDate` não possui operações de horas, pois não armazena horário.

### 9.2. Alterando valores

Os métodos `with...()` permitem criar um novo objeto alterando determinado componente.

```java
LocalDate data = LocalDate.of(2026, 12, 8);

LocalDate novaData = data.withYear(2030);
```

Outros exemplos:

```java
LocalTime horario = LocalTime.of(14, 30);

LocalTime novoHorario = horario.withHour(18);
LocalTime novoMinuto = horario.withMinute(45);
```

### 9.3. Verificando igualdade e ordem

Podemos utilizar:

- `isBefore()`: verifica se é anterior.
- `isAfter()`: verifica se é posterior.
- `isEqual()`: verifica igualdade temporal.
- `equals()`: verifica igualdade dos valores dos objetos.

Exemplo:

```java
LocalDate data1 = LocalDate.of(2026, 12, 8);
LocalDate data2 = LocalDate.of(2026, 12, 10);

if (data1.isBefore(data2)) {
    System.out.println("A primeira data é anterior.");
}
```

### 9.4. Calculando períodos e durações

A API também oferece duas classes importantes:

- `Period`: trabalha com períodos de anos, meses e dias.
- `Duration`: trabalha com quantidade de tempo baseada em segundos e nanossegundos.

Exemplo com `Period`:

```java
import java.time.LocalDate;
import java.time.Period;

LocalDate inicio = LocalDate.of(2026, 1, 1);
LocalDate fim = LocalDate.of(2026, 12, 8);

Period periodo = Period.between(inicio, fim);

System.out.println(periodo.getYears());
System.out.println(periodo.getMonths());
System.out.println(periodo.getDays());
```

Exemplo com `Duration`:

```java
import java.time.Duration;
import java.time.LocalTime;

LocalTime inicio = LocalTime.of(10, 0);
LocalTime fim = LocalTime.of(12, 30);

Duration duracao = Duration.between(inicio, fim);

System.out.println(duracao.toHours());   // 2
System.out.println(duracao.toMinutes()); // 150
```

**Diferença:**

- `Period` é utilizado para representar diferenças em anos, meses e dias.
- `Duration` é utilizado para representar diferenças em tempo, como horas, minutos e segundos.

## 10. Formatação e parsing

A API `java.time` utiliza a classe `DateTimeFormatter` para formatar e interpretar datas e horários.

### 10.1. Formatando datas

```java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

LocalDate data = LocalDate.of(2026, 12, 8);

DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");

String dataFormatada = data.format(formato);

System.out.println(dataFormatada); // 08/12/2026
```

### 10.2. Formatando horários

```java
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

LocalTime horario = LocalTime.of(14, 30, 45);

DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("HH:mm:ss");

System.out.println(horario.format(formato));
// 14:30:45
```

### 10.3. Formatando data e horário

```java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

LocalDateTime dataHora =
        LocalDateTime.of(2026, 12, 8, 14, 30);

DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

System.out.println(dataHora.format(formato));
// 08/12/2026 14:30
```

### 10.4. Interpretando textos (Parsing)

Podemos converter uma String em um objeto de data ou horário.

```java
DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");

LocalDate data =
        LocalDate.parse("08/12/2026", formato);

System.out.println(data);
```

Para `OffsetDateTime`, podemos interpretar uma String que contenha o deslocamento:

```java
OffsetDateTime dataHora =
        OffsetDateTime.parse("2026-12-08T14:30:00-03:00");
```

### 10.5. Principais símbolos de formatação

| Símbolo | Significado | Exemplo |
|---|---|---|
| `dd` | Dia do mês | 08 |
| `MM` | Mês numérico | 12 |
| `MMM` | Mês abreviado | Dec |
| `MMMM` | Nome do mês | December |
| `yyyy` | Ano | 2026 |
| `HH` | Hora de 0 a 23 | 14 |
| `hh` | Hora de 1 a 12 | 02 |
| `mm` | Minutos | 30 |
| `ss` | Segundos | 45 |
| `SSS` | Milissegundos | 123 |
| `XXX` | Offset UTC | -03:00 |

**Cuidado:** `MM` representa mês, enquanto `mm` representa minuto. Da mesma forma, `HH` representa o formato de 24 horas.

## 11. Conversões entre as classes

As classes `java.time` permitem realizar conversões entre objetos relacionados.

### 11.1. LocalDateTime para LocalDate e LocalTime

```java
LocalDateTime dataHora =
        LocalDateTime.of(2026, 12, 8, 14, 30);

LocalDate data = dataHora.toLocalDate();
LocalTime horario = dataHora.toLocalTime();
```

### 11.2. LocalDate e LocalTime para LocalDateTime

```java
LocalDate data = LocalDate.of(2026, 12, 8);
LocalTime horario = LocalTime.of(14, 30);

LocalDateTime dataHora = LocalDateTime.of(data, horario);
```

### 11.3. LocalDateTime para OffsetDateTime

É necessário informar um deslocamento:

```java
LocalDateTime dataHora =
        LocalDateTime.of(2026, 12, 8, 14, 30);

OffsetDateTime dataHoraOffset =
        dataHora.atOffset(ZoneOffset.of("-03:00"));
```

### 11.4. OffsetDateTime para LocalDateTime

```java
OffsetDateTime dataHoraOffset =
        OffsetDateTime.parse("2026-12-08T14:30:00-03:00");

LocalDateTime dataHoraLocal =
        dataHoraOffset.toLocalDateTime();
```

Nesse processo, a informação do deslocamento é descartada.

### 11.5. LocalTime para OffsetTime

```java
LocalTime horario = LocalTime.of(14, 30);

OffsetTime horarioOffset =
        horario.atOffset(ZoneOffset.of("-03:00"));
```

### 11.6. OffsetTime para LocalTime

```java
OffsetTime horarioOffset =
        OffsetTime.parse("14:30:00-03:00");

LocalTime horarioLocal =
        horarioOffset.toLocalTime();
```

Nesse caso, o deslocamento UTC também é descartado.

## 12. Boas práticas

1. **Prefira `java.time`:** utilize a API moderna em vez de `Date` e `Calendar` em novos projetos.
2. **Escolha a classe adequada:** não utilize `LocalDateTime` quando precisar preservar um deslocamento UTC.
3. **Atenção aos fusos:** um offset fixo não representa todas as regras de um fuso geográfico.
4. **Aproveite a imutabilidade:** métodos de manipulação retornam novos objetos.
5. **Utilize `DateTimeFormatter`:** evite formatações manuais de datas e horários.
6. **Cuidado com conversões:** transformar `OffsetDateTime` em `LocalDateTime` descarta o offset.
7. **Prefira ISO 8601 em integrações:** formatos como `2026-12-08T14:30:00-03:00` são úteis para comunicação entre sistemas.
8. **Utilize tipos adequados no banco de dados:** considere como o banco armazena datas, horários e fusos para evitar perda de informação.

## 13. Exemplo prático

O exemplo abaixo demonstra a utilização conjunta de algumas classes para registrar uma reunião.

```java
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class Main {

    public static void main(String[] args) {

        LocalDate data = LocalDate.of(2026, 12, 8);

        LocalTime horarioInicio = LocalTime.of(14, 0);

        LocalTime horarioFim = LocalTime.of(15, 30);

        LocalDateTime reuniao =
                LocalDateTime.of(data, horarioInicio);

        OffsetDateTime reuniaoComOffset =
                reuniao.atOffset(ZoneOffset.of("-03:00"));

        System.out.println("Data: " + data);

        System.out.println("Início: " + horarioInicio);

        System.out.println("Fim: " + horarioFim);

        System.out.println("Reunião: " + reuniao);

        System.out.println("Reunião com offset: " + reuniaoComOffset);
    }
}
```

Saída aproximada:

```text
Data: 2026-12-08
Início: 14:00
Fim: 15:30
Reunião: 2026-12-08T14:00
Reunião com offset: 2026-12-08T14:00-03:00
```

Observe que cada classe possui uma responsabilidade:

- `LocalDate`: representa a data da reunião.
- `LocalTime`: representa os horários de início e término.
- `LocalDateTime`: combina data e horário.
- `OffsetDateTime`: adiciona o deslocamento UTC à data e ao horário.


## 14. Referências

- [Documentação oficial - java.time](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/package-summary.html)
- [LocalDate](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html)
- [LocalTime](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalTime.html)
- [LocalDateTime](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDateTime.html)
- [OffsetTime](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/OffsetTime.html)
- [OffsetDateTime](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/OffsetDateTime.html)
- [DateTimeFormatter](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/format/DateTimeFormatter.html)
- [Period](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/Period.html)
- [Duration](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/Duration.html)

---

**Resumo:** `LocalDate`, `LocalTime` e `LocalDateTime` trabalham com informações locais de data e horário, sem offset. Já `OffsetTime` e `OffsetDateTime` incluem um deslocamento em relação ao UTC. A escolha depende de quais informações precisam ser representadas e preservadas na aplicação.



# Mensageria, RabbitMQ e Apache Kafka

## Sumário

1. [Introdução](#1-introdução)
2. [O que é mensageria?](#2-o-que-é-mensageria)
3. [Comunicação síncrona vs assíncrona](#3-comunicação-síncrona-vs-assíncrona)
4. [Conceitos fundamentais de mensageria](#4-conceitos-fundamentais-de-mensageria)
5. [Message Broker](#5-message-broker)
6. [RabbitMQ](#6-rabbitmq)
7. [Apache Kafka](#7-apache-kafka)
8. [RabbitMQ vs Kafka](#8-rabbitmq-vs-kafka)
9. [Integração com Java e Spring Boot](#9-integração-com-java-e-spring-boot)
10. [Mensageria em arquiteturas de microsserviços](#10-mensageria-em-arquiteturas-de-microsserviços)
11. [Conceitos avançados e padrões importantes](#11-conceitos-avançados-e-padrões-importantes)
12. [Boas práticas](#12-boas-práticas)
13. [Resumo](#13-resumo)
14. [Exercícios](#14-exercícios)
15. [Referências](#15-referências)

---

## 1. Introdução

Em aplicações modernas, diferentes componentes e sistemas precisam trocar informações constantemente.

Imagine um sistema de e-commerce no qual um cliente realiza uma compra. Após a confirmação do pedido, diversas operações precisam acontecer:

- Processar o pagamento.
- Atualizar o estoque.
- Enviar um e-mail de confirmação.
- Gerar uma nota fiscal.
- Atualizar informações de entrega.

Uma implementação simples poderia fazer com que o serviço responsável pelo pedido chamasse diretamente todos os outros serviços.

Entretanto, essa abordagem cria dependências entre os componentes e pode gerar problemas de disponibilidade e desempenho.

É nesse contexto que entra a **mensageria**, permitindo que sistemas se comuniquem por meio de mensagens, frequentemente de maneira assíncrona.

Duas tecnologias bastante utilizadas para isso são:

- **RabbitMQ:** message broker tradicional, baseado em filas, exchanges e roteamento de mensagens.
- **Apache Kafka:** plataforma distribuída de streaming de eventos, baseada em tópicos e logs distribuídos.

---

## 2. O que é mensageria?

Mensageria é um modelo de comunicação no qual aplicações trocam informações por meio de mensagens.

Em vez de um serviço precisar executar diretamente uma operação em outro serviço, ele pode publicar uma mensagem para que outro componente a processe posteriormente.

### Exemplo prático

Imagine dois microsserviços:

- `PedidoService`: responsável por registrar pedidos.
- `EmailService`: responsável pelo envio de e-mails.

Sem mensageria:

```text
PedidoService
     |
     | Chamada HTTP
     v
EmailService
     |
     v
Envia e-mail
```

Com mensageria:

```text
PedidoService
     |
     | Publica mensagem
     v
Message Broker
     |
     | Entrega mensagem
     v
EmailService
     |
     v
Envia e-mail
```

O serviço de pedidos não precisa aguardar o envio do e-mail para concluir sua própria operação.

### Principais vantagens

| Vantagem | Descrição |
|---|---|
| Desacoplamento | Os serviços não precisam conhecer diretamente a implementação uns dos outros. |
| Comunicação assíncrona | O produtor pode continuar sua execução sem aguardar o consumidor. |
| Escalabilidade | É possível adicionar consumidores para processar mais mensagens. |
| Resiliência | Mensagens podem permanecer armazenadas enquanto consumidores estão indisponíveis, dependendo da configuração. |
| Distribuição de carga | O processamento pode ser dividido entre múltiplos consumidores. |
| Integração | Facilita a comunicação entre sistemas e tecnologias diferentes. |

### Quando utilizar?

- Processamento de tarefas demoradas.
- Comunicação entre microsserviços.
- Envio de notificações.
- Processamento de pagamentos.
- Atualização de estoques.
- Integração com sistemas externos.
- Processamento de eventos em tempo real.

---

## 3. Comunicação síncrona vs assíncrona

Antes de estudar RabbitMQ e Kafka, é importante compreender dois modelos de comunicação.

### 3.1 Comunicação síncrona

Na comunicação síncrona, o componente que realiza uma requisição aguarda uma resposta para continuar o fluxo.

Um exemplo comum é uma chamada HTTP utilizando uma API REST.

```text
Cliente
   |
   | HTTP Request
   v
API
   |
   | Processamento
   v
Banco de Dados
   |
   | HTTP Response
   v
Cliente
```

**Características:**

- O solicitante aguarda uma resposta.
- Existe dependência temporal entre os componentes.
- Uma indisponibilidade no serviço chamado pode afetar a operação.
- É adequada quando uma resposta imediata é necessária.

### 3.2 Comunicação assíncrona

Na comunicação assíncrona, o produtor envia uma mensagem e não precisa aguardar o processamento completo pelo consumidor.

```text
Produtor
   |
   | Publica mensagem
   v
Message Broker
   |
   | Armazena mensagem
   |
   v
Consumidor
   |
   | Processa posteriormente
   v
Resultado
```

**Características:**

- O produtor e o consumidor podem executar independentemente.
- O processamento pode acontecer posteriormente.
- Reduz o acoplamento temporal.
- É útil para tarefas demoradas e processamento distribuído.

### Comparação

| Característica | Síncrona | Assíncrona |
|---|---|---|
| Resposta imediata | Geralmente sim | Não necessariamente |
| Acoplamento temporal | Maior | Menor |
| Exemplo | HTTP/REST | RabbitMQ/Kafka |
| Processamento | Na interação da requisição | Pode ocorrer posteriormente |
| Uso comum | Consultas e operações imediatas | Eventos e tarefas em segundo plano |

**Importante:** mensageria não significa necessariamente comunicação assíncrona em todos os seus aspectos. Existem confirmações de publicação, confirmações de consumo e outros mecanismos que podem introduzir esperas no fluxo.

---

## 4. Conceitos fundamentais de mensageria

Independentemente da tecnologia utilizada, existem alguns conceitos fundamentais.

### 4.1 Message

Uma mensagem é a unidade de informação transmitida entre componentes.

Pode conter dados como:

```json
{
  "pedidoId": 123,
  "clienteId": 456,
  "valor": 250.00,
  "status": "CONFIRMADO"
}
```

Uma mensagem normalmente possui:

- **Payload:** conteúdo principal da mensagem.
- **Headers:** metadados adicionais.
- **Metadata:** informações como identificador, origem e data de criação.

### 4.2 Producer

Também chamado de produtor ou publisher.

É o componente responsável por criar e enviar mensagens.

Exemplo:

```text
PedidoService -> Publica mensagem de pedido criado
```

### 4.3 Consumer

Também chamado de consumidor ou subscriber.

É o componente responsável por receber e processar mensagens.

Exemplo:

```text
EmailService -> Consome mensagem de pedido criado
```

### 4.4 Queue

Uma fila armazena mensagens que aguardam processamento.

Em um modelo tradicional de filas, os consumidores recebem mensagens disponíveis e as processam.

```text
Producer
   |
   v
Queue
   |
   +----> Consumer 1
   |
   +----> Consumer 2
```

Dependendo da tecnologia e da configuração, múltiplos consumidores podem dividir o processamento das mensagens.

### 4.5 Topic

Um tópico representa uma categoria ou fluxo de mensagens.

É utilizado para organizar eventos por assunto.

Exemplos:

```text
pedido-criado
pagamento-aprovado
estoque-atualizado
cliente-cadastrado
```

No Kafka, os tópicos são estruturas centrais de armazenamento e distribuição de eventos.

No RabbitMQ, o conceito de tópico aparece também no tipo de exchange `topic`, que utiliza padrões de roteamento.

### 4.6 Acknowledgment (ACK)

É a confirmação de que uma mensagem foi recebida ou processada, conforme o mecanismo utilizado.

No RabbitMQ, por exemplo, o consumidor pode confirmar que processou uma mensagem.

```text
Consumer recebe mensagem
       |
       v
Processa mensagem
       |
       v
Envia ACK
       |
       v
Broker remove mensagem da fila
```

Caso o consumidor falhe antes da confirmação, a mensagem pode ser disponibilizada novamente, dependendo da configuração.

No Kafka, o consumidor controla os offsets que indicam até onde o processamento avançou. O commit de um offset não é equivalente, em todos os aspectos, ao ACK de uma fila RabbitMQ.

---

## 5. Message Broker

Um Message Broker é um intermediário responsável por receber, armazenar, rotear e entregar mensagens entre aplicações.

Ele permite que produtores e consumidores se comuniquem sem depender de conexões diretas entre si.

### Funcionamento geral

```text
+-------------+       +------------------+       +-------------+
|  Producer   | ----> |  Message Broker  | ----> |  Consumer   |
+-------------+       +------------------+       +-------------+
                            |
                            |
                     Armazenamento
                     e roteamento
```

### Responsabilidades comuns

- Receber mensagens.
- Armazenar mensagens.
- Distribuir mensagens.
- Controlar confirmações.
- Gerenciar filas ou tópicos.
- Permitir múltiplos consumidores.
- Aplicar regras de roteamento.

### Exemplos de tecnologias

| Tecnologia | Característica principal |
|---|---|
| RabbitMQ | Broker baseado em filas e roteamento. |
| Apache Kafka | Plataforma distribuída de streaming de eventos. |
| ActiveMQ | Message broker com suporte a padrões de mensageria. |
| Amazon SQS | Serviço gerenciado de filas da AWS. |
| Redis Streams | Estrutura de streaming de mensagens baseada no Redis. |

---

## 6. RabbitMQ

<https://www.rabbitmq.com/>

<https://github.com/rabbitmq/rabbitmq-server>

O RabbitMQ é um message broker que implementa protocolos de mensageria, principalmente AMQP 0-9-1.

É utilizado para receber, armazenar, rotear e distribuir mensagens entre aplicações.

Sua arquitetura é baseada principalmente em:

- Producer.
- Exchange.
- Queue.
- Binding.
- Consumer.

### 6.1 Arquitetura do RabbitMQ

```text
+----------+
| Producer |
+----------+
     |
     | Publica mensagem
     v
+----------+
| Exchange |
+----------+
     |
     | Binding / Routing Key
     v
+----------+
|  Queue   |
+----------+
     |
     | Entrega mensagem
     v
+----------+
| Consumer |
+----------+
```

### 6.2 Exchange

A Exchange é responsável por receber mensagens dos produtores e encaminhá-las para uma ou mais filas.

O produtor normalmente publica a mensagem em uma exchange, e não diretamente em uma fila.

A exchange utiliza regras de roteamento para decidir onde a mensagem será entregue.

### 6.3 Tipos de Exchange

O RabbitMQ possui diferentes tipos de exchange.

#### Direct Exchange

Encaminha mensagens de acordo com uma correspondência exata entre a routing key e a binding key.

Exemplo:

```text
Exchange: pedidos

Routing Key: pedido.criado
           |
           v
Queue: fila-pedidos
```

A fila recebe mensagens cuja routing key corresponda exatamente à chave configurada no binding.

**Quando utilizar?**

Quando é necessário direcionar mensagens para filas específicas.

#### Fanout Exchange

Encaminha a mensagem para todas as filas vinculadas à exchange, ignorando a routing key.

```text
                 Exchange Fanout
                        |
          +-------------+-------------+
          |             |             |
          v             v             v
       Queue 1       Queue 2       Queue 3
```

**Quando utilizar?**

Quando vários serviços precisam receber a mesma mensagem.

Exemplo: ao criar um pedido, enviar o evento para os serviços de e-mail, estoque e faturamento.

#### Topic Exchange

Encaminha mensagens utilizando padrões de correspondência entre routing keys e binding keys.

Exemplo:

```text
Routing Key: pedido.criado
```

Possíveis bindings:

| Binding Key | Recebe `pedido.criado`? |
|---|---|
| `pedido.criado` | Sim |
| `pedido.*` | Sim |
| `pedido.#` | Sim |
| `pagamento.*` | Não |

Caracteres especiais:

- `*`: corresponde a exatamente uma palavra.
- `#`: corresponde a zero ou mais palavras.

**Quando utilizar?**

Quando o roteamento precisa considerar categorias e padrões de eventos.

#### Headers Exchange

Realiza o roteamento utilizando valores presentes nos headers da mensagem, em vez da routing key.

Pode utilizar correspondência de todos ou de algum dos atributos configurados.

**Quando utilizar?**

Quando as regras de roteamento dependem de metadados da mensagem.

### 6.4 Queue

A Queue é responsável por armazenar as mensagens que aguardam consumo.

Uma fila pode possuir configurações como:

- Durabilidade.
- Exclusividade.
- Auto-delete.
- TTL.
- Limite de mensagens.
- Dead Letter Exchange.

Uma fila durável pode sobreviver à reinicialização do broker, mas isso não significa, isoladamente, que todas as mensagens nela estarão protegidas. A persistência das mensagens e outras configurações também precisam ser consideradas.

### 6.5 Binding

Binding é a associação entre uma exchange e uma queue.

É por meio do binding que o RabbitMQ sabe quais filas devem receber determinadas mensagens.

```text
Exchange
   |
   | Binding: pedido.criado
   v
Queue
```

### 6.6 Routing Key

É uma chave utilizada pela exchange para decidir como encaminhar uma mensagem.

Exemplo:

```text
pedido.criado
pagamento.aprovado
estoque.atualizado
```

Seu funcionamento depende do tipo de exchange utilizado.

### 6.7 ACK, NACK e Reject

O RabbitMQ possui mecanismos para controlar o resultado do processamento.

| Mecanismo | Significado |
|---|---|
| ACK | Confirma o processamento da mensagem. |
| NACK | Rejeita a mensagem e pode permitir reencaminhamento. |
| Reject | Rejeita uma mensagem individualmente. |

O comportamento de reencaminhamento depende das opções utilizadas, como `requeue`.

### 6.8 Dead Letter Queue (DLQ)

Uma Dead Letter Queue é uma fila utilizada para armazenar mensagens que não puderam ser processadas normalmente.

Uma mensagem pode ser encaminhada para uma Dead Letter Exchange em situações como:

- Rejeição sem requeue.
- Expiração de TTL.
- Limite de tamanho da fila.

Exemplo:

```text
Producer
   |
   v
Queue Principal
   |
   v
Consumer
   |
   +----> Processamento com sucesso
   |
   +----> Falha
             |
             v
       Dead Letter Exchange
             |
             v
       Dead Letter Queue
```

A DLQ permite analisar mensagens com falha sem bloquear indefinidamente o processamento normal.

### 6.9 Durabilidade e persistência

No RabbitMQ, é importante diferenciar:

- **Durable Queue:** fila que sobrevive à reinicialização do broker.
- **Persistent Message:** mensagem marcada para persistência.
- **Publisher Confirm:** confirmação do broker de que a publicação foi tratada conforme o mecanismo de confirmação.

Para maior confiabilidade, esses recursos devem ser configurados em conjunto, considerando também o tipo de fila e as garantias desejadas.

### 6.10 Exemplo de aplicação

Imagine um sistema que publica eventos de pedidos.

```text
PedidoService
     |
     v
RabbitMQ
     |
     v
Exchange: pedidos
     |
     +----> Queue: email
     |
     +----> Queue: estoque
     |
     +----> Queue: faturamento
```

Cada serviço consome sua própria fila e executa sua responsabilidade.

---

## 7. Apache Kafka

<https://kafka.apache.org/>

<https://github.com/apache/kafka>

O Apache Kafka é uma plataforma distribuída de streaming de eventos.

Diferentemente de um broker tradicional baseado principalmente em filas, o Kafka organiza eventos em tópicos particionados e mantém esses eventos armazenados por um período configurável.

É utilizado em cenários de:

- Processamento de eventos em tempo real.
- Integração entre microsserviços.
- Data pipelines.
- Monitoramento.
- Auditoria.
- Análise de dados.
- Arquiteturas orientadas a eventos.

### 7.1 Arquitetura do Kafka

```text
+----------+
| Producer |
+----------+
     |
     | Publica evento
     v
+------------------+
|  Kafka Cluster   |
|                  |
| Topic: pedidos   |
|                  |
| Partition 0      |
| Partition 1      |
| Partition 2      |
+------------------+
     |
     v
+----------+
| Consumer |
+----------+
```

### 7.2 Producer

É responsável por publicar eventos nos tópicos do Kafka.

Exemplo:

```text
PedidoService
     |
     v
Publica evento: PedidoCriado
     |
     v
Topic: pedidos
```

O produtor pode configurar critérios de envio, como:

- Chave do evento.
- Particionamento.
- Confirmações de escrita.
- Serialização.
- Retentativas.

### 7.3 Consumer

É responsável por ler eventos dos tópicos.

Exemplo:

```text
Topic: pedidos
     |
     v
Consumer: EmailService
     |
     v
Envia e-mail
```

O consumidor acompanha o progresso da leitura por meio dos offsets.

### 7.4 Topic

Um Topic é uma categoria na qual os eventos são publicados.

Exemplos:

```text
pedidos
pagamentos
estoque
clientes
```

Os tópicos podem ser divididos em partições.

### 7.5 Partition

Uma Partition é uma divisão de um tópico.

As partições permitem distribuir os dados e o processamento entre diferentes brokers e consumidores.

Exemplo:

```text
Topic: pedidos

+----------------+
| Partition 0    |
| Evento 1       |
| Evento 2       |
| Evento 3       |
+----------------+

+----------------+
| Partition 1    |
| Evento 4       |
| Evento 5       |
| Evento 6       |
+----------------+

+----------------+
| Partition 2    |
| Evento 7       |
| Evento 8       |
+----------------+
```

Cada partição mantém uma sequência ordenada de registros.

**Importante:** a ordenação é garantida dentro de uma partição, não necessariamente entre todas as partições de um tópico.

### 7.6 Offset

Offset é a posição de um registro dentro de uma partição.

Cada mensagem possui um offset que permite identificar sua posição no log.

Exemplo:

```text
Partition 0

Offset 0 -> Pedido 101
Offset 1 -> Pedido 102
Offset 2 -> Pedido 103
Offset 3 -> Pedido 104
```

O consumidor utiliza os offsets para controlar seu progresso.

### 7.7 Consumer Group

Um Consumer Group é um conjunto de consumidores que trabalham juntos para consumir os registros de um tópico.

O Kafka distribui as partições entre os consumidores do grupo.

Exemplo:

```text
Topic: pedidos
Partições: 3

       Consumer Group
      /      |      \
     v       v       v
Consumer 1  Consumer 2  Consumer 3
    |           |          |
    v           v          v
Partition 0  Partition 1  Partition 2
```

Dentro de um mesmo consumer group, uma partição é atribuída a, no máximo, um consumidor por vez.

**Importante:** aumentar a quantidade de consumidores não garante aumento de paralelismo se o número de partições continuar menor que o número de consumidores.

### 7.8 Retenção de mensagens

Uma característica importante do Kafka é que os registros não precisam ser removidos imediatamente após o consumo.

O Kafka mantém os eventos conforme as políticas de retenção configuradas.

Exemplo:

```text
Topic: pedidos

Evento 1
Evento 2
Evento 3
Evento 4
```

Mesmo após um consumidor ler os eventos, eles podem continuar armazenados.

Isso permite que outros consumidores leiam os mesmos eventos ou que um consumidor retome a leitura a partir de um offset anterior, enquanto os dados ainda estiverem disponíveis.

A retenção pode ser configurada por tempo ou tamanho.

### 7.9 Replicação

O Kafka permite replicar partições entre brokers.

Isso aumenta a tolerância a falhas e a disponibilidade dos dados.

Exemplo:

```text
Broker 1       Broker 2       Broker 3

Partition 0    Partition 0    Partition 0
  Leader        Follower       Follower
```

Uma partição possui uma réplica líder, responsável pelas operações normais de leitura e escrita, e réplicas seguidoras que replicam seus dados.

### 7.10 Rebalanceamento

Quando consumidores entram ou saem de um consumer group, o Kafka pode redistribuir as partições entre os consumidores.

Esse processo é chamado de rebalanceamento.

Exemplo:

```text
Antes:

Consumer 1 -> Partition 0
Consumer 2 -> Partition 1

Depois:

Consumer 1 -> Partition 0
Consumer 2 -> Partition 1
Consumer 3 -> Partition 2
```

O rebalanceamento permite adaptar a distribuição do processamento à quantidade de consumidores disponíveis.

### 7.11 Kafka e processamento de eventos

Imagine um e-commerce que publica eventos sempre que uma compra acontece.

```text
PedidoService
     |
     v
Topic: pedidos
     |
     +----> Consumer Group: notificações
     |
     +----> Consumer Group: estoque
     |
     +----> Consumer Group: analytics
```

Cada consumer group possui seu próprio progresso de leitura e pode consumir os mesmos eventos independentemente dos demais grupos.

Essa característica torna Kafka especialmente interessante para arquiteturas orientadas a eventos e integração de sistemas.

---

## 8. RabbitMQ vs Kafka

Embora ambos sejam utilizados para comunicação entre aplicações, possuem características e objetivos diferentes.

### 8.1 Comparação geral

| Característica | RabbitMQ | Apache Kafka |
|---|---|---|
| Modelo principal | Message broker | Event streaming |
| Estrutura | Exchanges e queues | Topics e partitions |
| Consumo | Mensagens entregues aos consumidores | Consumidores leem registros do log |
| Armazenamento | Mensagens aguardam consumo e podem ter políticas de retenção | Eventos mantidos conforme políticas de retenção |
| Roteamento | Exchanges e routing keys | Tópicos e particionamento |
| Escalabilidade | Clustering e mecanismos de distribuição | Partições e brokers distribuídos |
| Ordenação | Depende da fila e da configuração dos consumidores | Dentro de cada partição |
| Reprocessamento | Depende da configuração e da estratégia de mensagens | Possível ao reposicionar offsets, se os dados ainda estiverem disponíveis |
| Uso comum | Filas de tarefas e distribuição de mensagens | Streaming e processamento de eventos |

### 8.2 Quando utilizar RabbitMQ?

Utilize RabbitMQ quando o problema envolver principalmente:

- Distribuição de tarefas.
- Filas de processamento.
- Comunicação assíncrona entre serviços.
- Roteamento flexível de mensagens.
- Controle de ACK e rejeição.
- Processamento de mensagens com diferentes prioridades e regras.

Exemplo:

Um serviço recebe um pedido e publica uma tarefa para que outro serviço envie um e-mail.

### 8.3 Quando utilizar Kafka?

Utilize Kafka quando o problema envolver principalmente:

- Alto volume de eventos.
- Streaming de dados.
- Processamento contínuo.
- Integração de múltiplos sistemas.
- Retenção e reprocessamento de eventos.
- Distribuição de eventos para diferentes consumidores independentes.

Exemplo:

Um sistema financeiro publica eventos de transações para serviços de auditoria, análise e monitoramento.

### 8.4 É possível utilizar os dois?

Sim.

RabbitMQ e Kafka podem coexistir em uma mesma arquitetura quando possuem responsabilidades distintas.

Exemplo:

```text
             Sistema de E-commerce
                      |
                      v
               PedidoService
                      |
             +--------+--------+
             |                 |
             v                 v
         RabbitMQ            Kafka
             |                 |
             v                 v
       Processamento       Streaming de
        de tarefas          eventos
             |                 |
       +-----+-----+      +----+------+
       |           |      |           |
       v           v      v           v
     E-mail     Estoque  Analytics  Auditoria
```

Entretanto, utilizar duas tecnologias aumenta a complexidade operacional. A adoção deve ser justificada por necessidades reais.

---

## 9. Integração com Java e Spring Boot

O Spring Boot oferece suporte à integração com RabbitMQ e Kafka por meio de projetos do ecossistema Spring.

As principais bibliotecas são:

| Tecnologia | Dependência |
|---|---|
| RabbitMQ | `spring-boot-starter-amqp` |
| Kafka | `spring-kafka` |

### 9.1 RabbitMQ com Spring Boot

#### Dependência Maven

Adicione ao `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-amqp</artifactId>
</dependency>
```

#### Configuração

No arquivo `application.properties`:

```properties
spring.rabbitmq.host=localhost
spring.rabbitmq.port=5672
spring.rabbitmq.username=guest
spring.rabbitmq.password=guest
```

#### Criando uma mensagem

Imagine um evento que representa a criação de um pedido.

```java
public record PedidoEvent(
    Long pedidoId,
    String cliente,
    Double valor
) {}
```

O uso de `record` facilita a criação de objetos imutáveis para transportar dados.

#### Configurando a fila

```java
@Configuration
public class RabbitMQConfig {

    public static final String FILA_PEDIDOS = "fila.pedidos";

    @Bean
    public Queue filaPedidos() {
        return new Queue(FILA_PEDIDOS, true);
    }
}
```

O segundo parâmetro indica que a fila é durável.

#### Criando o Producer

```java
@Service
public class PedidoProducer {

    private final RabbitTemplate rabbitTemplate;

    public PedidoProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviar(PedidoEvent evento) {
        rabbitTemplate.convertAndSend(
            RabbitMQConfig.FILA_PEDIDOS,
            evento
        );
    }
}
```

Nesse exemplo, a mensagem é enviada diretamente para uma fila por meio da exchange padrão do RabbitMQ.

#### Criando o Consumer

```java
@Service
public class PedidoConsumer {

    @RabbitListener(
        queues = RabbitMQConfig.FILA_PEDIDOS
    )
    public void receber(PedidoEvent evento) {
        System.out.println(
            "Pedido recebido: " + evento.pedidoId()
        );
    }
}
```

A annotation `@RabbitListener` registra um método como consumidor de mensagens.

#### Fluxo completo

```text
PedidoController
       |
       v
PedidoService
       |
       v
PedidoProducer
       |
       v
RabbitMQ
       |
       v
PedidoConsumer
       |
       v
Processamento
```

---

### 9.2 Kafka com Spring Boot

#### Dependência Maven

Adicione ao `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.kafka</groupId>
    <artifactId>spring-kafka</artifactId>
</dependency>
```

#### Configuração

No arquivo `application.properties`:

```properties
spring.kafka.bootstrap-servers=localhost:9092

spring.kafka.consumer.group-id=pedido-group
spring.kafka.consumer.auto-offset-reset=earliest

spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JsonSerializer

spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-deserializer=org.springframework.kafka.support.serializer.JsonDeserializer

spring.kafka.consumer.properties.spring.json.trusted.packages=br.com.exemplo.event
```

A configuração de `trusted.packages` deve ser restrita aos pacotes confiáveis da aplicação, evitando liberar indiscriminadamente a desserialização de qualquer classe.

#### Criando um evento

```java
public record PedidoEvent(
    Long pedidoId,
    String cliente,
    Double valor
) {}
```

#### Criando o Producer

```java
@Service
public class PedidoProducer {

    private final KafkaTemplate<String, PedidoEvent> kafkaTemplate;

    public PedidoProducer(
        KafkaTemplate<String, PedidoEvent> kafkaTemplate
    ) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviar(PedidoEvent evento) {
        kafkaTemplate.send(
            "pedidos",
            evento.pedidoId().toString(),
            evento
        );
    }
}
```

O primeiro argumento representa o tópico, o segundo é a chave da mensagem e o terceiro é o conteúdo.

A chave pode influenciar a partição na qual o evento será armazenado.

#### Criando o Consumer

```java
@Service
public class PedidoConsumer {

    @KafkaListener(
        topics = "pedidos",
        groupId = "pedido-group"
    )
    public void receber(PedidoEvent evento) {
        System.out.println(
            "Pedido recebido: " + evento.pedidoId()
        );
    }
}
```

A annotation `@KafkaListener` registra o método como consumidor de eventos.

#### Fluxo completo

```text
PedidoController
       |
       v
PedidoService
       |
       v
PedidoProducer
       |
       v
Kafka Topic: pedidos
       |
       v
PedidoConsumer
       |
       v
Processamento
```

**Observação:** os exemplos apresentam o fluxo básico. Em aplicações reais, também é necessário configurar criação de tópicos, tratamento de falhas, serialização, confirmação de publicação, políticas de retry e gerenciamento de offsets conforme os requisitos.

---

## 10. Mensageria em arquiteturas de microsserviços

Mensageria é muito utilizada em arquiteturas distribuídas porque permite que os serviços troquem informações sem depender de chamadas diretas para todas as operações.

### 10.1 Arquitetura orientada a eventos (Event-Driven Architecture)

É uma arquitetura na qual componentes se comunicam por meio da publicação e consumo de eventos.

Um evento representa algo que aconteceu no sistema.

Exemplos:

```text
PedidoCriado
PagamentoAprovado
PagamentoRecusado
EstoqueAtualizado
UsuarioCadastrado
```

Um evento normalmente representa um fato que já ocorreu.

Exemplo:

```json
{
  "eventId": "abc-123",
  "eventType": "PedidoCriado",
  "pedidoId": 1001,
  "createdAt": "2027-01-01T12:00:00Z"
}
```

### 10.2 Event-Driven vs Request-Response

| Característica | Request-Response | Event-Driven |
|---|---|---|
| Comunicação | Solicitação e resposta | Publicação e consumo de eventos |
| Dependência | Geralmente maior | Geralmente menor |
| Acoplamento temporal | Maior | Menor |
| Exemplo | REST | Kafka/RabbitMQ |
| Uso | Consultas e comandos que precisam de resposta | Comunicação baseada em acontecimentos |

### 10.3 Exemplo de microsserviços

Imagine um sistema de e-commerce:

```text
                 PedidoService
                       |
                       v
                Evento PedidoCriado
                       |
                 Message Broker
                       |
        +--------------+--------------+
        |              |              |
        v              v              v
  PagamentoService EstoqueService EmailService
        |              |              |
        v              v              v
  Processa       Atualiza       Envia
  pagamento      estoque        e-mail
```

Cada serviço possui sua própria responsabilidade.

O serviço de pedidos não precisa conhecer todos os detalhes internos dos demais.

### 10.4 Saga Pattern

Em microsserviços, uma operação pode envolver múltiplos serviços e bancos de dados.

Como normalmente não existe uma única transação ACID abrangendo todos esses serviços, pode ser utilizado o padrão Saga.

A Saga organiza uma operação distribuída em uma sequência de transações locais.

Exemplo:

```text
Criar Pedido
     |
     v
Reservar Estoque
     |
     v
Processar Pagamento
     |
     v
Confirmar Pedido
```

Caso o pagamento falhe, pode ser necessário executar uma ação compensatória:

```text
Pagamento recusado
       |
       v
Cancelar reserva do estoque
       |
       v
Cancelar pedido
```

A Saga pode ser implementada por:

- **Choreography:** os serviços reagem a eventos e publicam novos eventos.
- **Orchestration:** um componente central coordena as etapas da operação.

---

## 11. Conceitos avançados e padrões importantes

### 11.1 At-least-once delivery

Significa que uma mensagem pode ser entregue uma ou mais vezes.

É um modelo comum em sistemas que priorizam não perder mensagens.

Entretanto, pode ocorrer processamento duplicado.

Por isso, os consumidores precisam considerar idempotência.

### 11.2 At-most-once delivery

Significa que uma mensagem é entregue no máximo uma vez.

Não há garantia de que ela será processada: em caso de falha, pode ser perdida.

### 11.3 Exactly-once processing

Representa a intenção de processar uma operação exatamente uma vez, sem efeitos duplicados.

Na prática, essa garantia depende do escopo e dos mecanismos utilizados.

O Kafka possui recursos de processamento transacional e semântica exactly-once em cenários específicos, principalmente quando as operações envolvem o próprio Kafka.

Entretanto, integrar um evento com efeitos externos, como uma chamada HTTP ou uma atualização em banco de dados, exige cuidados adicionais.

Não basta configurar o broker para garantir que um efeito externo aconteça uma única vez.

### 11.4 Idempotência

Uma operação é idempotente quando executá-la várias vezes produz o mesmo efeito final que executá-la uma única vez.

Exemplo:

Imagine que um consumidor receba duas vezes o mesmo evento de pagamento.

Sem idempotência:

```text
Evento recebido
     |
     v
Debita R$ 100
     |
     v
Evento duplicado
     |
     v
Debita R$ 100 novamente
```

Com idempotência:

```text
Evento recebido
     |
     v
Verifica eventId
     |
     v
Já processado?
   /       \
 Sim       Não
  |         |
 Ignora    Processa
```

Uma implementação pode armazenar o identificador do evento em uma tabela com restrição de unicidade.

### 11.5 Retry

Retry significa tentar novamente o processamento de uma mensagem após uma falha.

Exemplo:

```text
Consumer recebe mensagem
       |
       v
Processamento falha
       |
       v
Aguarda intervalo
       |
       v
Tenta novamente
```

É importante estabelecer limites para as tentativas.

Retentativas ilimitadas podem causar sobrecarga e impedir o processamento de outras mensagens.

### 11.6 Dead Letter Queue (DLQ)

É um mecanismo para encaminhar mensagens que falharam no processamento para uma estrutura separada.

Pode ser utilizada para:

- Investigar erros.
- Corrigir mensagens.
- Realizar reprocessamento controlado.
- Evitar que mensagens problemáticas bloqueiem o fluxo principal.

### 11.7 Backpressure

Backpressure é um mecanismo ou estratégia para lidar com situações nas quais a produção de mensagens supera a capacidade de consumo.

Exemplo:

```text
Producer: 10.000 mensagens/s
Consumer: 2.000 mensagens/s
```

O sistema precisa controlar esse desequilíbrio para evitar acúmulo excessivo, sobrecarga ou perda de desempenho.

Algumas estratégias incluem:

- Aumentar consumidores.
- Ajustar a quantidade de partições no Kafka.
- Controlar a taxa de publicação.
- Aplicar limites de processamento.
- Monitorar o tamanho das filas e o lag dos consumidores.

### 11.8 Dead Letter Exchange vs Dead Letter Queue

No RabbitMQ, é importante diferenciar:

- **Dead Letter Exchange (DLX):** exchange que recebe mensagens encaminhadas por motivos de dead lettering.
- **Dead Letter Queue (DLQ):** fila que recebe essas mensagens por meio de um binding.

A DLX é o mecanismo de roteamento; a DLQ é o destino de armazenamento.

### 11.9 Consumer Lag

No Kafka, Consumer Lag representa a diferença entre a posição mais recente disponível em uma partição e a posição até a qual o consumidor já avançou.

Um lag elevado pode indicar:

- Consumidores lentos.
- Volume elevado de eventos.
- Falhas no processamento.
- Quantidade insuficiente de consumidores.
- Problemas de infraestrutura.

Monitorar o lag é importante para identificar atrasos no processamento.

### 11.10 Padrão Transactional Outbox

Um problema comum acontece quando uma aplicação precisa salvar dados no banco e publicar um evento.

Exemplo:

```text
1. Salva pedido no PostgreSQL.
2. Publica evento no RabbitMQ ou Kafka.
```

Se o banco salvar o pedido, mas a publicação falhar, o sistema pode ficar inconsistente.

O padrão Transactional Outbox resolve esse problema utilizando uma tabela intermediária.

```text
              Transação no banco
                     |
           +---------+---------+
           |                   |
           v                   v
      Salva Pedido       Salva Evento
           |                   |
           +---------+---------+
                     |
                     v
             Commit da transação
                     |
                     v
              Outbox Publisher
                     |
                     v
               Message Broker
```

O pedido e o registro do evento são gravados na mesma transação local.

Depois, um processo separado publica os eventos pendentes no broker.

Esse processo pode utilizar polling ou mecanismos de captura de alterações, como CDC (Change Data Capture).

O padrão reduz o risco de inconsistência entre o banco de dados e o broker, mas exige controle de publicação duplicada e idempotência.

---

## 12. Boas práticas

Ao implementar mensageria em sistemas reais, algumas práticas são fundamentais.

### 12.1 Não assumir processamento único

Mensagens podem ser entregues novamente.

Implemente mecanismos de idempotência para evitar efeitos duplicados.

### 12.2 Implementar tratamento de falhas

Utilize:

- Retry com limite.
- Dead Letter Queue.
- Logs estruturados.
- Monitoramento.
- Alertas.

### 12.3 Evitar mensagens excessivamente grandes

Mensagens devem transportar apenas os dados necessários.

Em alguns cenários, é melhor enviar um identificador e consultar os detalhes em outro serviço.

### 12.4 Definir contratos de mensagens

Estabeleça um formato consistente para os eventos.

Exemplo:

```json
{
  "eventId": "uuid",
  "eventType": "PedidoCriado",
  "version": 1,
  "occurredAt": "2027-01-01T12:00:00Z",
  "data": {
    "pedidoId": 1001
  }
}
```

Isso facilita manutenção, rastreabilidade e evolução dos sistemas.

### 12.5 Versionar eventos

Quando a estrutura de uma mensagem mudar, considere estratégias de compatibilidade.

Exemplo:

```text
PedidoCriadoV1
PedidoCriadoV2
```

O versionamento deve permitir que produtores e consumidores evoluam sem quebrar integrações existentes.

### 12.6 Monitorar o sistema

Acompanhe indicadores como:

| Indicador | Importância |
|---|---|
| Quantidade de mensagens | Identificar volume de processamento. |
| Tempo de processamento | Identificar lentidão. |
| Mensagens com falha | Identificar problemas. |
| Tamanho das filas | Identificar acúmulo. |
| Consumer Lag | Identificar atraso no Kafka. |
| Taxa de retry | Identificar instabilidade. |

### 12.7 Proteger a comunicação

Utilize mecanismos de segurança, como:

- Autenticação.
- Autorização.
- TLS.
- Controle de acesso por usuário e tópico/fila.
- Proteção de credenciais.
- Validação dos dados recebidos.

### 12.8 Evitar dependência desnecessária

Mensageria não deve ser utilizada para absolutamente toda comunicação.

Uma API REST pode ser mais simples e adequada quando o sistema precisa de uma resposta imediata.

Escolha a tecnologia considerando os requisitos reais da aplicação.

---

## 13. Resumo

| Conceito | Definição |
|---|---|
| Mensageria | Comunicação entre aplicações por meio de mensagens. |
| Producer | Componente que publica mensagens. |
| Consumer | Componente que consome mensagens. |
| Message Broker | Intermediário que recebe, armazena e distribui mensagens. |
| Queue | Estrutura de armazenamento de mensagens para consumo. |
| Topic | Categoria ou fluxo de mensagens. |
| Exchange | Componente do RabbitMQ responsável pelo roteamento. |
| Binding | Associação entre exchange e fila. |
| Routing Key | Chave utilizada no roteamento do RabbitMQ. |
| Partition | Divisão de um tópico Kafka. |
| Offset | Posição de um registro dentro de uma partição. |
| Consumer Group | Grupo de consumidores que compartilham o processamento das partições. |
| ACK | Confirmação de recebimento ou processamento, conforme a tecnologia. |
| DLQ | Fila destinada a mensagens que não foram processadas normalmente. |
| Retry | Nova tentativa de processamento. |
| Idempotência | Garantia de que repetições não causem efeitos adicionais indesejados. |
| Consumer Lag | Atraso do consumidor em relação aos registros disponíveis. |
| Outbox | Padrão para publicar eventos de forma consistente com transações no banco. |

### O que lembrar sobre RabbitMQ e Kafka?

- **RabbitMQ:** trabalha principalmente com exchanges, filas e roteamento de mensagens.
- **Kafka:** trabalha com tópicos, partições, offsets e streaming de eventos.
- **RabbitMQ:** é bastante utilizado para distribuição de tarefas e processamento assíncrono.
- **Kafka:** é bastante utilizado para processamento e distribuição de fluxos de eventos.
- **Mensageria:** reduz o acoplamento entre serviços, mas introduz desafios de consistência, observabilidade e tratamento de falhas.
- **Idempotência:** é fundamental para lidar com mensagens duplicadas.
- **DLQ e Retry:** ajudam a tratar falhas de processamento.

---

## 14. Exercícios

### Questões teóricas

**1. O que é mensageria?**

a) Uma técnica para armazenar dados exclusivamente em bancos relacionais.

b) Um modelo de comunicação em que aplicações trocam informações por meio de mensagens.

c) Um protocolo utilizado exclusivamente para comunicação HTTP.

d) Uma arquitetura que elimina a necessidade de comunicação entre serviços.

**2. Qual é a principal função de um Message Broker?**

a) Executar consultas SQL.

b) Criar interfaces gráficas.

c) Receber, armazenar, rotear e distribuir mensagens.

d) Substituir todos os bancos de dados.

**3. Qual é a principal diferença entre RabbitMQ e Kafka?**

a) RabbitMQ utiliza apenas HTTP e Kafka utiliza apenas TCP.

b) RabbitMQ é baseado em filas e roteamento de mensagens, enquanto Kafka é uma plataforma distribuída de streaming de eventos.

c) Kafka não permite múltiplos consumidores.

d) RabbitMQ não suporta comunicação assíncrona.

**4. Qual componente do RabbitMQ é responsável por receber mensagens e encaminhá-las para filas?**

a) Consumer.

b) Producer.

c) Exchange.

d) Offset.

**5. Qual tipo de exchange encaminha mensagens para todas as filas vinculadas, ignorando a routing key?**

a) Direct.

b) Fanout.

c) Topic.

d) Headers.

**6. No Kafka, o que representa um offset?**

a) A quantidade de consumidores conectados.

b) A posição de um registro dentro de uma partição.

c) O endereço IP de um broker.

d) O nome de um tópico.

**7. O que é um Consumer Group?**

a) Um conjunto de tópicos.

b) Um grupo de produtores que publica mensagens.

c) Um conjunto de consumidores que compartilha o processamento das partições.

d) Um conjunto de exchanges do RabbitMQ.

**8. Qual é a principal finalidade de uma Dead Letter Queue?**

a) Armazenar exclusivamente mensagens processadas com sucesso.

b) Armazenar mensagens que não puderam ser processadas normalmente.

c) Aumentar automaticamente a quantidade de partições.

d) Substituir o mecanismo de autenticação.

**9. O que significa idempotência?**

a) Executar uma operação obrigatoriamente apenas uma vez.

b) Executar uma operação várias vezes sem produzir efeitos adicionais indesejados.

c) Impedir que mensagens sejam armazenadas.

d) Garantir que todas as mensagens sejam processadas simultaneamente.

**10. Qual é o objetivo do padrão Transactional Outbox?**

a) Substituir o RabbitMQ pelo Kafka.

b) Garantir que todas as mensagens sejam processadas em paralelo.

c) Reduzir o risco de inconsistência entre a gravação no banco e a publicação de eventos.

d) Eliminar a necessidade de transações no banco.

### Exercícios práticos

**11. RabbitMQ com Spring Boot**

Implemente uma aplicação que:

- Possua uma entidade `Pedido`.
- Publique uma mensagem quando um pedido for criado.
- Utilize RabbitMQ como broker.
- Possua um consumidor que receba o evento.
- Exiba os dados do pedido no console.

**12. Kafka com Spring Boot**

Implemente uma aplicação que:

- Publique eventos de criação de pedidos em um tópico.
- Utilize um `KafkaProducer`.
- Crie um consumidor com `@KafkaListener`.
- Configure um consumer group.
- Teste a leitura dos eventos.

**13. Tratamento de falhas**

Evolua um dos projetos anteriores para:

- Implementar tentativas de reprocessamento.
- Definir um limite de tentativas.
- Encaminhar mensagens com falha para uma DLQ.
- Registrar logs dos erros.

**14. Idempotência**

Implemente um consumidor que receba eventos com um `eventId`.

Antes de executar o processamento, verifique se aquele identificador já foi processado.

**15. Arquitetura de microsserviços**

Desenhe uma arquitetura de e-commerce com os seguintes serviços:

- Pedido.
- Pagamento.
- Estoque.
- Notificação.

Defina quais eventos serão publicados e quais serviços serão responsáveis por consumi-los.

---

## 15. Referências

### RabbitMQ

- [Documentação oficial do RabbitMQ](https://www.rabbitmq.com/docs)
- [RabbitMQ Tutorials](https://www.rabbitmq.com/tutorials)
- [RabbitMQ AMQP Concepts](https://www.rabbitmq.com/tutorials/amqp-concepts)

### Apache Kafka

- [Documentação oficial do Apache Kafka](https://kafka.apache.org/documentation/)
- [Kafka Quickstart](https://kafka.apache.org/quickstart)
- [Kafka Design](https://kafka.apache.org/documentation/#design)

### Spring Boot e Spring

- [Spring AMQP](https://spring.io/projects/spring-amqp)
- [Spring for Apache Kafka](https://spring.io/projects/spring-kafka)
- [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/reference/)

### Arquitetura e padrões

- [Microservices.io](https://microservices.io/)
- [Enterprise Integration Patterns](https://www.enterpriseintegrationpatterns.com/)
- [Martin Fowler — Event-Driven Architecture](https://martinfowler.com/articles/201701-event-driven.html)


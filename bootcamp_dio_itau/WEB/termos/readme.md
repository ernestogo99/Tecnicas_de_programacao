# 🏗️ Monólitos e Microsserviços — Arquitetura de Aplicações

## 📑 Sumário

1. [Introdução](#-1-introdução)
2. [O que é Arquitetura de Software?](#-2-o-que-é-arquitetura-de-software)
3. [Arquitetura Monolítica](#-3-arquitetura-monolítica)
4. [Tipos de Monólitos](#-4-tipos-de-monólitos)
5. [Vantagens e Desvantagens do Monólito](#-5-vantagens-e-desvantagens-do-monólito)
6. [Arquitetura de Microsserviços](#-6-arquitetura-de-microsserviços)
7. [Características dos Microsserviços](#-7-características-dos-microsserviços)
8. [Comunicação entre Microsserviços](#-8-comunicação-entre-microsserviços)
9. [API Gateway](#-9-api-gateway)
10. [Service Discovery](#-10-service-discovery)
11. [Banco de Dados em Microsserviços](#-11-banco-de-dados-em-microsserviços)
12. [Vantagens e Desvantagens dos Microsserviços](#-12-vantagens-e-desvantagens-dos-microsserviços)
13. [Monólito vs Microsserviços](#-13-monólito-vs-microsserviços)
14. [Modular Monolith](#-14-modular-monolith)
15. [Escalabilidade](#-15-escalabilidade)
16. [Resiliência e Tolerância a Falhas](#-16-resiliência-e-tolerância-a-falhas)
17. [Deploy e Infraestrutura](#-17-deploy-e-infraestrutura)
18. [Microsserviços com Java e Spring Boot](#-18-microsserviços-com-java-e-spring-boot)
19. [Exemplo Prático: Sistema Bancário](#-19-exemplo-prático-sistema-bancário)
20. [Quando Utilizar Cada Arquitetura?](#-20-quando-utilizar-cada-arquitetura)
21. [Boas Práticas](#-21-boas-práticas)
22. [Resumo](#-22-resumo)
23. [Exercícios](#-23-exercícios)
24. [Referências](#-24-referências)

---

## 🧠 1. Introdução

Ao desenvolver uma aplicação, uma das decisões mais importantes é como organizar seus componentes e funcionalidades.

Imagine um sistema bancário que precisa oferecer:

- Cadastro de clientes.
- Gerenciamento de contas.
- Transferências.
- Pagamentos.
- Investimentos.
- Notificações.
- Relatórios.

Existem diferentes maneiras de organizar essas funcionalidades.

Podemos desenvolver tudo em uma única aplicação, separando suas responsabilidades internamente, ou dividir o sistema em aplicações menores, cada uma responsável por uma parte específica do negócio.

Essas duas abordagens são conhecidas como:

- **Arquitetura Monolítica:** a aplicação é desenvolvida e implantada como uma unidade.
- **Arquitetura de Microsserviços:** o sistema é dividido em serviços menores, independentes e organizados em torno de capacidades de negócio.

Nenhuma dessas arquiteturas é universalmente melhor. A escolha depende das necessidades do sistema, da equipe, da infraestrutura e da complexidade do negócio.

## 🏛️ 2. O que é Arquitetura de Software?

Arquitetura de Software representa a organização estrutural de um sistema, definindo seus componentes, responsabilidades, relacionamentos e formas de comunicação.

Ela determina aspectos como:

- Como as funcionalidades são organizadas.
- Como os componentes se comunicam.
- Como os dados são armazenados.
- Como o sistema será implantado.
- Como as falhas serão tratadas.
- Como o sistema poderá evoluir.

A arquitetura influencia diretamente a manutenibilidade, escalabilidade, desempenho e complexidade operacional de uma aplicação.

### 2.1. Exemplo

Imagine um sistema de comércio eletrônico.

Ele possui funcionalidades como:

- Usuários.
- Produtos.
- Pedidos.
- Pagamentos.
- Estoque.

A arquitetura define como essas funcionalidades serão organizadas e como irão interagir.

Em um monólito, elas podem fazer parte de uma única aplicação.

Em microsserviços, podem ser divididas em serviços independentes.

## 🧱 3. Arquitetura Monolítica

Um monólito é uma aplicação desenvolvida e implantada como uma única unidade executável.

Isso não significa necessariamente que todo o código esteja em uma única classe ou arquivo. Uma aplicação monolítica pode possuir diversos módulos, pacotes, camadas e componentes internos.

A principal característica é que suas funcionalidades fazem parte de uma mesma unidade de implantação.

### 3.1. Como funciona?

Imagine uma aplicação desenvolvida com Java e Spring Boot.

Ela possui diferentes módulos:

- Usuários.
- Produtos.
- Pedidos.
- Pagamentos.
- Estoque.

Todos fazem parte da mesma aplicação.

Uma representação simplificada:

```text
             CLIENTE
                |
                | HTTP
                ▼
       ┌─────────────────────┐
       │     APLICAÇÃO       │
       │                     │
       │     MONÓLITO        │
       │                     │
       │  ┌───────────────┐  │
       │  │   Usuários    │  │
       │  └───────────────┘  │
       │                     │
       │  ┌───────────────┐  │
       │  │   Produtos    │  │
       │  └───────────────┘  │
       │                     │
       │  ┌───────────────┐  │
       │  │    Pedidos    │  │
       │  └───────────────┘  │
       │                     │
       │  ┌───────────────┐  │
       │  │  Pagamentos   │  │
       │  └───────────────┘  │
       │                     │
       │  ┌───────────────┐  │
       │  │    Estoque    │  │
       │  └───────────────┘  │
       │                     │
       └──────────┬──────────┘
                  |
                  ▼
           ┌─────────────┐
           │  DATABASE   │
           │             │
           │ PostgreSQL  │
           └─────────────┘
```

Nesse modelo, os módulos normalmente se comunicam por chamadas internas, como chamadas de métodos Java.

Não é necessário realizar uma requisição HTTP entre eles.

### 3.2. Organização interna

Uma aplicação monolítica pode utilizar uma arquitetura em camadas.

Exemplo:

```text
src/main/java
│
└── com.exemplo.sistema
    │
    ├── controller
    │   ├── UsuarioController.java
    │   ├── ProdutoController.java
    │   └── PedidoController.java
    │
    ├── service
    │   ├── UsuarioService.java
    │   ├── ProdutoService.java
    │   └── PedidoService.java
    │
    ├── repository
    │   ├── UsuarioRepository.java
    │   ├── ProdutoRepository.java
    │   └── PedidoRepository.java
    │
    ├── model
    │   ├── Usuario.java
    │   ├── Produto.java
    │   └── Pedido.java
    │
    └── SistemaApplication.java
```

Observe que existe separação de responsabilidades, mesmo sendo um monólito.

**Monólito não significa código desorganizado.** Uma aplicação monolítica pode ter excelente modularização, encapsulamento e separação de responsabilidades.

## 🧩 4. Tipos de Monólitos

Existem diferentes formas de organizar uma aplicação monolítica.

### 4.1. Monólito tradicional

É uma aplicação em que diferentes funcionalidades estão organizadas dentro de uma única unidade de implantação.

Seus módulos podem estar fortemente acoplados, compartilhando estruturas, classes e dados.

Exemplo:

```text
Aplicação
 ├── Usuários
 ├── Produtos
 ├── Pedidos
 └── Pagamentos
```

O problema não é necessariamente a implantação conjunta, mas o acoplamento excessivo entre os componentes.

### 4.2. Monólito modular

É uma aplicação monolítica que possui módulos bem definidos e responsabilidades separadas.

Exemplo:

```text
Aplicação
 │
 ├── Módulo de Usuários
 │   ├── Controller
 │   ├── Service
 │   └── Repository
 │
 ├── Módulo de Produtos
 │   ├── Controller
 │   ├── Service
 │   └── Repository
 │
 └── Módulo de Pedidos
     ├── Controller
     ├── Service
     └── Repository
```

Os módulos possuem limites claros e devem interagir por interfaces bem definidas.

Essa abordagem facilita a manutenção e reduz o acoplamento interno.

**Importante:** um monólito modular continua sendo um monólito, pois seus módulos são implantados como uma única unidade.

## ⚙️ 5. Vantagens e Desvantagens do Monólito

### 5.1. Vantagens

**Simplicidade de desenvolvimento**

O projeto geralmente possui uma estrutura mais simples de iniciar, executar e configurar.

**Facilidade de testes**

É possível testar funcionalidades e integrações dentro de um mesmo ambiente de execução.

**Facilidade de implantação**

Normalmente existe um único artefato para construir, publicar e implantar.

**Comunicação interna eficiente**

Os módulos podem se comunicar diretamente por chamadas de métodos, sem a necessidade de comunicação pela rede.

**Transações mais simples**

Quando os módulos utilizam o mesmo banco relacional, é possível coordenar operações utilizando transações locais.

### 5.2. Desvantagens

**Escalabilidade menos granular**

Se apenas o módulo de pagamentos recebe muita demanda, pode ser necessário escalar toda a aplicação.

**Acoplamento excessivo**

Sem uma boa organização, os módulos podem depender fortemente uns dos outros.

**Deploy conjunto**

Uma alteração em qualquer módulo pode exigir a construção e implantação da aplicação inteira.

**Impacto de falhas**

Um problema grave em uma parte da aplicação pode comprometer todo o processo ou até derrubar a aplicação.

**Crescimento da complexidade**

À medida que o sistema cresce, pode ficar mais difícil compreender e manter suas dependências internas.

## 🧬 6. Arquitetura de Microsserviços

Microsserviços são uma abordagem arquitetural em que uma aplicação é dividida em serviços menores, organizados em torno de capacidades de negócio.

Cada serviço possui uma responsabilidade específica e pode ser desenvolvido, implantado e escalado independentemente dos demais.

Exemplo de um sistema de comércio eletrônico:

- Serviço de usuários.
- Serviço de produtos.
- Serviço de pedidos.
- Serviço de pagamentos.
- Serviço de estoque.
- Serviço de notificações.

Uma representação:

```text
                    CLIENTE
                       |
                       ▼
               ┌───────────────┐
               │ API GATEWAY   │
               └───────┬───────┘
                       |
       ┌───────────────┼────────────────┐
       |               |                |
       ▼               ▼                ▼
┌────────────┐  ┌────────────┐  ┌────────────┐
│  Usuários  │  │  Produtos  │  │   Pedidos  │
│            │  │            │  │            │
└─────┬──────┘  └─────┬──────┘  └─────┬──────┘
      |               |                |
      ▼               ▼                ▼
  DB Usuários      DB Produtos      DB Pedidos

                       |
                       ▼
               ┌──────────────┐
               │ Pagamentos   │
               └──────┬───────┘
                      |
                      ▼
                 DB Pagamentos
```

Cada serviço pode possuir sua própria aplicação, processo de execução e banco de dados.

Por exemplo:

- Serviço de usuários: Java + Spring Boot.
- Serviço de pedidos: Java + Spring Boot.
- Serviço de pagamentos: Java + Spring Boot.
- Serviço de notificações: Node.js.

Não é obrigatório utilizar a mesma linguagem ou tecnologia em todos os serviços.

### 6.1. O que caracteriza um microsserviço?

Um microsserviço deve possuir algumas características importantes:

- Responsabilidade de negócio bem definida.
- Baixo acoplamento com outros serviços.
- Alta coesão interna.
- Interface de comunicação bem definida.
- Possibilidade de implantação independente.
- Autonomia sobre sua lógica e seus dados.
- Capacidade de evoluir sem exigir alterações simultâneas em todos os serviços.

**Importante:** microsserviços não são simplesmente classes, módulos ou pacotes separados. Eles são serviços independentes, normalmente executados em processos distintos e comunicados por interfaces explícitas.

## 🧩 7. Características dos Microsserviços

### 7.1. Responsabilidade única de negócio

Cada serviço deve representar uma capacidade de negócio bem definida.

Exemplo:

O serviço de pagamentos deve ser responsável pelo processamento e gerenciamento dos pagamentos.

Ele não deveria concentrar também toda a lógica de usuários, estoque e notificações.

Isso não significa que um microsserviço deva possuir apenas uma funcionalidade. Ele pode implementar diversas operações relacionadas à sua responsabilidade de negócio.

### 7.2. Implantação independente

Cada serviço pode ser publicado sem necessariamente precisar implantar os demais.

Exemplo:

Se houver uma alteração no serviço de notificações, podemos atualizar somente esse serviço.

Os outros continuam funcionando com suas versões atuais, desde que a compatibilidade das interfaces seja preservada.

### 7.3. Autonomia tecnológica

Cada serviço pode utilizar tecnologias adequadas à sua necessidade.

Exemplo:

| Serviço          | Tecnologia         |
| ---------------- | ------------------ |
| Usuários         | Java + Spring Boot |
| Pedidos          | Java + Spring Boot |
| Notificações     | Node.js            |
| Análise de dados | Python             |

Essa flexibilidade também aumenta a complexidade de manutenção e padronização.

### 7.4. Independência de dados

Idealmente, cada serviço controla seus próprios dados.

Por exemplo:

```text
Serviço de Usuários
       |
       ▼
Banco de Usuários

Serviço de Pedidos
       |
       ▼
Banco de Pedidos

Serviço de Pagamentos
       |
       ▼
Banco de Pagamentos
```

Um serviço não deve depender de consultas diretas às tabelas internas de outro serviço.

Quando precisa de informações externas, deve utilizar uma interface disponibilizada pelo serviço responsável ou mecanismos de integração.

## 🔄 8. Comunicação entre Microsserviços

Como os microsserviços são aplicações independentes, precisam de mecanismos para trocar informações.

Existem diferentes estratégias.

### 8.1. Comunicação síncrona

Na comunicação síncrona, um serviço realiza uma chamada e aguarda a resposta do outro.

Exemplos:

- HTTP/REST.
- gRPC.

Fluxo:

```text
Serviço de Pedidos
       |
       | HTTP Request
       ▼
Serviço de Pagamentos
       |
       | HTTP Response
       ▼
Serviço de Pedidos
```

Exemplo:

O serviço de pedidos solicita ao serviço de pagamentos a autorização de uma transação.

O serviço de pedidos aguarda a resposta para continuar o processamento.

**Vantagens:**

- Comunicação direta.
- Resposta imediata.
- Facilidade para compreender fluxos simples.

**Desvantagens:**

- Dependência da disponibilidade do serviço chamado.
- Possibilidade de aumento de latência.
- Risco de falhas em cadeia.
- Necessidade de controlar timeouts e tentativas.

### 8.2. Comunicação assíncrona

Na comunicação assíncrona, um serviço envia uma mensagem ou publica um evento sem precisar aguardar que todos os consumidores terminem o processamento.

É comum utilizar mensageria.

Exemplos:

- RabbitMQ.
- Apache Kafka.
- Amazon SQS.

Fluxo:

```text
┌──────────────────┐
│ Serviço de Pedidos│
└────────┬─────────┘
         |
         | Publica evento
         ▼
┌──────────────────┐
│ Message Broker   │
│                  │
│ PedidoCriado     │
└────────┬─────────┘
         |
         ├──────────────┐
         |              |
         ▼              ▼
┌──────────────┐  ┌────────────────┐
│   Estoque    │  │  Notificações  │
│              │  │                │
└──────────────┘  └────────────────┘
```

Nesse exemplo, quando um pedido é criado, o serviço publica um evento chamado `PedidoCriado`.

Outros serviços interessados podem consumir esse evento e executar suas responsabilidades.

**Vantagens:**

- Menor dependência temporal entre serviços.
- Possibilidade de processar tarefas em segundo plano.
- Melhor capacidade de absorver picos de demanda.
- Maior flexibilidade de integração.

**Desvantagens:**

- Maior complexidade de implementação.
- Necessidade de tratar mensagens duplicadas.
- Possibilidade de atraso no processamento.
- Necessidade de monitorar filas e consumidores.

### 8.3. Síncrona vs Assíncrona

| Característica       | Síncrona                                           | Assíncrona                                             |
| -------------------- | -------------------------------------------------- | ------------------------------------------------------ |
| Espera pela resposta | Sim                                                | Não necessariamente                                    |
| Acoplamento temporal | Maior                                              | Menor                                                  |
| Complexidade         | Geralmente menor                                   | Geralmente maior                                       |
| Latência percebida   | Depende da resposta                                | Pode ser menor para o solicitante                      |
| Tecnologia           | REST, gRPC                                         | RabbitMQ, Kafka                                        |
| Uso comum            | Consultas e operações que exigem resposta imediata | Eventos, notificações e processamento em segundo plano |

**Atenção:** comunicação assíncrona não significa necessariamente que o processamento será mais rápido. Significa que o solicitante não precisa aguardar a conclusão do processamento para continuar.

## 🚪 9. API Gateway

API Gateway é um componente que funciona como ponto de entrada para um conjunto de serviços.

Em vez de o frontend conhecer diretamente o endereço de cada microsserviço, ele pode enviar suas requisições para o Gateway.

O Gateway encaminha cada requisição ao serviço responsável.

### 9.1. Exemplo

Imagine que uma aplicação possui:

- Serviço de usuários.
- Serviço de pedidos.
- Serviço de pagamentos.

Sem API Gateway:

```text
Frontend ──────► Serviço de Usuários
Frontend ──────► Serviço de Pedidos
Frontend ──────► Serviço de Pagamentos
```

Com API Gateway:

```text
                 FRONTEND
                     |
                     ▼
              ┌─────────────┐
              │ API GATEWAY │
              └──────┬──────┘
                     |
          ┌──────────┼──────────┐
          |          |          |
          ▼          ▼          ▼
      Usuários    Pedidos   Pagamentos
```

### 9.2. Responsabilidades

Um API Gateway pode oferecer:

- Roteamento de requisições.
- Autenticação e validação de tokens.
- Controle de tráfego.
- Rate limiting.
- Monitoramento.
- Agregação de respostas.
- Aplicação de políticas de segurança.

**Importante:** o Gateway não deve se tornar o lugar onde todas as regras de negócio são implementadas. Sua responsabilidade principal é intermediar e controlar a entrada das requisições.

## 🔎 10. Service Discovery

Em uma arquitetura de microsserviços, os serviços podem ser executados em diferentes máquinas, contêineres e ambientes.

Além disso, suas instâncias podem ser criadas ou removidas dinamicamente.

Como um serviço descobre o endereço de outro?

É aí que entra o Service Discovery.

### 10.1. O problema

Imagine que o serviço de pedidos precisa acessar o serviço de pagamentos.

Se o endereço do serviço de pagamentos mudar frequentemente, manter o endereço fixo no código ou na configuração pode gerar problemas.

### 10.2. Como funciona?

Um mecanismo de Service Discovery mantém informações sobre os serviços disponíveis e seus endereços.

Fluxo simplificado:

```text
Serviço de Pagamentos
          |
          | Registra endereço
          ▼
    Service Registry
          ▲
          |
          | Consulta endereço
          |
Serviço de Pedidos
```

Existem duas abordagens comuns:

- **Client-side discovery:** o próprio cliente consulta o registro e seleciona uma instância.
- **Server-side discovery:** um componente intermediário, como um balanceador ou proxy, encaminha a requisição para uma instância disponível.

Tecnologias relacionadas:

- Netflix Eureka.
- Consul.
- Kubernetes Service Discovery.

## 🗄️ 11. Banco de Dados em Microsserviços

Uma das decisões mais importantes em microsserviços é como organizar a persistência.

Uma recomendação comum é o princípio:

**Database per Service — Banco de Dados por Serviço.**

Isso significa que cada microsserviço possui autonomia sobre os dados que gerencia.

### 11.1. Banco compartilhado

Imagine:

```text
Serviço de Usuários ──┐
                      |
Serviço de Pedidos ───┼──► PostgreSQL
                      |
Serviço de Pagamentos┘
```

Todos os serviços acessam o mesmo banco e podem compartilhar tabelas.

Embora seja possível implementar microsserviços dessa maneira, isso pode gerar acoplamento.

Problemas:

- Serviços dependem do mesmo modelo de dados.
- Alterações no banco podem afetar vários serviços.
- Diferentes serviços podem modificar as mesmas tabelas.
- A autonomia dos serviços diminui.

### 11.2. Banco por serviço

```text
Serviço de Usuários
       |
       ▼
 PostgreSQL

Serviço de Pedidos
       |
       ▼
 PostgreSQL

Serviço de Pagamentos
       |
       ▼
 PostgreSQL
```

Cada serviço controla seus dados e define como outros serviços podem acessá-los.

Isso não exige necessariamente um servidor físico ou uma instância de banco exclusiva para cada serviço. Podem existir bancos ou schemas separados na mesma infraestrutura, desde que as fronteiras de propriedade sejam respeitadas.

### 11.3. Consequência: consistência distribuída

Quando diferentes serviços possuem bancos independentes, uma operação que envolve vários serviços pode não ser concluída dentro de uma única transação ACID tradicional.

Exemplo:

1. Um pedido é criado.
2. O estoque é reservado.
3. O pagamento é processado.
4. O pedido é confirmado.

Se o pagamento falhar depois da reserva do estoque, precisamos executar alguma ação para corrigir o estado do sistema.

Uma abordagem comum é o padrão **Saga**.

### 11.4. Saga Pattern

Saga é um padrão utilizado para coordenar transações que envolvem diferentes serviços.

Cada serviço executa uma transação local e, quando necessário, uma ação compensatória para desfazer os efeitos de uma operação anterior.

Exemplo:

```text
Criar Pedido
     |
     ▼
Reservar Estoque
     |
     ▼
Processar Pagamento
     |
     ├── Sucesso
     |      |
     |      ▼
     |  Confirmar Pedido
     |
     └── Falha
            |
            ▼
      Liberar Estoque
            |
            ▼
      Cancelar Pedido
```

A compensação não é necessariamente um rollback técnico que restaura exatamente o estado anterior. Ela é uma nova operação de negócio que busca corrigir os efeitos de uma etapa anterior.

O padrão Saga é especialmente importante quando precisamos manter a consistência de processos distribuídos.

## ⚖️ 12. Vantagens e Desvantagens dos Microsserviços

### 12.1. Vantagens

**Escalabilidade independente**

É possível aumentar a quantidade de instâncias de um serviço sem precisar escalar todo o sistema.

**Deploy independente**

Cada serviço pode ser atualizado separadamente, desde que suas interfaces permaneçam compatíveis.

**Isolamento de falhas**

Uma falha em determinado serviço pode ser contida sem necessariamente interromper todos os outros.

**Autonomia tecnológica**

Diferentes serviços podem utilizar linguagens, frameworks e bancos de dados distintos.

**Organização por domínio de negócio**

Cada equipe pode ser responsável por um conjunto de capacidades específicas.

**Evolução independente**

Serviços podem evoluir em ritmos diferentes, respeitando os contratos de comunicação.

### 12.2. Desvantagens

**Complexidade operacional**

É necessário administrar vários serviços, ambientes, configurações e implantações.

**Comunicação pela rede**

As chamadas entre serviços podem sofrer atrasos, falhas e indisponibilidade.

**Consistência distribuída**

Operações que envolvem vários bancos exigem estratégias específicas de coordenação.

**Observabilidade mais complexa**

É necessário acompanhar logs, métricas e rastreamentos distribuídos.

**Testes mais complexos**

Além de testar cada serviço, precisamos testar suas integrações e fluxos distribuídos.

**Maior custo de infraestrutura**

Vários serviços podem exigir mais recursos de computação, monitoramento e operação.

**Governança**

É necessário controlar contratos de APIs, versões, segurança e padrões de desenvolvimento.

## ⚔️ 13. Monólito vs Microsserviços

A principal diferença está na forma como as funcionalidades são organizadas e implantadas.

| Critério                 | Monólito                              | Microsserviços                             |
| ------------------------ | ------------------------------------- | ------------------------------------------ |
| Implantação              | Uma unidade                           | Várias unidades independentes              |
| Organização              | Módulos dentro da aplicação           | Serviços independentes                     |
| Comunicação interna      | Chamadas de métodos                   | APIs, mensagens ou outros protocolos       |
| Escalabilidade           | Geralmente da aplicação inteira       | Por serviço                                |
| Banco de dados           | Frequentemente compartilhado          | Idealmente controlado por serviço          |
| Deploy                   | Conjunto                              | Independente                               |
| Complexidade operacional | Geralmente menor                      | Geralmente maior                           |
| Consistência             | Transações locais mais simples        | Pode exigir coordenação distribuída        |
| Testes                   | Mais simples de integrar inicialmente | Exigem testes distribuídos                 |
| Isolamento de falhas     | Menor isolamento entre módulos        | Possibilidade de isolamento entre serviços |
| Infraestrutura           | Mais simples inicialmente             | Mais componentes para administrar          |

### 13.1. Exemplo visual

**Monólito:**

```text
┌────────────────────────────┐
│        APLICAÇÃO           │
│                            │
│  Usuários                  │
│  Produtos                  │
│  Pedidos                   │
│  Pagamentos                │
│  Estoque                   │
│                            │
└──────────────┬─────────────┘
               |
               ▼
           DATABASE
```

**Microsserviços:**

```text
┌─────────────┐    ┌─────────────┐
│  Usuários   │    │  Produtos   │
└──────┬──────┘    └──────┬──────┘
       |                  |
       ▼                  ▼
    DB Usuários       DB Produtos


┌─────────────┐    ┌─────────────┐
│   Pedidos   │    │ Pagamentos  │
└──────┬──────┘    └──────┬──────┘
       |                  |
       ▼                  ▼
    DB Pedidos       DB Pagamentos
```

## 🧱 14. Modular Monolith

O Modular Monolith é uma abordagem que merece atenção especial.

Ele combina:

- Uma única unidade de implantação.
- Módulos com responsabilidades bem definidas.
- Baixo acoplamento entre módulos.
- Alta coesão dentro de cada módulo.
- Interfaces explícitas para comunicação interna.

### 14.1. Por que utilizar?

Imagine que estamos começando um sistema bancário.

Podemos organizar a aplicação em módulos:

```text
banking-system
│
├── customers
│
├── accounts
│
├── transactions
│
├── investments
│
└── notifications
```

Cada módulo possui sua própria organização interna e expõe apenas as operações necessárias aos demais.

Por exemplo, o módulo de investimentos não precisa acessar diretamente as classes internas do módulo de clientes.

Ele pode utilizar uma interface disponibilizada pelo módulo de clientes.

### 14.2. Vantagens

- Simplicidade de implantação.
- Menor complexidade operacional.
- Separação de responsabilidades.
- Facilidade de testes.
- Possibilidade de evoluir os módulos de maneira independente dentro da aplicação.
- Melhor preparação para uma eventual extração de serviços.

### 14.3. Quando utilizar?

É uma alternativa interessante quando:

- O sistema está começando.
- A equipe é pequena ou média.
- Não existe necessidade de escalabilidade independente.
- Queremos manter uma arquitetura organizada.
- Ainda não há justificativa para a complexidade de sistemas distribuídos.

**Uma aplicação bem modularizada pode atender a necessidades complexas sem precisar ser dividida em microsserviços.**

## 📈 15. Escalabilidade

Escalabilidade é a capacidade de um sistema suportar o crescimento da demanda.

Existem duas abordagens principais.

### 15.1. Escalabilidade vertical

Consiste em aumentar os recursos de uma máquina.

Exemplos:

- Mais memória RAM.
- Mais CPU.
- Mais armazenamento.

```text
Servidor
  |
  ├── 4 GB RAM
  ├── 2 CPUs
  |
  ▼
Aumentar recursos
  |
  ▼
Servidor
  |
  ├── 16 GB RAM
  ├── 8 CPUs
```

É uma estratégia relativamente simples, mas limitada pela capacidade do hardware.

### 15.2. Escalabilidade horizontal

Consiste em adicionar novas instâncias da aplicação.

```text
              LOAD BALANCER
                    |
          ┌─────────┼─────────┐
          |         |         |
          ▼         ▼         ▼
       Servidor  Servidor  Servidor
          1         2         3
```

Um balanceador de carga distribui as requisições entre as instâncias disponíveis.

### 15.3. Escalabilidade nas arquiteturas

**Monólito:**

Podemos executar várias instâncias da mesma aplicação, mas cada instância normalmente contém todos os módulos.

**Microsserviços:**

Podemos aumentar somente as instâncias do serviço que precisa de mais capacidade.

Exemplo:

Se o serviço de pagamentos recebe muito mais requisições do que o serviço de usuários, podemos escalar pagamentos independentemente.

**Importante:** microsserviços não são automaticamente mais escaláveis. É necessário projetar, configurar e operar corretamente a infraestrutura.

## 🛡️ 16. Resiliência e Tolerância a Falhas

Em sistemas distribuídos, falhas de rede, indisponibilidade de serviços e atrasos são situações esperadas.

Por isso, precisamos projetar mecanismos de resiliência.

### 16.1. Timeout

Define o tempo máximo que uma aplicação espera por uma resposta.

Sem timeout, uma requisição pode ficar aguardando indefinidamente ou por um período excessivo.

### 16.2. Retry

Permite tentar novamente uma operação quando ocorre uma falha temporária.

Entretanto, deve ser utilizado com cuidado para evitar sobrecarga e operações duplicadas.

### 16.3. Circuit Breaker

É um padrão que impede chamadas repetidas a um serviço que apresenta falhas persistentes.

Possui três estados comuns:

| Estado    | Comportamento                                                 |
| --------- | ------------------------------------------------------------- |
| Closed    | Permite as chamadas normalmente.                              |
| Open      | Bloqueia temporariamente as chamadas.                         |
| Half-Open | Permite algumas chamadas de teste para verificar recuperação. |

Exemplo:

Se o serviço de pagamentos estiver indisponível, o Circuit Breaker pode interromper temporariamente as chamadas feitas a ele, evitando sobrecarregar o serviço.

### 16.4. Bulkhead

É um padrão que isola recursos para evitar que a falha ou sobrecarga de uma parte do sistema comprometa as demais.

Exemplo: separar pools de conexões ou limites de concorrência para diferentes integrações.

### 16.5. Idempotência

Uma operação idempotente pode ser repetida sem produzir efeitos adicionais indesejados.

Isso é importante em sistemas distribuídos, porque uma requisição pode ser processada pelo servidor mesmo quando a resposta não chega ao cliente.

Exemplo:

Um cliente realiza uma transferência, mas perde a conexão antes de receber a resposta.

Se tentar novamente sem controle, pode gerar uma segunda transferência.

Uma chave de idempotência pode permitir reconhecer que aquela operação já foi processada.

## 🚀 17. Deploy e Infraestrutura

Uma diferença importante entre monólitos e microsserviços está na implantação.

### 17.1. Deploy de um monólito

Uma aplicação Spring Boot pode gerar um único arquivo JAR.

Exemplo:

```bash
mvn clean package
```

Execução:

```bash
java -jar target/aplicacao.jar
```

A aplicação pode ser empacotada em um contêiner Docker.

```dockerfile
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/aplicacao.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
```

### 17.2. Deploy de microsserviços

Em uma arquitetura de microsserviços, cada serviço pode possuir:

- Seu próprio código.
- Seu próprio processo.
- Seu próprio pipeline.
- Sua própria imagem Docker.
- Suas próprias configurações.
- Seu próprio ciclo de implantação.

Exemplo:

```text
Sistema
│
├── Serviço Usuários
│   ├── Dockerfile
│   └── Pipeline
│
├── Serviço Pedidos
│   ├── Dockerfile
│   └── Pipeline
│
├── Serviço Pagamentos
│   ├── Dockerfile
│   └── Pipeline
│
└── Serviço Notificações
    ├── Dockerfile
    └── Pipeline
```

### 17.3. Docker e Kubernetes

**Docker**

Permite empacotar aplicações e suas dependências em contêineres.

**Kubernetes**

É uma plataforma de orquestração de contêineres.

Pode ajudar a:

- Gerenciar múltiplas instâncias.
- Realizar escalabilidade.
- Distribuir tráfego.
- Reiniciar contêineres com falhas.
- Gerenciar configurações.
- Realizar atualizações controladas.

Não é obrigatório utilizar Kubernetes para desenvolver microsserviços. Ele se torna relevante quando a complexidade operacional justifica sua adoção.

## ☕ 18. Microsserviços com Java e Spring Boot

O ecossistema Java oferece diversas tecnologias para desenvolver aplicações distribuídas.

### 18.1. Spring Boot

Spring Boot facilita a criação de aplicações Java independentes, incluindo APIs REST.

É possível criar um projeto Spring Boot para cada microsserviço.

Exemplo:

```text
sistema/
│
├── usuario-service/
│
├── pedido-service/
│
├── pagamento-service/
│
└── notificacao-service/
```

Cada projeto pode possuir:

- Controllers.
- Services.
- Repositories.
- DTOs.
- Entidades.
- Configurações próprias.

### 18.2. Spring Cloud

Spring Cloud oferece ferramentas para implementar padrões comuns em sistemas distribuídos.

Alguns componentes conhecidos:

| Tecnologia                   | Finalidade                      |
| ---------------------------- | ------------------------------- |
| Spring Cloud Gateway         | API Gateway.                    |
| Spring Cloud Netflix Eureka  | Service Discovery.              |
| Spring Cloud Config          | Configuração centralizada.      |
| Spring Cloud Circuit Breaker | Abstração para Circuit Breaker. |
| Spring Cloud OpenFeign       | Cliente HTTP declarativo.       |

**Atenção:** a compatibilidade entre versões do Spring Boot e Spring Cloud deve ser verificada na documentação oficial antes de adicionar as dependências.

### 18.3. Comunicação REST com OpenFeign

O OpenFeign permite declarar clientes HTTP utilizando interfaces Java.

Exemplo conceitual:

```java
@FeignClient(name = "pagamento-service")
public interface PagamentoClient {

    @PostMapping("/pagamentos")
    PagamentoResponse processar(
        @RequestBody PagamentoRequest request
    );
}
```

Dessa forma, um serviço pode consumir uma API de outro serviço sem precisar implementar manualmente toda a comunicação HTTP.

O exemplo pressupõe que a descoberta e a configuração do serviço estejam corretamente configuradas.

### 18.4. Mensageria com Spring

Spring também oferece integrações com tecnologias de mensageria.

Exemplo conceitual com RabbitMQ:

```java
@Service
public class PedidoPublisher {

    private final RabbitTemplate rabbitTemplate;

    public PedidoPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publicar(PedidoCriadoEvent evento) {
        rabbitTemplate.convertAndSend(
            "pedidos.exchange",
            "pedido.criado",
            evento
        );
    }
}
```

O serviço publica um evento, e outros serviços podem consumi-lo.

## 🏦 19. Exemplo Prático: Sistema Bancário

Vamos comparar como um sistema bancário poderia ser implementado nas duas arquiteturas.

### 19.1. Utilizando Monólito

O sistema possui módulos internos:

```text
Banking Application
│
├── Clientes
├── Contas
├── Transferências
├── Investimentos
├── Pagamentos
└── Notificações
```

Uma transferência pode ser processada por chamadas internas:

```text
TransferenciaService
       |
       ▼
Validar Conta de Origem
       |
       ▼
Validar Saldo
       |
       ▼
Debitar Conta de Origem
       |
       ▼
Creditar Conta de Destino
       |
       ▼
Registrar Transferência
```

Se as operações utilizarem o mesmo banco e uma transação local, podemos garantir que o débito e o crédito sejam confirmados ou revertidos conjuntamente.

### 19.2. Utilizando Microsserviços

O sistema pode ser dividido em:

```text
Banking System
│
├── Cliente Service
│
├── Conta Service
│
├── Transferência Service
│
├── Investimento Service
│
├── Pagamento Service
│
└── Notificação Service
```

Uma transferência pode envolver comunicação entre serviços:

```text
         API Gateway
              |
              ▼
    Transferência Service
              |
              ▼
         Conta Service
              |
              ▼
       Verificar Saldo
              |
              ▼
       Processar Operação
              |
              ▼
        Publicar Evento
              |
        ┌─────┴─────────┐
        |               |
        ▼               ▼
  Notificação       Auditoria
   Service           Service
```

Essa arquitetura permite separar responsabilidades e escalar serviços independentemente.

Entretanto, uma operação financeira exige cuidados adicionais:

- Consistência dos saldos.
- Atomicidade das operações.
- Idempotência.
- Controle de concorrência.
- Auditoria.
- Tratamento de falhas.
- Segurança.
- Reconciliação de operações.

**Importante:** dividir uma transferência bancária entre serviços não torna a operação automaticamente mais segura ou consistente. A arquitetura distribuída exige mecanismos explícitos para preservar as regras financeiras.

## 🎯 20. Quando Utilizar Cada Arquitetura?

### 20.1. Quando utilizar Monólito?

É uma boa escolha quando:

- O projeto está começando.
- O domínio ainda não é totalmente conhecido.
- A equipe é pequena.
- A infraestrutura precisa ser simples.
- O sistema não exige escalabilidade independente.
- A velocidade de desenvolvimento é prioritária.
- Não existe necessidade concreta de distribuir os serviços.

### 20.2. Quando utilizar Microsserviços?

Pode ser uma boa escolha quando:

- O sistema possui domínios de negócio bem definidos.
- Diferentes partes possuem demandas de escala muito distintas.
- Equipes precisam desenvolver e implantar serviços independentemente.
- Existem requisitos específicos de isolamento.
- A organização possui maturidade operacional.
- Existe infraestrutura para monitoramento, observabilidade e automação.

### 20.3. Uma decisão importante

Não devemos adotar microsserviços apenas porque são considerados modernos ou utilizados por grandes empresas.

A divisão de um sistema em serviços independentes traz benefícios, mas também introduz complexidade.

É importante avaliar se os problemas que queremos resolver realmente justificam essa complexidade.

**Uma aplicação monolítica bem projetada pode ser melhor do que uma arquitetura de microsserviços mal planejada.**

## 🧠 21. Boas Práticas

### 21.1. Para Monólitos

- Organize o código em módulos.
- Evite dependências circulares.
- Separe as responsabilidades.
- Utilize interfaces quando fizer sentido.
- Mantenha regras de negócio fora dos Controllers.
- Evite compartilhar detalhes internos desnecessariamente.
- Utilize testes unitários e de integração.
- Considere uma arquitetura modular para sistemas em crescimento.

### 21.2. Para Microsserviços

- Defina limites claros de responsabilidade.
- Evite dividir serviços em unidades excessivamente pequenas.
- Mantenha a propriedade dos dados por serviço.
- Defina contratos de comunicação estáveis.
- Utilize timeouts e mecanismos de resiliência.
- Implemente observabilidade distribuída.
- Utilize logs estruturados, métricas e tracing.
- Trate duplicidade de mensagens.
- Planeje a consistência entre serviços.
- Automatize build, testes e deploy.
- Proteja as comunicações entre serviços.

### 21.3. Conceitos importantes para aprofundar

Ao estudar microsserviços, é interessante conhecer também:

| Conceito                  | Finalidade                                          |
| ------------------------- | --------------------------------------------------- |
| DDD                       | Modelar o domínio e delimitar contextos de negócio. |
| Bounded Context           | Definir fronteiras de um modelo de domínio.         |
| Saga                      | Coordenar transações distribuídas.                  |
| CQRS                      | Separar modelos de leitura e escrita.               |
| Event-Driven Architecture | Organizar a comunicação baseada em eventos.         |
| API Gateway               | Centralizar a entrada das requisições.              |
| Service Discovery         | Descobrir instâncias de serviços.                   |
| Circuit Breaker           | Evitar chamadas repetidas a serviços com falhas.    |
| Distributed Tracing       | Acompanhar requisições entre diferentes serviços.   |
| Containerização           | Empacotar aplicações e dependências.                |

---

## 📚 22. Resumo

| Conceito                  | Definição                                                      |
| ------------------------- | -------------------------------------------------------------- |
| Arquitetura de Software   | Organização estrutural de um sistema.                          |
| Monólito                  | Aplicação implantada como uma única unidade.                   |
| Monólito Modular          | Monólito organizado em módulos independentes internamente.     |
| Microsserviços            | Serviços independentes organizados por capacidades de negócio. |
| API Gateway               | Ponto de entrada para serviços.                                |
| Service Discovery         | Mecanismo para descobrir serviços disponíveis.                 |
| Database per Service      | Cada serviço controla seus próprios dados.                     |
| Mensageria                | Comunicação baseada em mensagens.                              |
| Saga                      | Coordenação de transações distribuídas.                        |
| Circuit Breaker           | Proteção contra falhas persistentes em serviços externos.      |
| Escalabilidade Vertical   | Aumentar recursos de uma máquina.                              |
| Escalabilidade Horizontal | Adicionar instâncias.                                          |
| Docker                    | Plataforma para construção e execução de contêineres.          |
| Kubernetes                | Plataforma de orquestração de contêineres.                     |

### Diferença fundamental

**Monólito:**

As funcionalidades são organizadas dentro de uma aplicação que é implantada como uma unidade.

**Microsserviços:**

As funcionalidades são distribuídas entre serviços independentes, que podem ser implantados e escalados separadamente.

**Modular Monolith:**

É uma alternativa intermediária: mantém a simplicidade de implantação de um monólito, mas organiza o código em módulos com fronteiras bem definidas.

---

## 📝 23. Exercícios

### Exercícios conceituais

1. O que é arquitetura de software?
2. O que caracteriza uma aplicação monolítica?
3. Um monólito necessariamente possui código desorganizado? Justifique.
4. Qual é a diferença entre monólito tradicional e monólito modular?
5. O que são microsserviços?
6. Quais características definem um microsserviço?
7. Qual é a diferença entre comunicação síncrona e assíncrona?
8. O que é um API Gateway?
9. Qual é a finalidade do Service Discovery?
10. O que significa Database per Service?
11. Por que compartilhar tabelas entre microsserviços pode gerar acoplamento?
12. O que é o padrão Saga?
13. Qual é a diferença entre escalabilidade vertical e horizontal?
14. O que é Circuit Breaker?
15. Por que microsserviços podem apresentar maior complexidade operacional?
16. O que é um Modular Monolith?
17. É possível escalar horizontalmente uma aplicação monolítica?
18. Microsserviços são sempre a melhor escolha para sistemas grandes? Justifique.

### Exercícios práticos

**1. Escolha arquitetural**

Imagine que você precisa desenvolver um sistema de gerenciamento de tarefas para uma pequena empresa.

O sistema possui:

- Usuários.
- Tarefas.
- Projetos.
- Relatórios.

Qual arquitetura você utilizaria inicialmente? Justifique.

**2. Identificação de microsserviços**

Imagine um comércio eletrônico com:

- Cadastro de usuários.
- Catálogo de produtos.
- Pedidos.
- Pagamentos.
- Estoque.
- Notificações.

Proponha uma divisão em microsserviços e descreva a responsabilidade de cada um.

**3. Comunicação**

Um serviço de pedidos precisa solicitar o processamento de um pagamento.

Explique quando seria interessante utilizar comunicação síncrona e quando seria interessante utilizar comunicação assíncrona.

**4. Consistência**

Imagine o seguinte cenário:

1. Um pedido foi criado.
2. O estoque foi reservado.
3. O pagamento falhou.

Como você poderia utilizar Saga para tratar essa situação?

**5. Projeto arquitetural**

Desenhe duas versões de um sistema bancário:

- Uma utilizando arquitetura monolítica.
- Outra utilizando arquitetura de microsserviços.

Identifique os componentes, suas responsabilidades, os mecanismos de comunicação e a persistência dos dados.

---

## 📖 24. Referências

- [Martin Fowler — Microservices](https://martinfowler.com/articles/microservices.html)
- [Martin Fowler — MonolithFirst](https://martinfowler.com/bliki/MonolithFirst.html)
- [Martin Fowler — Monolith](https://martinfowler.com/bliki/Monolith.html)
- [Martin Fowler — Microservice Trade-Offs](https://martinfowler.com/articles/microservice-trade-offs.html)
- [Microsoft — Microservices Architecture](https://learn.microsoft.com/en-us/dotnet/architecture/microservices/)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/index.html)
- [Spring Cloud Documentation](https://docs.spring.io/spring-cloud/reference/)
- [Docker Documentation](https://docs.docker.com/)
- [Kubernetes Documentation](https://kubernetes.io/docs/home/)

---

**Fim do material — Monólitos e Microsserviços.**

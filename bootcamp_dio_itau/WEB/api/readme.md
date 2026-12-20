# 🔌 APIs — Fundamentos e Desenvolvimento

## 📑 Sumário

1. [Introdução](#-1-introdução)
2. [O que é uma API?](#-2-o-que-é-uma-api)
3. [Como uma API funciona?](#-3-como-uma-api-funciona)
4. [Tipos de APIs](#-4-tipos-de-apis)
5. [API vs REST vs RESTful](#-5-api-vs-rest-vs-restful)
6. [Estrutura de uma API REST](#-6-estrutura-de-uma-api-rest)
7. [Endpoints e Recursos](#-7-endpoints-e-recursos)
8. [Métodos HTTP](#-8-métodos-http)
9. [Parâmetros HTTP](#-9-parâmetros-http)
10. [Status HTTP](#-10-status-http)
11. [Headers e Body](#-11-headers-e-body)
12. [JSON e Serialização](#-12-json-e-serialização)
13. [CRUD e APIs](#-13-crud-e-apis)
14. [Construindo uma API com Spring Boot](#-14-construindo-uma-api-com-spring-boot)
15. [DTOs](#-15-dtos)
16. [Validação de Dados](#-16-validação-de-dados)
17. [Tratamento de Exceções](#-17-tratamento-de-exceções)
18. [Documentação de APIs](#-18-documentação-de-apis)
19. [Consumindo APIs](#-19-consumindo-apis)
20. [Autenticação e Autorização](#-20-autenticação-e-autorização)
21. [CORS](#-21-cors)
22. [Versionamento de APIs](#-22-versionamento-de-apis)
23. [Boas Práticas](#-23-boas-práticas)
24. [Resumo](#-24-resumo)
25. [Exercícios](#-25-exercícios)
26. [Referências](#-26-referências)

---

## 🌐 1. Introdução

No desenvolvimento de aplicações modernas, dificilmente um sistema funciona completamente isolado.

Uma aplicação frontend precisa consultar informações de um servidor. Um sistema bancário pode precisar consultar serviços de pagamento. Uma aplicação mobile pode consumir os mesmos dados utilizados por uma aplicação Web.

Para permitir essa comunicação, utilizamos APIs.

APIs estão presentes em:

- Aplicações Web.
- Aplicações mobile.
- Sistemas bancários.
- Integrações entre empresas.
- Microsserviços.
- Plataformas de pagamento.
- Serviços de autenticação.
- Sistemas de consulta de dados.

Compreender APIs é essencial para desenvolver aplicações que se comuniquem com outros sistemas.

## 🔌 2. O que é uma API?

API significa **Application Programming Interface**, ou Interface de Programação de Aplicações.

Uma API é uma interface que define como um software pode interagir com outro.

Ela disponibiliza operações, contratos e regras que permitem que diferentes aplicações utilizem funcionalidades ou dados sem precisar conhecer todos os detalhes internos da implementação.

### 2.1. Analogia

Imagine um restaurante:

- O cliente representa a aplicação que deseja realizar uma operação.
- O cardápio representa as operações disponíveis.
- O garçom representa a interface de comunicação.
- A cozinha representa o sistema responsável pelo processamento.

O cliente não precisa conhecer como os alimentos são preparados. Ele apenas escolhe uma opção disponível e faz o pedido.

Da mesma forma, uma aplicação não precisa conhecer toda a implementação interna de outro sistema. Ela precisa conhecer a interface disponibilizada pela API.

### 2.2. Exemplo prático

Imagine uma aplicação bancária que precisa consultar o saldo de uma conta.

O frontend não precisa acessar diretamente o banco de dados.

Ele pode realizar uma requisição para uma API:

```http
GET /contas/10/saldo
```

O backend processa a solicitação e retorna:

```json
{
  "contaId": 10,
  "saldo": 1500.50
}
```

A API define como a operação deve ser solicitada e qual resposta será disponibilizada.

### 2.3. Características de uma API

Uma API pode definir:

- Operações disponíveis.
- Parâmetros necessários.
- Formatos de entrada.
- Formatos de saída.
- Regras de autenticação.
- Códigos de resposta.
- Tratamento de erros.
- Restrições de acesso.

**Importante:** API é um conceito mais amplo que API Web. Uma API também pode existir dentro de uma biblioteca, framework, sistema operacional ou aplicação local, sem necessariamente utilizar HTTP.

Neste material, o foco será nas APIs Web.

## 🔄 3. Como uma API funciona?

Uma API Web permite que aplicações se comuniquem por meio de uma rede, geralmente utilizando HTTP ou HTTPS.

O funcionamento segue o modelo de requisição e resposta (*Request-Response*).

### 3.1. Fluxo de comunicação

```text
┌──────────────────────┐
│       CLIENTE        │
│                      │
│  React / Angular     │
│  Aplicativo Mobile   │
└──────────┬───────────┘
           |
           | Requisição HTTP
           ▼
┌──────────────────────┐
│         API          │
│                      │
│   Java + Spring Boot │
│                      │
│  Recebe a requisição │
│  Valida os dados     │
│  Executa regras      │
└──────────┬───────────┘
           |
           | Consulta
           ▼
┌──────────────────────┐
│     BANCO DE DADOS   │
│                      │
│      PostgreSQL      │
└──────────┬───────────┘
           |
           | Resultado
           ▼
┌──────────────────────┐
│         API          │
│                      │
│  Processa a resposta │
└──────────┬───────────┘
           |
           | Resposta HTTP
           ▼
┌──────────────────────┐
│       CLIENTE        │
│                      │
│  Apresenta os dados  │
└──────────────────────┘
```

### 3.2. Exemplo

Imagine que um frontend precisa cadastrar um usuário.

**1. O frontend envia uma requisição:**

```http
POST /usuarios
Content-Type: application/json
```

Body:

```json
{
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

**2. A API recebe a requisição.**

O backend interpreta o JSON e transforma os dados em um objeto Java.

**3. A API executa as validações.**

Verifica se o nome está preenchido, se o e-mail é válido e se as regras de negócio são atendidas.

**4. A API persiste os dados.**

O Repository realiza a operação no banco de dados.

**5. A API devolve uma resposta.**

```http
HTTP/1.1 201 Created
Content-Type: application/json
```

```json
{
  "id": 1,
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

**6. O frontend recebe a resposta.**

A interface pode apresentar uma mensagem de sucesso e atualizar os dados exibidos.

## 🧩 4. Tipos de APIs

Existem diferentes estilos e tecnologias para disponibilizar APIs.

### 4.1. REST

REST (*Representational State Transfer*) é um estilo arquitetural para sistemas distribuídos.

Utiliza recursos identificados por URIs e uma interface uniforme de comunicação.

É bastante utilizado em aplicações Web.

Exemplo:

```http
GET /usuarios/10
```

### 4.2. SOAP

SOAP (*Simple Object Access Protocol*) é um protocolo de comunicação baseado em mensagens estruturadas, normalmente representadas em XML.

É encontrado em integrações corporativas e sistemas legados.

Exemplo simplificado:

```xml
<soap:Envelope>
    <soap:Body>
        <ConsultarUsuario>
            <id>10</id>
        </ConsultarUsuario>
    </soap:Body>
</soap:Envelope>
```

### 4.3. GraphQL

GraphQL é uma linguagem de consulta e um ambiente de execução para APIs.

Permite que o cliente solicite exatamente os campos de que precisa.

Exemplo:

```graphql
query {
    usuario(id: 10) {
        nome
        email
    }
}
```

O servidor pode retornar:

```json
{
  "data": {
    "usuario": {
      "nome": "Ernesto",
      "email": "ernesto@email.com"
    }
  }
}
```

### 4.4. gRPC

gRPC é um framework de comunicação remota que utiliza Protocol Buffers como formato de definição e serialização de mensagens, normalmente sobre HTTP/2.

É bastante utilizado na comunicação entre serviços.

Exemplo conceitual de definição:

```protobuf
service UsuarioService {
    rpc BuscarUsuario (UsuarioRequest)
        returns (UsuarioResponse);
}
```

### 4.5. Comparação

| Tecnologia | Característica | Uso comum |
|---|---|---|
| REST | Recursos e métodos HTTP | Aplicações Web e mobile |
| SOAP | Mensagens estruturadas em XML | Integrações corporativas |
| GraphQL | Consultas flexíveis | Aplicações com necessidades variadas de dados |
| gRPC | Comunicação eficiente baseada em RPC | Comunicação entre serviços |

**Importante:** essas tecnologias não são necessariamente concorrentes diretas em todos os cenários. Cada uma resolve necessidades diferentes.

## 🏛️ 5. API vs REST vs RESTful

É importante não confundir esses conceitos.

| Conceito | Significado |
|---|---|
| API | Interface que permite a comunicação entre softwares. |
| REST | Estilo arquitetural para sistemas distribuídos. |
| RESTful | Termo utilizado para descrever uma API que segue os princípios e restrições do REST. |

Uma API pode utilizar HTTP sem ser RESTful.

Por exemplo, uma API pode utilizar apenas um endpoint:

```http
POST /executarOperacao
```

E receber no corpo:

```json
{
  "acao": "buscarUsuario",
  "id": 10
}
```

Ela utiliza HTTP, mas não necessariamente segue a organização orientada a recursos característica de uma API REST.

## 🧱 6. Estrutura de uma API REST

REST define um conjunto de princípios e restrições arquiteturais.

Os principais são:

### 6.1. Client-Server

O cliente e o servidor possuem responsabilidades separadas.

- Cliente: interface e interação com o usuário.
- Servidor: processamento e regras de negócio.

Essa separação permite que diferentes clientes consumam a mesma API.

### 6.2. Stateless

Cada requisição deve conter as informações necessárias para ser compreendida e processada.

O servidor não deve depender de um contexto de comunicação mantido automaticamente entre requisições.

Isso não impede a utilização de sessões, cookies ou tokens. Significa que a comunicação deve respeitar a restrição stateless do REST.

### 6.3. Cache

As respostas podem indicar se podem ser armazenadas em cache.

Isso pode reduzir requisições desnecessárias e melhorar o desempenho.

Exemplo:

```http
Cache-Control: max-age=3600
```

### 6.4. Interface uniforme

A comunicação deve seguir uma interface consistente.

Em APIs REST, isso envolve:

- Identificação dos recursos.
- Manipulação dos recursos por representações.
- Mensagens autodescritivas.
- Utilização dos métodos HTTP de acordo com sua semântica.

### 6.5. Layered System

A arquitetura pode possuir diferentes camadas intermediárias.

Exemplos:

- API Gateway.
- Proxy.
- Load Balancer.
- Servidores intermediários.

O cliente não precisa conhecer todos os componentes envolvidos na comunicação.

### 6.6. Code on Demand

É uma restrição opcional do REST.

Permite que o servidor envie código executável ao cliente, ampliando suas funcionalidades.

Não é comum precisar utilizar esse princípio para desenvolver APIs REST convencionais.

## 🔗 7. Endpoints e Recursos

Um endpoint é um endereço específico disponibilizado por uma API para acessar uma operação ou recurso.

Exemplo:

```text
https://api.exemplo.com/usuarios/10
```

Podemos identificar:

| Parte | Significado |
|---|---|
| `https` | Protocolo |
| `api.exemplo.com` | Domínio |
| `/usuarios/10` | Caminho do recurso |

### 7.1. Recursos

Em APIs REST, trabalhamos principalmente com recursos.

Exemplos:

- Usuários.
- Produtos.
- Pedidos.
- Contas.
- Transações.

Cada recurso é identificado por uma URI.

Exemplo:

```http
GET /usuarios
GET /usuarios/10
GET /produtos
GET /produtos/20
GET /pedidos/100
```

### 7.2. Organização dos endpoints

Uma boa prática é utilizar substantivos para representar recursos.

Preferível:

```http
GET /usuarios
POST /usuarios
DELETE /usuarios/10
```

Evite, em APIs orientadas a recursos:

```http
GET /buscarUsuarios
POST /criarUsuario
POST /deletarUsuario/10
```

A operação normalmente é expressa pelo método HTTP, enquanto o caminho identifica o recurso.

### 7.3. Relacionamento entre recursos

Podemos representar recursos relacionados por caminhos hierárquicos.

Exemplo:

```http
GET /usuarios/10/pedidos
```

Consulta os pedidos associados ao usuário 10.

Outro exemplo:

```http
GET /pedidos/100/itens
```

Consulta os itens do pedido 100.

Essa organização deve ser utilizada quando representar adequadamente a relação entre os recursos.

## 📡 8. Métodos HTTP

Os métodos HTTP indicam a intenção da operação realizada sobre um recurso.

| Método | Finalidade | Exemplo |
|---|---|---|
| GET | Consultar | Buscar usuários |
| POST | Criar ou processar uma operação | Cadastrar usuário |
| PUT | Substituir um recurso | Atualizar usuário |
| PATCH | Atualizar parcialmente | Alterar e-mail |
| DELETE | Excluir | Remover usuário |
| HEAD | Consultar apenas os metadados da resposta | Verificar recurso |
| OPTIONS | Consultar opções de comunicação | Verificar métodos permitidos |

### 8.1. GET

Consulta um recurso.

```http
GET /usuarios/10
```

Resposta:

```json
{
  "id": 10,
  "nome": "Ernesto"
}
```

O GET deve ser seguro, ou seja, não deve solicitar alterações no estado do recurso no servidor.

### 8.2. POST

Envia dados para processamento ou criação de recursos.

```http
POST /usuarios
```

Body:

```json
{
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

Resposta comum:

```http
201 Created
```

### 8.3. PUT

Substitui a representação de um recurso.

```http
PUT /usuarios/10
```

Body:

```json
{
  "nome": "Ernesto Dalva",
  "email": "ernesto@email.com"
}
```

### 8.4. PATCH

Realiza uma atualização parcial.

```http
PATCH /usuarios/10
```

Body:

```json
{
  "nome": "Ernesto Dalva"
}
```

### 8.5. DELETE

Solicita a remoção de um recurso.

```http
DELETE /usuarios/10
```

Resposta possível:

```http
204 No Content
```

### 8.6. Segurança e idempotência

Essas propriedades são importantes para compreender a semântica dos métodos HTTP.

**Método seguro:** não solicita alteração do estado do recurso no servidor.

**Método idempotente:** executar a mesma requisição uma ou várias vezes produz o mesmo efeito pretendido no servidor.

| Método | Seguro? | Idempotente? |
|---|---|---|
| GET | Sim | Sim |
| HEAD | Sim | Sim |
| OPTIONS | Sim | Sim |
| POST | Não | Não, em geral |
| PUT | Não | Sim |
| PATCH | Não | Depende da operação |
| DELETE | Não | Sim |

Um DELETE pode retornar 404 em uma segunda execução porque o recurso já foi removido, mas continua sendo idempotente quanto ao efeito pretendido.

## 🔎 9. Parâmetros HTTP

As APIs podem receber informações por diferentes partes da requisição.

Os principais tipos de parâmetros são:

- Path Parameters.
- Query Parameters.
- Headers.
- Request Body.

### 9.1. Path Parameters

São parâmetros presentes no caminho da URL.

Exemplo:

```http
GET /usuarios/10
```

Nesse caso:

```text
10 = ID do usuário
```

No Spring Boot:

```java
@GetMapping("/{id}")
public Usuario buscar(@PathVariable Long id) {
    return usuarioService.buscar(id);
}
```

O `@PathVariable` captura o valor presente no caminho.

### 9.2. Query Parameters

São parâmetros enviados após o caractere `?`.

Exemplo:

```http
GET /usuarios?nome=Ernesto&ativo=true
```

Podemos utilizar esses parâmetros para:

- Filtragem.
- Paginação.
- Ordenação.
- Pesquisa.

No Spring Boot:

```java
@GetMapping
public List<Usuario> listar(
    @RequestParam(required = false) String nome,
    @RequestParam(required = false) Boolean ativo
) {
    return usuarioService.listar(nome, ativo);
}
```

### 9.3. Headers

São metadados enviados junto à requisição.

Exemplo:

```http
Authorization: Bearer token_exemplo
Content-Type: application/json
```

No Spring Boot:

```java
@GetMapping("/perfil")
public Usuario perfil(
    @RequestHeader("Authorization") String authorization
) {
    // Processamento
}
```

### 9.4. Request Body

É o conteúdo enviado no corpo da requisição.

Exemplo:

```json
{
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

No Spring Boot:

```java
@PostMapping
public Usuario criar(@RequestBody Usuario usuario) {
    return usuarioService.criar(usuario);
}
```

### 9.5. Comparação

| Tipo | Localização | Uso comum |
|---|---|---|
| Path | Caminho da URL | Identificar recursos |
| Query | Após `?` na URL | Filtros e paginação |
| Header | Cabeçalho HTTP | Autenticação e metadados |
| Body | Corpo HTTP | Enviar dados |

## 📊 10. Status HTTP

Os códigos de status informam o resultado de uma requisição.

| Categoria | Faixa | Significado |
|---|---|---|
| 1xx | 100–199 | Informações |
| 2xx | 200–299 | Sucesso |
| 3xx | 300–399 | Redirecionamento |
| 4xx | 400–499 | Erro do cliente |
| 5xx | 500–599 | Erro do servidor |

### 10.1. Principais códigos

| Código | Significado | Exemplo |
|---|---|---|
| 200 | OK | Consulta realizada |
| 201 | Created | Usuário criado |
| 202 | Accepted | Solicitação aceita para processamento |
| 204 | No Content | Operação sem conteúdo de resposta |
| 301 | Moved Permanently | Redirecionamento permanente |
| 302 | Found | Redirecionamento temporário |
| 400 | Bad Request | Requisição inválida |
| 401 | Unauthorized | Credenciais ausentes ou inválidas |
| 403 | Forbidden | Acesso não permitido |
| 404 | Not Found | Recurso não encontrado |
| 405 | Method Not Allowed | Método não permitido |
| 409 | Conflict | Conflito com o estado atual |
| 415 | Unsupported Media Type | Tipo de conteúdo não suportado |
| 422 | Unprocessable Content | Conteúdo semanticamente inválido |
| 429 | Too Many Requests | Muitas requisições |
| 500 | Internal Server Error | Erro interno |
| 502 | Bad Gateway | Resposta inválida de um servidor intermediário |
| 503 | Service Unavailable | Serviço indisponível |

### 10.2. Diferença entre 401 e 403

- **401:** a requisição não possui autenticação válida.
- **403:** o servidor recusou a operação por falta de autorização ou por outra restrição de acesso.

Exemplo:

Um usuário está autenticado, mas não possui permissão para acessar uma funcionalidade administrativa.

Nesse caso, uma resposta 403 pode ser apropriada.

## 🧾 11. Headers e Body

Uma requisição HTTP possui diferentes partes.

Exemplo:

```http
POST /usuarios HTTP/1.1
Host: api.exemplo.com
Content-Type: application/json
Accept: application/json
Authorization: Bearer token_exemplo

{
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

### 11.1. Headers importantes

| Header | Finalidade |
|---|---|
| Content-Type | Formato do conteúdo enviado |
| Accept | Formatos de resposta aceitos |
| Authorization | Informações de autenticação |
| Cache-Control | Instruções de cache |
| Cookie | Envio de cookies |
| Origin | Origem da requisição |
| Location | Identifica um recurso relacionado à resposta, frequentemente após criação |

### 11.2. Content-Type

Indica o tipo de mídia do conteúdo enviado.

Exemplo:

```http
Content-Type: application/json
```

Outros exemplos:

| Content-Type | Utilização |
|---|---|
| application/json | JSON |
| application/xml | XML |
| text/plain | Texto simples |
| text/html | HTML |
| multipart/form-data | Envio de formulários e arquivos |

### 11.3. Accept

Indica os formatos de resposta que o cliente aceita.

Exemplo:

```http
Accept: application/json
```

**Diferença:**

- `Content-Type`: informa o formato do conteúdo presente na mensagem.
- `Accept`: informa os formatos que o cliente aceita receber.

## 📦 12. JSON e Serialização

JSON (*JavaScript Object Notation*) é um formato textual utilizado para representar e transportar dados.

É bastante utilizado em APIs REST.

Exemplo:

```json
{
  "id": 10,
  "nome": "Ernesto",
  "idade": 22,
  "ativo": true,
  "tecnologias": [
    "Java",
    "Spring Boot",
    "React"
  ]
}
```

### 12.1. Tipos suportados

| Tipo | Exemplo |
|---|---|
| String | `"Ernesto"` |
| Number | `22` |
| Boolean | `true` |
| Array | `[1, 2, 3]` |
| Object | `{"nome": "Ernesto"}` |
| Null | `null` |

### 12.2. Serialização

É o processo de transformar um objeto em uma representação que pode ser transmitida ou armazenada.

Exemplo:

```java
Usuario usuario = new Usuario(10L, "Ernesto");
```

Pode ser transformado em:

```json
{
  "id": 10,
  "nome": "Ernesto"
}
```

### 12.3. Desserialização

É o processo inverso: transformar uma representação, como JSON, em um objeto da aplicação.

O Spring Boot utiliza Jackson para realizar essas conversões automaticamente em muitos cenários.

### 12.4. JSON não é uma classe Java

JSON é um formato de representação de dados, não uma estrutura de objetos Java.

Para trabalhar com JSON em Java, utilizamos bibliotecas como:

- Jackson.
- Gson.
- JSON-B.

## 🛠️ 13. CRUD e APIs

CRUD representa quatro operações fundamentais de manipulação de dados:

- Create: criar.
- Read: consultar.
- Update: atualizar.
- Delete: excluir.

Essas operações são frequentemente mapeadas para métodos HTTP.

| CRUD | Método HTTP | Endpoint |
|---|---|---|
| Create | POST | `/usuarios` |
| Read | GET | `/usuarios` |
| Read | GET | `/usuarios/10` |
| Update | PUT | `/usuarios/10` |
| Update | PATCH | `/usuarios/10` |
| Delete | DELETE | `/usuarios/10` |

Exemplo de uma API de usuários:

```text
GET     /usuarios
GET     /usuarios/{id}
POST    /usuarios
PUT     /usuarios/{id}
PATCH   /usuarios/{id}
DELETE  /usuarios/{id}
```

É importante entender que CRUD é um modelo de operações de persistência, enquanto REST é um estilo arquitetural. Eles são frequentemente utilizados juntos, mas não representam a mesma coisa.

## ☕ 14. Construindo uma API com Spring Boot

Vamos construir conceitualmente uma API REST para gerenciamento de usuários.

A aplicação utilizará:

- Java.
- Spring Boot.
- Spring Web.
- Spring Data JPA.
- PostgreSQL.

### 14.1. Estrutura do projeto

Uma organização comum:

```text
src/main/java/com/exemplo/api
│
├── controller
│   └── UsuarioController.java
│
├── service
│   └── UsuarioService.java
│
├── repository
│   └── UsuarioRepository.java
│
├── model
│   └── Usuario.java
│
├── dto
│   ├── UsuarioRequest.java
│   └── UsuarioResponse.java
│
└── ApiApplication.java
```

### 14.2. Entity

A Entity representa uma entidade persistida no banco de dados.

```java
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;

    public Usuario() {
    }

    // Getters e setters
}
```

### 14.3. Repository

Responsável pelo acesso aos dados.

```java
public interface UsuarioRepository
        extends JpaRepository<Usuario, Long> {
}
```

O Spring Data JPA fornece operações comuns como:

- `save()`
- `findById()`
- `findAll()`
- `deleteById()`
- `existsById()`

### 14.4. Service

Concentra as regras de negócio.

```java
@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario buscar(Long id) {
        return repository.findById(id)
            .orElseThrow(() ->
                new RuntimeException("Usuário não encontrado")
            );
    }

    public Usuario criar(Usuario usuario) {
        return repository.save(usuario);
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }
}
```

### 14.5. Controller

Disponibiliza os endpoints HTTP.

```java
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public Usuario criar(@RequestBody Usuario usuario) {
        return service.criar(usuario);
    }
}
```

### 14.6. Anotações importantes do Spring

| Anotação | Finalidade |
|---|---|
| `@RestController` | Define um Controller REST |
| `@RequestMapping` | Define um caminho base |
| `@GetMapping` | Mapeia requisições GET |
| `@PostMapping` | Mapeia requisições POST |
| `@PutMapping` | Mapeia requisições PUT |
| `@PatchMapping` | Mapeia requisições PATCH |
| `@DeleteMapping` | Mapeia requisições DELETE |
| `@PathVariable` | Captura parâmetros da URL |
| `@RequestParam` | Captura parâmetros de consulta |
| `@RequestBody` | Converte o corpo da requisição em objeto |
| `@RequestHeader` | Captura informações dos Headers |
| `@Service` | Identifica um componente de serviço |
| `@Repository` | Identifica um componente de persistência |

**Observação:** o código apresentado é didático. Uma API de produção deve utilizar DTOs, validação, tratamento adequado de exceções e respostas HTTP consistentes.

## 📋 15. DTOs

DTO significa *Data Transfer Object*.

É um objeto utilizado para transportar dados entre diferentes partes de um sistema, especialmente entre a API e seus consumidores.

### 15.1. Por que utilizar DTOs?

Imagine que temos uma entidade:

```java
@Entity
public class Usuario {

    private Long id;
    private String nome;
    private String email;
    private String senha;
    private LocalDateTime criadoEm;

}
```

Não é interessante expor diretamente todos os atributos dessa entidade na API.

Por exemplo, a senha nunca deve ser retornada ao cliente.

Podemos criar um DTO específico para entrada:

```java
public record UsuarioRequest(
    String nome,
    String email,
    String senha
) {
}
```

E outro para saída:

```java
public record UsuarioResponse(
    Long id,
    String nome,
    String email
) {
}
```

### 15.2. Request e Response

**Request DTO:** representa os dados que a API espera receber.

**Response DTO:** representa os dados que a API disponibiliza ao cliente.

Exemplo de resposta:

```json
{
  "id": 10,
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

A senha não é exposta.

### 15.3. Vantagens dos DTOs

- Evitam expor detalhes internos das entidades.
- Controlam quais dados podem ser recebidos.
- Controlam quais dados podem ser retornados.
- Facilitam a evolução dos contratos da API.
- Reduzem o acoplamento entre persistência e comunicação.
- Permitem validações específicas para cada operação.

**Importante:** DTO não é necessariamente uma Entity. Uma Entity representa o modelo de persistência, enquanto um DTO representa dados transportados entre componentes.

## ✅ 16. Validação de Dados

Uma API precisa validar as informações recebidas.

Isso evita que dados inválidos sejam processados ou persistidos.

No ecossistema Spring, podemos utilizar Bean Validation.

### 16.1. Exemplo

```java
public record UsuarioRequest(

    @NotBlank(message = "Nome obrigatório")
    String nome,

    @NotBlank(message = "E-mail obrigatório")
    @Email(message = "E-mail inválido")
    String email

) {
}
```

No Controller:

```java
@PostMapping
public ResponseEntity<UsuarioResponse> criar(
    @Valid @RequestBody UsuarioRequest request
) {
    UsuarioResponse response = service.criar(request);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(response);
}
```

### 16.2. Anotações comuns

| Anotação | Finalidade |
|---|---|
| `@NotNull` | Não permite valor nulo |
| `@NotBlank` | Não permite texto nulo, vazio ou composto apenas por espaços |
| `@NotEmpty` | Não permite valor nulo ou vazio |
| `@Size` | Define tamanho mínimo e máximo |
| `@Email` | Valida formato de e-mail |
| `@Min` | Define valor mínimo |
| `@Max` | Define valor máximo |
| `@Positive` | Exige valor positivo |
| `@Past` | Exige data no passado |
| `@Future` | Exige data no futuro |

**Importante:** validação de entrada e validação de negócio são conceitos relacionados, mas diferentes.

- Validação de entrada: verifica formato, tamanho e obrigatoriedade.
- Validação de negócio: verifica regras específicas do domínio.

Exemplo: um e-mail pode possuir formato válido, mas já estar cadastrado no sistema.

## ⚠️ 17. Tratamento de Exceções

Uma API precisa retornar respostas adequadas quando ocorre algum erro.

Não é uma boa prática deixar que exceções inesperadas sejam apresentadas diretamente ao cliente.

### 17.1. Exemplo de erro

Imagine que um usuário solicita:

```http
GET /usuarios/999
```

Mas o usuário não existe.

Uma resposta adequada pode ser:

```http
404 Not Found
Content-Type: application/json
```

```json
{
  "status": 404,
  "erro": "Not Found",
  "mensagem": "Usuário não encontrado"
}
```

### 17.2. Tratamento centralizado no Spring

Podemos utilizar `@RestControllerAdvice` para centralizar o tratamento de exceções.

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> tratarUsuarioNaoEncontrado(
        UsuarioNaoEncontradoException exception
    ) {

        Map<String, String> resposta = Map.of(
            "erro", "Not Found",
            "mensagem", exception.getMessage()
        );

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(resposta);
    }
}
```

### 17.3. Exceções personalizadas

```java
public class UsuarioNaoEncontradoException
        extends RuntimeException {

    public UsuarioNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
```

### 17.4. Boas práticas

- Utilize status HTTP apropriados.
- Não exponha stack traces ao cliente.
- Evite retornar mensagens internas sensíveis.
- Padronize o formato das respostas de erro.
- Diferencie erros de validação, negócio e infraestrutura.
- Registre detalhes técnicos nos logs.

Uma alternativa para padronização de erros HTTP é utilizar o formato Problem Details, definido pela RFC 9457.

## 📖 18. Documentação de APIs

Uma API precisa possuir documentação para que outros desenvolvedores saibam como utilizá-la.

A documentação deve apresentar:

- Endpoints.
- Métodos HTTP.
- Parâmetros.
- Headers.
- Estrutura dos Requests.
- Estrutura das Responses.
- Códigos de status.
- Regras de autenticação.
- Exemplos de utilização.

### 18.1. OpenAPI

OpenAPI é uma especificação utilizada para descrever APIs HTTP de maneira padronizada.

Ela permite documentar:

- Caminhos.
- Operações.
- Parâmetros.
- Schemas.
- Autenticação.
- Respostas.

### 18.2. Swagger

Swagger é o nome associado a ferramentas utilizadas no ecossistema OpenAPI.

Uma ferramenta bastante conhecida é o Swagger UI, que apresenta a documentação de maneira interativa.

Com Spring Boot, podemos utilizar o Springdoc OpenAPI.

Exemplo de dependência Maven:

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>SUA_VERSAO_COMPATIVEL</version>
</dependency>
```

A versão deve ser escolhida de acordo com a compatibilidade do projeto.

Em uma configuração comum, a documentação pode ser acessada por:

```text
http://localhost:8080/swagger-ui/index.html
```

E a especificação JSON por:

```text
http://localhost:8080/v3/api-docs
```

## 🌐 19. Consumindo APIs

Além de construir APIs, precisamos saber consumi-las.

Uma aplicação frontend pode utilizar APIs para obter e enviar informações.

### 19.1. Consumindo com JavaScript

A API `fetch()` permite realizar requisições HTTP.

Exemplo:

```javascript
fetch("http://localhost:8080/usuarios")
    .then(response => {
        if (!response.ok) {
            throw new Error("Erro ao consultar usuários");
        }

        return response.json();
    })
    .then(usuarios => {
        console.log(usuarios);
    })
    .catch(error => {
        console.error(error);
    });
```

### 19.2. Consumindo com POST

```javascript
const usuario = {
    nome: "Ernesto",
    email: "ernesto@email.com"
};

fetch("http://localhost:8080/usuarios", {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify(usuario)
})
.then(response => {
    if (!response.ok) {
        throw new Error("Erro ao cadastrar usuário");
    }

    return response.json();
})
.then(data => {
    console.log(data);
})
.catch(error => {
    console.error(error);
});
```

### 19.3. Ferramentas para testar APIs

**Postman**

Permite criar, executar, organizar e documentar requisições HTTP.

**Insomnia**

Ferramenta para testar e organizar requisições e APIs.

**cURL**

Ferramenta de linha de comando para realizar transferências de dados utilizando diferentes protocolos.

Exemplo:

```bash
curl -X GET http://localhost:8080/usuarios
```

POST:

```bash
curl -X POST http://localhost:8080/usuarios \
-H "Content-Type: application/json" \
-d '{"nome":"Ernesto","email":"ernesto@email.com"}'
```

## 🔐 20. Autenticação e Autorização

APIs frequentemente precisam controlar quem pode acessar seus recursos.

Existem dois conceitos importantes.

### 20.1. Autenticação

É o processo de verificar a identidade de um usuário ou sistema.

Responde à pergunta:

**Quem está realizando a requisição?**

Exemplos:

- Usuário e senha.
- Certificados.
- Tokens.
- Autenticação multifator.

### 20.2. Autorização

É o processo de verificar quais operações um usuário autenticado pode realizar.

Responde à pergunta:

**O que esse usuário pode acessar ou executar?**

Exemplo:

| Perfil | Permissão |
|---|---|
| ADMIN | Gerenciar usuários |
| GESTOR | Consultar e atualizar informações |
| USUARIO | Consultar os próprios dados |

### 20.3. JWT

JWT (*JSON Web Token*) é um formato compacto de token utilizado para transmitir informações entre partes.

Um JWT normalmente possui três partes:

```text
HEADER.PAYLOAD.SIGNATURE
```

- Header: informa o tipo do token e o algoritmo utilizado.
- Payload: contém claims, como identificador e permissões.
- Signature: permite verificar a integridade e autenticidade do token conforme o algoritmo e as chaves utilizadas.

Exemplo de requisição:

```http
GET /usuarios/10
Authorization: Bearer eyJhbGciOi...
```

O servidor valida o token e verifica se o usuário possui permissão para realizar a operação.

**Atenção:** JWT assinado não significa JWT criptografado. Seu payload pode ser decodificado por quem possui o token. Portanto, não devemos colocar senhas ou informações secretas nele.

Também é importante planejar expiração, revogação e armazenamento seguro dos tokens.

### 20.4. OAuth 2.0

OAuth 2.0 é um framework de autorização que permite conceder acesso limitado a recursos sem compartilhar diretamente as credenciais do usuário com a aplicação cliente.

É utilizado em integrações e sistemas que precisam delegar acesso.

OpenID Connect é uma camada de identidade construída sobre OAuth 2.0, utilizada para autenticação.

## 🌍 21. CORS

CORS significa *Cross-Origin Resource Sharing*.

É um mecanismo de segurança implementado pelos navegadores que permite controlar quando uma aplicação Web pode acessar recursos de outra origem.

### 21.1. O que é uma origem?

Uma origem é definida pela combinação de:

- Protocolo.
- Domínio.
- Porta.

Exemplo:

```text
Frontend:
http://localhost:4200

Backend:
http://localhost:8080
```

Embora estejam na mesma máquina, as portas são diferentes. Portanto, são origens diferentes.

### 21.2. Problema de CORS

Imagine que o frontend tenta realizar:

```javascript
fetch("http://localhost:8080/usuarios");
```

O navegador verifica se o servidor permite que aquela origem acesse o recurso.

Se a configuração estiver incorreta, o navegador pode bloquear o acesso à resposta.

### 21.3. Configuração no Spring Boot

Podemos configurar CORS de maneira global ou por endpoint.

Exemplo por Controller:

```java
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
}
```

Em aplicações com Spring Security, a configuração de CORS também precisa estar integrada à cadeia de segurança.

**Importante:** CORS é uma política aplicada pelos navegadores. Não substitui autenticação, autorização ou outras medidas de segurança no backend.

## 🔄 22. Versionamento de APIs

Com o tempo, uma API pode precisar evoluir.

Podemos adicionar campos, modificar comportamentos ou alterar contratos.

Entretanto, essas mudanças podem quebrar aplicações que já consomem a API.

Por isso, utilizamos estratégias de versionamento.

### 22.1. Versionamento pela URL

Uma abordagem bastante conhecida:

```http
GET /api/v1/usuarios
GET /api/v2/usuarios
```

A versão faz parte do caminho.

### 22.2. Versionamento por Header

Outra possibilidade é utilizar um cabeçalho para identificar a versão desejada.

Exemplo conceitual:

```http
GET /usuarios
Accept: application/vnd.exemplo.v2+json
```

### 22.3. Compatibilidade

Ao evoluir uma API, devemos considerar:

- Clientes antigos.
- Alterações de campos.
- Mudanças de comportamento.
- Remoção de endpoints.
- Período de migração.
- Descontinuação de versões antigas.

Sempre que possível, prefira mudanças compatíveis com versões anteriores.

## 🧠 23. Boas Práticas

### 23.1. Organização

- Utilize nomes claros para endpoints.
- Organize recursos por domínio.
- Separe Controllers, Services e Repositories.
- Utilize DTOs para entrada e saída.
- Evite concentrar regras de negócio nos Controllers.
- Mantenha contratos de comunicação bem definidos.

### 23.2. Segurança

- Utilize HTTPS.
- Implemente autenticação e autorização.
- Valide todas as entradas no backend.
- Evite expor informações sensíveis.
- Proteja endpoints administrativos.
- Utilize mecanismos adequados contra ataques comuns.
- Configure CORS de acordo com as origens autorizadas.
- Não confie exclusivamente nas validações do frontend.

### 23.3. Desempenho

- Utilize paginação.
- Evite retornar informações desnecessárias.
- Considere cache.
- Otimize consultas ao banco de dados.
- Utilize compressão quando apropriado.
- Evite chamadas excessivas entre serviços.

### 23.4. Padronização

- Utilize códigos HTTP apropriados.
- Padronize respostas de sucesso e erro.
- Documente os endpoints.
- Versione a API quando necessário.
- Defina contratos claros para os consumidores.

### 23.5. Testes

- Testes unitários para regras de negócio.
- Testes de integração para Controllers e persistência.
- Testes de contrato para verificar compatibilidade entre consumidores e provedores.
- Testes de segurança.
- Testes de desempenho quando necessários.

## 🧠 24. Resumo

| Conceito | Definição |
|---|---|
| API | Interface que permite a comunicação entre softwares |
| API Web | API disponibilizada por meio de tecnologias Web |
| REST | Estilo arquitetural para sistemas distribuídos |
| RESTful | API que segue os princípios REST |
| Endpoint | Endereço de uma operação ou recurso |
| HTTP | Protocolo de comunicação |
| JSON | Formato textual para representar dados |
| CRUD | Operações de criar, consultar, atualizar e excluir |
| DTO | Objeto utilizado para transportar dados |
| Entity | Objeto associado ao modelo de persistência |
| Controller | Recebe e responde às requisições |
| Service | Implementa regras de negócio |
| Repository | Responsável pelo acesso aos dados |
| OpenAPI | Especificação para descrever APIs HTTP |
| Swagger UI | Interface para visualizar e testar APIs documentadas |
| JWT | Formato de token para transmitir claims |
| OAuth 2.0 | Framework de autorização |
| CORS | Mecanismo de compartilhamento de recursos entre origens |

### Fluxo de uma API REST com Spring Boot

```text
CLIENTE
   |
   | HTTP Request
   ▼
CONTROLLER
   |
   | Dados recebidos
   ▼
DTO / VALIDAÇÃO
   |
   ▼
SERVICE
   |
   | Regras de negócio
   ▼
REPOSITORY
   |
   ▼
DATABASE
   |
   ▼
SERVICE
   |
   ▼
DTO DE RESPOSTA
   |
   ▼
CONTROLLER
   |
   | HTTP Response
   ▼
CLIENTE
```

A ideia central é: **uma API define um contrato de comunicação entre sistemas. Em uma API REST, os recursos são identificados por URIs e manipulados por meio dos métodos HTTP, com respostas que informam o resultado da operação.**

---

## 📝 25. Exercícios

### Exercícios conceituais

1. O que é uma API?
2. Qual é a diferença entre API e API Web?
3. O que é REST?
4. Qual é a diferença entre REST e RESTful?
5. O que é um endpoint?
6. Qual é a diferença entre Path Parameters e Query Parameters?
7. Qual é a diferença entre GET e POST?
8. Qual é a diferença entre PUT e PATCH?
9. O que significa idempotência?
10. Qual é a diferença entre os status HTTP 401 e 403?
11. O que são Headers e Body?
12. Qual é a finalidade do JSON?
13. O que é serialização e desserialização?
14. O que é CRUD?
15. Qual é a finalidade de um DTO?
16. Qual é a diferença entre Entity e DTO?
17. Qual é a responsabilidade de Controller, Service e Repository?
18. O que é OpenAPI?
19. Qual é a diferença entre autenticação e autorização?
20. O que é JWT?
21. Qual é a finalidade do CORS?
22. Por que devemos versionar APIs?

### Exercícios práticos

**1. Projetando endpoints**

Imagine que você precisa desenvolver uma API para gerenciamento de produtos.

Defina os endpoints para:

- Listar produtos.
- Buscar produto por ID.
- Cadastrar produto.
- Atualizar produto.
- Atualizar apenas o preço.
- Excluir produto.

Identifique o método HTTP utilizado em cada operação.

**2. Identificando parâmetros**

Considere a seguinte requisição:

```http
GET /produtos/10?categoria=eletronicos&ativo=true
```

Identifique:

- Path Parameter.
- Query Parameters.
- Método HTTP.
- Recurso consultado.

**3. Definindo respostas HTTP**

Escolha o status adequado para:

- Produto cadastrado.
- Produto não encontrado.
- Dados inválidos.
- Usuário sem permissão.
- Erro interno.
- Recurso removido sem necessidade de retornar conteúdo.

**4. Modelando DTOs**

Crie:

- `ProdutoRequest`.
- `ProdutoResponse`.

Considere os campos:

- ID.
- Nome.
- Descrição.
- Preço.
- Quantidade.
- Data de criação.

Decida quais campos devem ser recebidos e quais devem ser retornados.

**5. Desenvolvendo uma API**

Implemente uma API REST utilizando Spring Boot para gerenciar contas bancárias.

A API deve disponibilizar:

- Cadastro de contas.
- Consulta de contas.
- Consulta de saldo.
- Depósito.
- Saque.
- Transferência.

Utilize DTOs, validações, tratamento de exceções e códigos HTTP adequados.

---

## 📚 26. Referências

- [MDN Web Docs — HTTP](https://developer.mozilla.org/pt-BR/docs/Web/HTTP)
- [MDN Web Docs — Fetch API](https://developer.mozilla.org/pt-BR/docs/Web/API/Fetch_API)
- [RFC 9110 — HTTP Semantics](https://www.rfc-editor.org/rfc/rfc9110)
- [RFC 9457 — Problem Details for HTTP APIs](https://www.rfc-editor.org/rfc/rfc9457)
- [Roy Fielding — Architectural Styles and the Design of Network-based Software Architectures](https://www.ics.uci.edu/~fielding/pubs/dissertation/top.htm)
- [OpenAPI Specification](https://spec.openapis.org/oas/latest.html)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/index.html)
- [Spring Framework — Web MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- [Spring Security](https://docs.spring.io/spring-security/reference/)
- [Swagger Documentation](https://swagger.io/docs/)

---

**Fim do material — APIs e Desenvolvimento Web.**
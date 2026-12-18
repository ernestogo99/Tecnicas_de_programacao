# 🌐 Como a Web Funciona — Fundamentos para Desenvolvimento Web

## 📑 Sumário

1. [Introdução](#-1-introdução)
2. [O que é a Web?](#-2-o-que-é-a-web)
3. [Internet vs Web](#-3-internet-vs-web)
4. [Como funciona a comunicação na Web?](#-4-como-funciona-a-comunicação-na-web)
5. [O que acontece quando acessamos uma URL?](#-5-o-que-acontece-quando-acessamos-uma-url)
6. [Cliente e Servidor](#-6-cliente-e-servidor)
7. [HTTP e HTTPS](#-7-http-e-https)
8. [Métodos HTTP](#-8-métodos-http)
9. [Status HTTP](#-9-status-http)
10. [Headers, Body e Cookies](#-10-headers-body-e-cookies)
11. [HTML, CSS e JavaScript](#-11-html-css-e-javascript)
12. [Frontend e Backend](#-12-frontend-e-backend)
13. [APIs e REST](#-13-apis-e-rest)
14. [JSON](#-14-json)
15. [DNS, IP, Domínio e Porta](#-15-dns-ip-domínio-e-porta)
16. [TCP, UDP e HTTPS](#-16-tcp-udp-e-https)
17. [Banco de Dados e Persistência](#-17-banco-de-dados-e-persistência)
18. [Arquitetura de uma Aplicação Web](#-18-arquitetura-de-uma-aplicação-web)
19. [Exemplo Prático: Cadastro de Usuários](#-19-exemplo-prático-cadastro-de-usuários)
20. [Tecnologias do Desenvolvimento Web](#-20-tecnologias-do-desenvolvimento-web)
21. [Boas Práticas](#-21-boas-práticas)
22. [Resumo](#-22-resumo)
23. [Referências](#-23-referências)

---

## 🌎 1. Introdução

A Web está presente em praticamente todos os sistemas modernos: bancos digitais, redes sociais, plataformas de comércio eletrônico, sistemas governamentais e aplicações corporativas.

Mas o que acontece quando acessamos uma aplicação pelo navegador?

Por trás de uma página aparentemente simples, existe uma comunicação entre diferentes componentes:

- Navegador: responsável por apresentar a aplicação e interagir com o usuário.
- Servidor: responsável por receber requisições e executar regras de negócio.
- Banco de dados: responsável por armazenar informações.
- Protocolos: definem como os componentes se comunicam.
- APIs: permitem que diferentes aplicações troquem informações.

O objetivo deste material é compreender esses componentes e como eles se relacionam durante o desenvolvimento de aplicações web.

## 🌐 2. O que é a Web?

A World Wide Web (WWW), conhecida simplesmente como Web, é um sistema de documentos e recursos interconectados, acessados pela Internet.

Esses recursos podem ser:

- Páginas HTML.
- Imagens e vídeos.
- Arquivos.
- Aplicações web.
- APIs.
- Documentos e outros conteúdos.

A Web utiliza tecnologias como HTTP, HTML, CSS e JavaScript para disponibilizar e consumir esses recursos.

**Exemplo:**

Quando acessamos:

```text
https://www.google.com
```

O navegador solicita recursos ao servidor do Google, recebe uma resposta e utiliza esses recursos para apresentar a página.

A Web não é apenas um conjunto de sites. Ela também permite executar aplicações completas diretamente no navegador.

## 🌍 3. Internet vs Web

Embora sejam frequentemente utilizadas como sinônimos, Internet e Web representam conceitos diferentes.

| Internet                                                     | Web                                                      |
| ------------------------------------------------------------ | -------------------------------------------------------- |
| Infraestrutura global de redes interconectadas.              | Sistema de recursos e aplicações que utiliza a Internet. |
| Permite a comunicação entre dispositivos.                    | Permite acessar páginas, sistemas e APIs.                |
| Utiliza diferentes protocolos.                               | Utiliza principalmente HTTP e HTTPS.                     |
| Também suporta e-mail, jogos, transferência de arquivos etc. | É um dos serviços disponibilizados pela Internet.        |

**Exemplo:**

- A Internet é a infraestrutura que permite a comunicação entre computadores.
- A Web é um dos serviços que utiliza essa infraestrutura para disponibilizar sites e aplicações.

Portanto, a Web depende da Internet, mas a Internet não depende exclusivamente da Web.

## 🔄 4. Como funciona a comunicação na Web?

A comunicação na Web normalmente acontece por meio do modelo de requisição e resposta (_Request-Response_).

O cliente solicita alguma informação ou operação, e o servidor processa essa solicitação e devolve uma resposta.

O fluxo básico é:

```text
┌──────────────────┐
│      Cliente     │
│     Navegador    │
└────────┬─────────┘
         │
         │ 1. Requisição HTTP
         ▼
┌──────────────────┐
│     Servidor     │
│  Backend / API   │
└────────┬─────────┘
         │
         │ 2. Processamento
         ▼
┌──────────────────┐
│   Banco de Dados │
└────────┬─────────┘
         │
         │ 3. Resultado
         ▼
┌──────────────────┐
│     Servidor     │
└────────┬─────────┘
         │
         │ 4. Resposta HTTP
         ▼
┌──────────────────┐
│      Cliente     │
│     Navegador    │
└──────────────────┘
```

**Exemplo:**

Imagine uma aplicação bancária que apresenta o saldo de uma conta.

1. O usuário acessa a página de saldo.
2. O frontend solicita os dados ao backend.
3. O backend recebe a requisição.
4. O backend consulta o banco de dados.
5. O banco retorna o saldo.
6. O backend devolve os dados ao frontend.
7. O frontend apresenta o saldo na tela.

Essa comunicação é a base de grande parte das aplicações web modernas.

## 🔗 5. O que acontece quando acessamos uma URL?

Uma URL (_Uniform Resource Locator_) identifica a localização de um recurso na Web.

Exemplo:

```text
https://www.exemplo.com:443/usuarios/10?ativo=true
```

Uma URL pode ser dividida em diferentes partes:

| Parte           | Exemplo           | Significado                          |
| --------------- | ----------------- | ------------------------------------ |
| Protocolo       | `https`           | Define como o recurso será acessado. |
| Domínio         | `www.exemplo.com` | Identifica o endereço do servidor.   |
| Porta           | `443`             | Identifica a porta de comunicação.   |
| Caminho         | `/usuarios/10`    | Identifica o recurso solicitado.     |
| Query Parameter | `ativo=true`      | Envia parâmetros adicionais.         |

### 5.1. Etapas ao acessar uma URL

Quando digitamos uma URL no navegador, várias etapas acontecem.

**1. Interpretação da URL**

O navegador identifica o protocolo, domínio, porta, caminho e parâmetros.

**2. Resolução DNS**

O navegador precisa descobrir qual endereço IP está associado ao domínio.

**3. Estabelecimento da conexão**

O cliente estabelece uma comunicação com o servidor, normalmente utilizando TCP em aplicações HTTP/1.1 e HTTP/2.

No caso de HTTP/3, a comunicação utiliza QUIC sobre UDP.

**4. Segurança HTTPS**

Quando utilizamos HTTPS, acontece uma negociação criptográfica para estabelecer uma comunicação protegida.

**5. Requisição HTTP**

O navegador envia uma requisição solicitando o recurso.

**6. Processamento no servidor**

O servidor recebe a requisição e executa o processamento necessário.

**7. Resposta**

O servidor devolve uma resposta HTTP, que pode conter HTML, JSON, imagens ou outros recursos.

**8. Renderização**

O navegador interpreta os recursos recebidos e apresenta a página ao usuário.

Esse processo pode envolver diversas requisições adicionais para carregar CSS, JavaScript, imagens, fontes e outros arquivos.

## 🖥️ 6. Cliente e Servidor

O modelo cliente-servidor é uma arquitetura em que dois componentes desempenham papéis diferentes durante a comunicação.

### 6.1. Cliente

O cliente é o componente que inicia uma requisição a outro sistema.

Exemplos:

- Navegador Google Chrome.
- Mozilla Firefox.
- Aplicativo mobile.
- Aplicação frontend em React.
- Aplicação frontend em Angular.
- Ferramentas como Postman e Insomnia.

Responsabilidades comuns:

- Apresentar informações.
- Capturar dados do usuário.
- Enviar requisições.
- Consumir APIs.
- Apresentar respostas.
- Gerenciar interações da interface.

### 6.2. Servidor

O servidor recebe requisições, executa operações e devolve respostas.

Responsabilidades comuns:

- Validar informações.
- Executar regras de negócio.
- Controlar autenticação e autorização.
- Consultar bancos de dados.
- Processar informações.
- Disponibilizar APIs.

Exemplo de tecnologias:

- Java com Spring Boot.
- Node.js com Express.
- Python com Django ou FastAPI.
- C# com ASP.NET.

### 6.3. Exemplo de comunicação

Considere uma aplicação desenvolvida com React e Spring Boot.

```text
┌───────────────────────────────┐
│          FRONTEND             │
│                               │
│       React + TypeScript      │
│                               │
│   Interface do usuário        │
└───────────────┬───────────────┘
                │
                │ HTTP / JSON
                ▼
┌───────────────────────────────┐
│           BACKEND             │
│                               │
│       Java + Spring Boot      │
│                               │
│  Controllers                  │
│  Services                     │
│  Repositories                 │
└───────────────┬───────────────┘
                │
                │ SQL
                ▼
┌───────────────────────────────┐
│          DATABASE             │
│                               │
│          PostgreSQL           │
└───────────────────────────────┘
```

Cada componente possui responsabilidades específicas, permitindo separar a interface, as regras de negócio e a persistência dos dados.

## 📡 7. HTTP e HTTPS

HTTP (_Hypertext Transfer Protocol_) é o protocolo utilizado para comunicação entre clientes e servidores na Web.

Ele define como as requisições são enviadas e como as respostas são devolvidas.

Por exemplo, quando um frontend solicita uma lista de usuários, ele pode enviar uma requisição HTTP ao backend.

### 7.1. Características do HTTP

- Funciona por meio de requisições e respostas.
- É um protocolo sem estado (_stateless_).
- Define métodos, cabeçalhos, códigos de status e conteúdo.
- Pode transportar diferentes tipos de dados.
- É utilizado por APIs e aplicações web.

**O que significa ser stateless?**

Significa que o protocolo HTTP não mantém automaticamente o contexto de uma requisição anterior para a próxima.

Cada requisição é independente no nível do protocolo.

Isso não significa que aplicações web não possam manter sessões ou reconhecer usuários. Isso pode ser feito utilizando cookies, sessões no servidor e tokens.

### 7.2. HTTPS

HTTPS é a comunicação HTTP protegida por TLS (_Transport Layer Security_).

Ele oferece:

- **Confidencialidade:** dificulta que terceiros leiam os dados transmitidos.
- **Integridade:** permite detectar alterações indevidas nos dados.
- **Autenticação do servidor:** certificados digitais ajudam a verificar a identidade do servidor.

Exemplo:

```text
HTTP:  http://exemplo.com
HTTPS: https://exemplo.com
```

Portas padrão:

| Protocolo | Porta |
| --------- | ----: |
| HTTP      |    80 |
| HTTPS     |   443 |

Na prática, aplicações modernas devem utilizar HTTPS, especialmente quando lidam com autenticação, informações pessoais ou operações financeiras.

## 📬 8. Métodos HTTP

Os métodos HTTP indicam qual operação o cliente deseja realizar sobre determinado recurso.

Os principais métodos são:

| Método | Finalidade                           | Exemplo                  |
| ------ | ------------------------------------ | ------------------------ |
| GET    | Consultar recursos.                  | Buscar usuários.         |
| POST   | Enviar dados ou criar recursos.      | Cadastrar usuário.       |
| PUT    | Substituir completamente um recurso. | Atualizar usuário.       |
| PATCH  | Atualizar parcialmente um recurso.   | Alterar apenas o e-mail. |
| DELETE | Remover um recurso.                  | Excluir usuário.         |

### 8.1. GET

Utilizado para consultar informações.

```http
GET /usuarios/10 HTTP/1.1
Host: api.exemplo.com
```

O servidor pode retornar:

```json
{
  "id": 10,
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

### 8.2. POST

Utilizado para enviar informações, frequentemente para criar um novo recurso.

```http
POST /usuarios HTTP/1.1
Content-Type: application/json
```

Body:

```json
{
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

### 8.3. PUT

Utilizado para substituir a representação de um recurso.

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

Utilizado para realizar uma atualização parcial.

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

Utilizado para solicitar a exclusão de um recurso.

```http
DELETE /usuarios/10
```

### 8.6. Idempotência

Idempotência é uma propriedade importante dos métodos HTTP.

Uma operação idempotente produz o mesmo efeito pretendido no servidor quando executada uma ou várias vezes.

| Método | Idempotente?        |
| ------ | ------------------- |
| GET    | Sim                 |
| POST   | Não, em geral       |
| PUT    | Sim                 |
| PATCH  | Depende da operação |
| DELETE | Sim                 |

**Exemplo:**

Executar dez vezes um `PUT` com a mesma representação deve deixar o recurso no mesmo estado que uma única execução.

Já executar dez vezes um `POST` de criação pode gerar dez registros diferentes, dependendo da API.

## 📊 9. Status HTTP

O servidor utiliza códigos de status para informar o resultado de uma requisição.

Eles são divididos em cinco categorias.

| Categoria | Faixa   | Significado                               |
| --------- | ------- | ----------------------------------------- |
| 1xx       | 100–199 | Informações.                              |
| 2xx       | 200–299 | Sucesso.                                  |
| 3xx       | 300–399 | Redirecionamento.                         |
| 4xx       | 400–499 | Erro relacionado à requisição do cliente. |
| 5xx       | 500–599 | Erro no servidor.                         |

### 9.1. Principais códigos

| Código | Significado           | Exemplo                                                    |
| ------ | --------------------- | ---------------------------------------------------------- |
| 200    | OK                    | Consulta realizada.                                        |
| 201    | Created               | Usuário criado.                                            |
| 202    | Accepted              | Requisição aceita para processamento.                      |
| 204    | No Content            | Operação concluída sem corpo de resposta.                  |
| 301    | Moved Permanently     | Redirecionamento permanente.                               |
| 302    | Found                 | Redirecionamento temporário.                               |
| 400    | Bad Request           | Requisição inválida.                                       |
| 401    | Unauthorized          | Autenticação necessária ou inválida.                       |
| 403    | Forbidden             | Acesso não permitido.                                      |
| 404    | Not Found             | Recurso não encontrado.                                    |
| 409    | Conflict              | Conflito com o estado atual do recurso.                    |
| 422    | Unprocessable Content | Conteúdo compreendido, mas não processável semanticamente. |
| 500    | Internal Server Error | Erro interno no servidor.                                  |
| 502    | Bad Gateway           | Resposta inválida recebida de outro servidor.              |
| 503    | Service Unavailable   | Serviço indisponível.                                      |

**Diferença entre 401 e 403:**

- 401: o cliente não apresentou credenciais válidas ou precisa se autenticar.
- 403: o servidor recusou o acesso à operação ou ao recurso.

Exemplo: um usuário autenticado sem permissão para acessar uma funcionalidade pode receber 403.

## 🧾 10. Headers, Body e Cookies

Uma requisição HTTP possui diferentes partes.

Exemplo:

```http
POST /usuarios HTTP/1.1
Host: api.exemplo.com
Content-Type: application/json
Authorization: Bearer token_exemplo

{
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

### 10.1. Headers

Headers são metadados enviados junto com a requisição ou resposta.

Alguns exemplos:

| Header        | Finalidade                                        |
| ------------- | ------------------------------------------------- |
| Content-Type  | Informa o formato do conteúdo enviado.            |
| Accept        | Informa quais formatos de resposta são aceitos.   |
| Authorization | Envia credenciais ou informações de autenticação. |
| Cookie        | Envia cookies armazenados pelo navegador.         |
| Cache-Control | Define instruções relacionadas ao cache.          |
| User-Agent    | Identifica informações sobre o cliente.           |

### 10.2. Body

O Body é o conteúdo transportado pela requisição ou resposta.

Pode conter:

- JSON.
- HTML.
- XML.
- Texto.
- Arquivos.
- Dados binários.

Exemplo:

```json
{
  "nome": "Ernesto",
  "idade": 22
}
```

### 10.3. Cookies

Cookies são pequenos dados armazenados pelo navegador e associados a um domínio.

Eles são frequentemente utilizados para:

- Identificar sessões.
- Manter autenticação.
- Armazenar preferências.
- Gerenciar informações de navegação.

Exemplo de resposta:

```http
Set-Cookie: sessionId=abc123; HttpOnly; Secure; SameSite=Lax
```

O navegador pode enviar esse cookie automaticamente em requisições posteriores, conforme suas regras de domínio, caminho e segurança.

**Atenção:** cookies não são a mesma coisa que sessões. O cookie pode armazenar um identificador de sessão, enquanto os dados da sessão ficam armazenados no servidor.

## 🎨 11. HTML, CSS e JavaScript

Essas três tecnologias formam a base do desenvolvimento frontend tradicional.

### 11.1. HTML

HTML (_HyperText Markup Language_) é uma linguagem de marcação utilizada para estruturar o conteúdo de uma página.

Exemplo:

```html
<!DOCTYPE html>
<html lang="pt-BR">
  <head>
    <title>Minha aplicação</title>
  </head>
  <body>
    <h1>Bem-vindo!</h1>
    <p>Minha primeira página web.</p>
    <button>Clique aqui</button>
  </body>
</html>
```

HTML define elementos como:

- Títulos.
- Parágrafos.
- Formulários.
- Botões.
- Imagens.
- Links.
- Tabelas.

### 11.2. CSS

CSS (_Cascading Style Sheets_) é utilizado para definir a aparência e o layout da página.

Exemplo:

```css
body {
  font-family: Arial, sans-serif;
  background-color: #f5f5f5;
}

h1 {
  color: #2d4040;
}

button {
  background-color: #2d4040;
  color: white;
  padding: 10px 20px;
  border: none;
  cursor: pointer;
}
```

CSS controla:

- Cores.
- Fontes.
- Espaçamentos.
- Posicionamento.
- Responsividade.
- Animações.
- Layouts.

### 11.3. JavaScript

JavaScript é uma linguagem de programação utilizada no navegador para adicionar comportamento e interatividade às páginas.

Exemplo:

```javascript
const botao = document.querySelector("button");

botao.addEventListener("click", () => {
  alert("Olá, mundo!");
});
```

JavaScript permite:

- Manipular elementos HTML.
- Responder a eventos.
- Validar formulários.
- Consumir APIs.
- Atualizar informações na tela.
- Gerenciar estados da aplicação.

### 11.4. Como trabalham juntos?

| Tecnologia | Responsabilidade                |
| ---------- | ------------------------------- |
| HTML       | Estrutura.                      |
| CSS        | Apresentação visual.            |
| JavaScript | Comportamento e interatividade. |

Uma analogia simples:

- HTML é a estrutura de uma casa.
- CSS é a decoração e o acabamento.
- JavaScript é o conjunto de mecanismos que permite interagir com a casa.

## 🧩 12. Frontend e Backend

O desenvolvimento web costuma ser dividido em duas grandes áreas.

### 12.1. Frontend

É a parte da aplicação com a qual o usuário interage.

Responsabilidades:

- Construir interfaces.
- Capturar informações.
- Consumir APIs.
- Gerenciar estados.
- Apresentar dados.
- Validar informações no cliente para melhorar a experiência.

Tecnologias:

- HTML.
- CSS.
- JavaScript.
- TypeScript.
- React.
- Angular.
- Vue.

### 12.2. Backend

É a parte responsável pelo processamento e pelas regras de negócio da aplicação.

Responsabilidades:

- Receber requisições.
- Validar dados.
- Aplicar regras de negócio.
- Controlar permissões.
- Acessar bancos de dados.
- Disponibilizar APIs.
- Integrar sistemas externos.

Tecnologias:

- Java + Spring Boot.
- Node.js.
- Python.
- C# + ASP.NET.
- PHP + Laravel.

### 12.3. Full Stack

Um desenvolvedor Full Stack trabalha tanto com frontend quanto com backend.

Isso significa compreender como a interface se comunica com o servidor, como os dados são processados e como são persistidos.

É importante lembrar que frontend e backend podem ser desenvolvidos, implantados e escalados de forma independente.

## 🔌 13. APIs e REST

API (_Application Programming Interface_) é uma interface que define como um software pode interagir com outro.

No desenvolvimento web, APIs são frequentemente utilizadas para permitir que o frontend se comunique com o backend.

### 13.1. Exemplo de API

Imagine uma API responsável por gerenciar usuários.

Ela pode disponibilizar os seguintes endpoints:

| Método | Endpoint       | Operação                |
| ------ | -------------- | ----------------------- |
| GET    | `/usuarios`    | Listar usuários.        |
| GET    | `/usuarios/10` | Consultar usuário.      |
| POST   | `/usuarios`    | Criar usuário.          |
| PUT    | `/usuarios/10` | Atualizar usuário.      |
| PATCH  | `/usuarios/10` | Atualizar parcialmente. |
| DELETE | `/usuarios/10` | Excluir usuário.        |

Um endpoint representa um endereço específico disponibilizado pela API para acessar uma funcionalidade ou recurso.

### 13.2. O que é REST?

REST (_Representational State Transfer_) é um estilo arquitetural para sistemas distribuídos.

Uma API REST utiliza recursos identificados por URIs e os métodos HTTP para realizar operações.

Principais princípios e características:

- Separação entre cliente e servidor.
- Comunicação stateless.
- Interface uniforme.
- Recursos identificados por URIs.
- Representações dos recursos, frequentemente em JSON.
- Cache quando apropriado.

**Importante:** nem toda API HTTP é REST. REST é um estilo arquitetural, não apenas a utilização de métodos HTTP e JSON.

### 13.3. Consumindo uma API com JavaScript

O navegador oferece a API `fetch()` para realizar requisições HTTP.

Exemplo:

```javascript
fetch("https://api.exemplo.com/usuarios")
  .then((response) => {
    if (!response.ok) {
      throw new Error("Erro ao buscar usuários");
    }

    return response.json();
  })
  .then((usuarios) => {
    console.log(usuarios);
  })
  .catch((error) => {
    console.error(error);
  });
```

O fluxo é:

1. `fetch()` envia a requisição.
2. O servidor retorna uma resposta.
3. `response.ok` verifica se o status está na faixa de sucesso.
4. `response.json()` interpreta o corpo como JSON.
5. O resultado é utilizado pela aplicação.

**Atenção:** o `fetch()` não rejeita automaticamente a Promise para respostas HTTP como 404 ou 500. É necessário verificar o status da resposta.

## 📦 14. JSON

JSON (_JavaScript Object Notation_) é um formato textual utilizado para representar e transportar dados.

É muito utilizado na comunicação entre frontend e backend.

Exemplo:

```json
{
  "id": 10,
  "nome": "Ernesto",
  "idade": 22,
  "ativo": true,
  "tecnologias": ["Java", "React", "Spring Boot"]
}
```

### 14.1. Tipos suportados

JSON possui os seguintes tipos:

| Tipo    | Exemplo               |
| ------- | --------------------- |
| String  | `"Ernesto"`           |
| Number  | `22`                  |
| Boolean | `true`                |
| Array   | `[1, 2, 3]`           |
| Object  | `{"nome": "Ernesto"}` |
| Null    | `null`                |

### 14.2. JSON no Java

No ecossistema Java, bibliotecas como Jackson permitem converter objetos Java em JSON e vice-versa.

Esse processo é conhecido como:

- **Serialização:** converter um objeto em uma representação, como JSON.
- **Desserialização:** converter uma representação, como JSON, em um objeto.

Exemplo conceitual:

```java
public class Usuario {

    private Long id;
    private String nome;
    private String email;

    // Construtores, getters e setters
}
```

Um objeto dessa classe pode ser representado como:

```json
{
  "id": 10,
  "nome": "Ernesto",
  "email": "ernesto@email.com"
}
```

No Spring Boot, o Jackson é integrado ao ecossistema web para realizar essa conversão automaticamente em muitos cenários.

## 🌐 15. DNS, IP, Domínio e Porta

Para que computadores consigam se comunicar pela Internet, é necessário identificar os dispositivos e os serviços envolvidos.

### 15.1. Endereço IP

IP (_Internet Protocol_) é o protocolo responsável pelo endereçamento e encaminhamento de pacotes entre redes.

Um endereço IP identifica uma interface de rede em determinado contexto de comunicação.

Existem duas versões principais:

**IPv4:**

```text
192.168.0.10
```

**IPv6:**

```text
2001:db8::1
```

### 15.2. Domínio

O domínio é um nome utilizado para identificar um serviço ou endereço na Internet.

Exemplos:

```text
google.com
github.com
stackoverflow.com
```

É muito mais fácil memorizar um domínio do que um endereço IP.

### 15.3. DNS

DNS (_Domain Name System_) é o sistema responsável por traduzir nomes de domínio em informações de rede, como endereços IP.

Exemplo:

```text
www.exemplo.com
       |
       ▼
      DNS
       |
       ▼
  192.0.2.10
```

Quando o navegador precisa acessar um domínio, ele pode consultar informações armazenadas em cache ou realizar consultas aos servidores DNS.

### 15.4. Porta

Uma porta identifica um ponto de comunicação de uma aplicação ou serviço em um dispositivo.

Exemplos comuns:

| Porta | Serviço                                                        |
| ----- | -------------------------------------------------------------- |
| 80    | HTTP                                                           |
| 443   | HTTPS                                                          |
| 22    | SSH                                                            |
| 5432  | PostgreSQL                                                     |
| 3306  | MySQL                                                          |
| 8080  | Servidores web e aplicações, frequentemente em desenvolvimento |

**Exemplo prático:**

Quando executamos uma aplicação Spring Boot localmente, normalmente podemos acessá-la por:

```text
http://localhost:8080
```

Nesse endereço:

- `localhost`: identifica a própria máquina.
- `8080`: identifica a porta utilizada pela aplicação.

## 🚦 16. TCP, UDP e HTTPS

Além do HTTP, é importante compreender alguns protocolos e conceitos que tornam a comunicação possível.

### 16.1. TCP

TCP (_Transmission Control Protocol_) é um protocolo de transporte orientado à conexão.

Características:

- Estabelece uma conexão antes da transmissão.
- Oferece entrega confiável de dados.
- Mantém a ordem dos bytes transmitidos.
- Realiza controle de fluxo e congestionamento.

É utilizado por HTTP/1.1 e HTTP/2.

### 16.2. UDP

UDP (_User Datagram Protocol_) é um protocolo de transporte sem conexão.

Características:

- Não estabelece uma conexão tradicional antes de transmitir.
- Não garante entrega.
- Não garante ordenação.
- Possui menos mecanismos de controle no próprio protocolo.

É utilizado em aplicações que se beneficiam de baixa latência e também serve de base para o QUIC.

### 16.3. Relação com HTTP

| Versão   | Transporte      |
| -------- | --------------- |
| HTTP/1.1 | TCP             |
| HTTP/2   | TCP             |
| HTTP/3   | QUIC, sobre UDP |

Não é necessário dominar todos os detalhes desses protocolos para começar a desenvolver aplicações web, mas compreender suas diferenças ajuda a entender como os dados trafegam pela rede.

## 🗄️ 17. Banco de Dados e Persistência

Grande parte das aplicações web precisa armazenar informações permanentemente.

Para isso, utiliza bancos de dados.

Exemplos:

- Usuários.
- Contas bancárias.
- Produtos.
- Pedidos.
- Transações.
- Registros de auditoria.

### 17.1. Bancos relacionais

Armazenam dados em tabelas compostas por linhas e colunas.

Exemplos:

- PostgreSQL.
- MySQL.
- SQL Server.
- Oracle Database.

Exemplo de tabela:

|  id | nome    | email             |
| --: | ------- | ----------------- |
|   1 | Ernesto | ernesto@email.com |
|   2 | Maria   | maria@email.com   |

Utilizam SQL para consultar e manipular dados.

### 17.2. Bancos não relacionais

Bancos NoSQL utilizam diferentes modelos de armazenamento.

Exemplos:

- MongoDB.
- Redis.
- Cassandra.

Podem armazenar documentos, pares chave-valor, grafos e outros formatos.

### 17.3. Comunicação com o banco

Normalmente, o frontend não acessa diretamente o banco de dados.

O backend realiza essa comunicação.

```text
Frontend
   |
   | HTTP
   ▼
Backend
   |
   | SQL / Driver
   ▼
Banco de Dados
```

Isso permite proteger credenciais, centralizar regras de negócio e controlar o acesso às informações.

## 🏗️ 18. Arquitetura de uma Aplicação Web

Agora que conhecemos os principais componentes, podemos visualizar como eles se relacionam em uma aplicação real.

Uma arquitetura bastante comum utiliza três camadas:

1. Apresentação.
2. Aplicação ou negócio.
3. Persistência.

### 18.1. Camada de apresentação

Responsável pela interface com o usuário.

Exemplo:

- React.
- Angular.
- HTML, CSS e JavaScript.

### 18.2. Camada de aplicação e negócio

Responsável por processar requisições e executar as regras de negócio.

Exemplo:

- Java.
- Spring Boot.
- Controllers.
- Services.
- Validações.

### 18.3. Camada de persistência

Responsável por acessar e armazenar informações.

Exemplo:

- PostgreSQL.
- Spring Data JPA.
- Hibernate.
- Repositories.

### 18.4. Arquitetura completa

```text
                 USUÁRIO
                    |
                    ▼
             NAVEGADOR WEB
                    |
                    ▼
        ┌───────────────────────┐
        │       FRONTEND        │
        │                       │
        │   React / Angular     │
        │                       │
        └───────────┬───────────┘
                    |
                    | HTTP / HTTPS
                    | JSON
                    ▼
        ┌───────────────────────┐
        │        BACKEND        │
        │                       │
        │     Spring Boot       │
        │                       │
        │  ┌─────────────────┐  │
        │  │   Controller    │  │
        │  └────────┬────────┘  │
        │           ▼           │
        │  ┌─────────────────┐  │
        │  │     Service     │  │
        │  └────────┬────────┘  │
        │           ▼           │
        │  ┌─────────────────┐  │
        │  │   Repository    │  │
        │  └────────┬────────┘  │
        └───────────┼───────────┘
                    |
                    | SQL
                    ▼
        ┌───────────────────────┐
        │       DATABASE        │
        │                       │
        │      PostgreSQL       │
        │                       │
        └───────────────────────┘
```

Essa organização não é a única possível, mas é uma arquitetura bastante utilizada em aplicações corporativas.

## 💻 19. Exemplo Prático: Cadastro de Usuários

Vamos aplicar os conceitos em um cenário simples.

Imagine que estamos desenvolvendo um sistema de cadastro de usuários.

O usuário preenche um formulário:

```text
Nome: Ernesto
E-mail: ernesto@email.com

[ Cadastrar ]
```

### 19.1. Frontend

O frontend captura as informações e envia uma requisição.

```javascript
const usuario = {
  nome: "Ernesto",
  email: "ernesto@email.com",
};

fetch("http://localhost:8080/usuarios", {
  method: "POST",
  headers: {
    "Content-Type": "application/json",
  },
  body: JSON.stringify(usuario),
})
  .then((response) => {
    if (!response.ok) {
      throw new Error("Erro ao cadastrar usuário");
    }

    return response.json();
  })
  .then((data) => {
    console.log("Usuário cadastrado:", data);
  })
  .catch((error) => {
    console.error(error);
  });
```

Observe alguns conceitos:

- `method`: define o método HTTP.
- `headers`: informa os metadados da requisição.
- `JSON.stringify()`: transforma o objeto JavaScript em texto JSON.
- `body`: transporta os dados enviados ao servidor.

### 19.2. Backend com Spring Boot

O backend recebe a requisição por meio de um Controller.

```java
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public Usuario criar(@RequestBody Usuario usuario) {
        return usuarioService.criar(usuario);
    }
}
```

O `@RestController` identifica uma classe responsável por disponibilizar endpoints HTTP.

O `@RequestMapping` define o caminho base.

O `@PostMapping` associa o método a requisições POST.

O `@RequestBody` indica que o corpo da requisição deve ser convertido para um objeto Java.

### 19.3. Service

O Service concentra as regras de negócio.

```java
@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario criar(Usuario usuario) {

        if (usuario.getNome() == null ||
            usuario.getNome().isBlank()) {

            throw new IllegalArgumentException(
                "Nome obrigatório"
            );
        }

        return repository.save(usuario);
    }
}
```

### 19.4. Repository

O Repository é responsável pela comunicação com a persistência.

```java
public interface UsuarioRepository
        extends JpaRepository<Usuario, Long> {
}
```

O Spring Data JPA disponibiliza operações como `save()`, `findById()`, `findAll()` e `deleteById()`.

### 19.5. Fluxo completo

1. O usuário preenche o formulário.
2. O frontend transforma os dados em JSON.
3. O frontend envia um POST para `/usuarios`.
4. O Controller recebe a requisição.
5. O Service valida e processa os dados.
6. O Repository salva o usuário.
7. O banco de dados persiste as informações.
8. O backend retorna uma resposta HTTP.
9. O frontend recebe a resposta e atualiza a interface.

Esse exemplo demonstra como os conceitos de Java que já estudamos podem ser aplicados no desenvolvimento de aplicações web.

**Observação:** o exemplo é didático. Uma aplicação real também deve tratar DTOs, validação, respostas de erro, autenticação e configuração de segurança. O frontend e o backend também precisam estar configurados para permitir a comunicação entre suas origens, quando necessário.

## 🛠️ 20. Tecnologias do Desenvolvimento Web

O desenvolvimento web envolve diversas tecnologias, cada uma com uma finalidade específica.

| Categoria          | Tecnologias                  | Finalidade                                 |
| ------------------ | ---------------------------- | ------------------------------------------ |
| Estrutura          | HTML                         | Construção do conteúdo.                    |
| Estilização        | CSS, Sass                    | Aparência e layout.                        |
| Linguagem frontend | JavaScript, TypeScript       | Lógica no navegador.                       |
| Framework frontend | React, Angular, Vue          | Construção de interfaces.                  |
| Linguagem backend  | Java, JavaScript, Python, C# | Processamento no servidor.                 |
| Framework backend  | Spring Boot, Express, Django | Desenvolvimento do servidor e APIs.        |
| Protocolo          | HTTP, HTTPS                  | Comunicação entre aplicações.              |
| Formato de dados   | JSON, XML                    | Representação e troca de informações.      |
| Banco de dados     | PostgreSQL, MySQL, MongoDB   | Persistência.                              |
| Controle de versão | Git                          | Histórico e colaboração.                   |
| Testes de API      | Postman, Insomnia            | Testar requisições.                        |
| Infraestrutura     | Docker, Nginx                | Execução e disponibilização de aplicações. |
| CI/CD              | GitLab CI/CD, GitHub Actions | Automação de build, testes e deploy.       |

### 20.1. Ferramentas importantes para começar

- **Navegador:** Chrome ou Firefox, utilizando as ferramentas de desenvolvedor.
- **IDE:** IntelliJ IDEA ou VS Code.
- **Cliente HTTP:** Postman ou Insomnia.
- **Controle de versão:** Git e GitHub.
- **Banco de dados:** PostgreSQL.
- **Backend:** Java e Spring Boot.
- **Frontend:** TypeScript com React ou Angular.

## 🔐 21. Boas Práticas

Desenvolver aplicações web não significa apenas fazer o sistema funcionar. É necessário considerar segurança, organização, manutenção e desempenho.

### 21.1. Segurança

- Utilize HTTPS.
- Nunca exponha senhas ou credenciais no frontend.
- Valide os dados no backend.
- Implemente autenticação e autorização adequadas.
- Utilize consultas parametrizadas ou mecanismos seguros de persistência para evitar SQL Injection.
- Proteja informações sensíveis.
- Configure corretamente CORS.
- Armazene senhas utilizando algoritmos apropriados de hash, como Argon2 ou bcrypt.

### 21.2. Organização

- Separe frontend e backend quando a arquitetura exigir essa divisão.
- Mantenha responsabilidades bem definidas.
- Utilize DTOs para controlar os dados expostos pelas APIs.
- Centralize o tratamento de erros.
- Documente endpoints.
- Utilize controle de versão.

### 21.3. Desempenho

- Evite requisições desnecessárias.
- Utilize cache quando apropriado.
- Otimize consultas ao banco de dados.
- Comprima e otimize recursos estáticos.
- Utilize paginação para grandes conjuntos de dados.
- Monitore aplicações em produção.

### 21.4. Testes

- Testes unitários para regras de negócio.
- Testes de integração para componentes e banco de dados.
- Testes de API para validar endpoints.
- Testes de interface para validar fluxos do usuário.

## 🧠 22. Resumo

A Web funciona por meio da comunicação entre clientes e servidores utilizando protocolos e padrões.

Os principais conceitos que devemos guardar são:

| Conceito       | O que faz?                                                |
| -------------- | --------------------------------------------------------- |
| Internet       | Infraestrutura de comunicação entre redes.                |
| Web            | Sistema de recursos e aplicações acessados pela Internet. |
| URL            | Identifica a localização de um recurso.                   |
| DNS            | Resolve nomes de domínio em informações de rede.          |
| IP             | Identifica interfaces de rede.                            |
| Cliente        | Envia requisições.                                        |
| Servidor       | Processa requisições e envia respostas.                   |
| HTTP           | Protocolo de comunicação web.                             |
| HTTPS          | HTTP protegido por TLS.                                   |
| HTML           | Estrutura o conteúdo.                                     |
| CSS            | Define a aparência.                                       |
| JavaScript     | Implementa comportamento no navegador.                    |
| Frontend       | Interface da aplicação.                                   |
| Backend        | Processamento e regras de negócio.                        |
| API            | Interface de comunicação entre sistemas.                  |
| REST           | Estilo arquitetural para sistemas distribuídos.           |
| JSON           | Formato de representação e troca de dados.                |
| Banco de dados | Armazena informações.                                     |

### Fluxo que devemos memorizar

```text
USUÁRIO
   |
   ▼
NAVEGADOR
   |
   ▼
FRONTEND
   |
   | HTTP / HTTPS
   ▼
BACKEND / API
   |
   ▼
REGRAS DE NEGÓCIO
   |
   ▼
BANCO DE DADOS
   |
   ▼
RESPOSTA HTTP
   |
   ▼
FRONTEND ATUALIZA A INTERFACE
```

A ideia central é: **o frontend apresenta e coleta informações, o backend processa as regras de negócio e o banco de dados persiste as informações. A comunicação entre esses componentes ocorre por meio de protocolos e interfaces bem definidas.**

## 📚 23. Referências

- [MDN Web Docs — Como a Web funciona](https://developer.mozilla.org/pt-BR/docs/Learn_web_development/Getting_started/Web_standards/How_the_web_works)
- [MDN Web Docs — HTTP](https://developer.mozilla.org/pt-BR/docs/Web/HTTP)
- [MDN Web Docs — HTML](https://developer.mozilla.org/pt-BR/docs/Web/HTML)
- [MDN Web Docs — CSS](https://developer.mozilla.org/pt-BR/docs/Web/CSS)
- [MDN Web Docs — JavaScript](https://developer.mozilla.org/pt-BR/docs/Web/JavaScript)
- [MDN Web Docs — Fetch API](https://developer.mozilla.org/pt-BR/docs/Web/API/Fetch_API)
- [RFC 9110 — HTTP Semantics](https://www.rfc-editor.org/rfc/rfc9110)
- [RFC 9113 — HTTP/2](https://www.rfc-editor.org/rfc/rfc9113)
- [RFC 9114 — HTTP/3](https://www.rfc-editor.org/rfc/rfc9114)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/index.html)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)

---

**Fim do material — Fundamentos de Desenvolvimento Web.**

# Padrões de Projeto com Spring

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![H2](https://img.shields.io/badge/H2-database-09476B?style=for-the-badge)
![OpenFeign](https://img.shields.io/badge/OpenFeign-integration-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![OpenAPI](https://img.shields.io/badge/OpenAPI-Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

## Sumário

- [Funcionalidades](#funcionalidades)
- [Pré-requisitos](#pré-requisitos)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Tecnologias utilizadas](#tecnologias-utilizadas)
- [Configuração e execução](#configuração-e-execução)
- [Documentação da API](#documentação-da-api)
- [Endpoints disponíveis](#endpoints-disponíveis)

## Funcionalidades

- **Cadastro de clientes:** cria clientes associados a um endereço identificado pelo CEP.
- **Consulta de CEP:** busca os dados do endereço na API ViaCEP quando o CEP ainda não está salvo localmente.
- **Reutilização de endereços:** armazena os endereços consultados e reutiliza os dados nas próximas operações.
- **Operações de clientes:** permite listar, consultar, cadastrar, atualizar e remover clientes.
- **Documentação interativa:** disponibiliza a especificação e a interface Swagger UI.

## Pré-requisitos

- **Java 21**
- **Git**, caso queira clonar o repositório
- Acesso à internet para consultar CEPs não cadastrados na base local

O projeto inclui o Maven Wrapper, portanto não é necessário instalar o Maven separadamente.

## Estrutura do projeto

```text
padroes-projeto-spring/
├── src/
│   ├── main/
│   │   ├── java/com/example/padroes_projeto_spring/
│   │   │   ├── controller/
│   │   │   │   └── ClienteController.java
│   │   │   ├── model/
│   │   │   │   ├── Cliente.java
│   │   │   │   └── Endereco.java
│   │   │   ├── repository/
│   │   │   │   ├── ClienteRepository.java
│   │   │   │   └── EnderecoRepository.java
│   │   │   ├── service/
│   │   │   │   ├── impl/
│   │   │   │   │   └── ClienteServiceImpl.java
│   │   │   │   ├── ClienteService.java
│   │   │   │   └── ViaCepService.java
│   │   │   └── PadroesProjetoSpringApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/example/padroes_projeto_spring/
│           └── PadroesProjetoSpringApplicationTests.java
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Tecnologias utilizadas

- **Java 21:** linguagem da aplicação.
- **Spring Boot:** configuração e execução da aplicação web.
- **Spring Web MVC:** criação dos endpoints REST.
- **Spring Data JPA:** persistência e acesso aos dados.
- **H2:** banco de dados em memória para desenvolvimento.
- **Spring Cloud OpenFeign:** cliente HTTP declarativo para integração com o ViaCEP.
- **Springdoc OpenAPI:** geração da documentação da API e interface Swagger UI.
- **Lombok:** redução de código repetitivo nos modelos.
- **Maven Wrapper:** execução do build sem instalação local do Maven.

## Configuração e execução

Clone o repositório e entre na pasta do projeto. Para iniciar a aplicação:

**Windows (PowerShell):**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/macOS:**

```bash
./mvnw spring-boot:run
```

A API inicia, por padrão, em `http://localhost:8080`. O banco H2 é executado em memória; os dados não são mantidos após o encerramento da aplicação.

Para executar os testes:

**Windows (PowerShell):**

```powershell
.\mvnw.cmd test
```

**Linux/macOS:**

```bash
./mvnw test
```

## Documentação da API

Com a aplicação em execução, acesse:

- **Swagger UI:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- **Especificação OpenAPI:** [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

## Endpoints disponíveis

| Método | Caminho | Descrição | Resposta de sucesso |
| --- | --- | --- | --- |
| `GET` | `/clientes` | Lista os clientes cadastrados | `200 OK` |
| `GET` | `/clientes/{id}` | Busca um cliente pelo ID | `200 OK` |
| `POST` | `/clientes` | Cadastra um cliente e consulta seu CEP no ViaCEP, se necessário | `200 OK` |
| `PUT` | `/clientes/{id}` | Atualiza o nome e o endereço de um cliente | `200 OK` |
| `DELETE` | `/clientes/{id}` | Remove um cliente | `204 No Content` |

### Exemplo de cadastro

Envie uma requisição `POST` para `/clientes` com o nome e o CEP. O ID é gerado pela aplicação e não precisa ser enviado.

```json
{
  "nome": "Ernesto",
  "endereco": {
    "cep": "1234"
  }
}
```

Se o CEP ainda não estiver salvo, a aplicação consulta o ViaCEP e associa o endereço retornado ao cliente. O serviço externo precisa estar acessível para essa primeira consulta.
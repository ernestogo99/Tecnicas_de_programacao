# Todo List API

API REST para gerenciamento de tarefas, desenvolvida em Java com Spring Boot. Permite criar, consultar, atualizar, concluir e excluir tarefas.

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3C3C3C?style=for-the-badge&logo=apachemaven&logoColor=white)
![H2](https://img.shields.io/badge/H2-Database-09476B?style=for-the-badge)
![Swagger](https://img.shields.io/badge/OpenAPI-Swagger-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)

## Sumário

- [Funcionalidades](#funcionalidades)
- [Pré-requisitos](#pré-requisitos)
- [Estrutura do projeto](#estrutura-do-projeto)
- [Tecnologias](#tecnologias)
- [Como executar](#como-executar)
- [Documentação da API](#documentação-da-api)
- [Endpoints](#endpoints)
- [DDD no projeto](#ddd-no-projeto)

## Funcionalidades

- Criar tarefa com título e descrição obrigatórios.
- Listar todas as tarefas ou consultar uma tarefa pelo identificador.
- Atualizar título, descrição e status de uma tarefa.
- Marcar uma tarefa como concluída.
- Excluir uma tarefa.
- Validar os dados recebidos e retornar erros HTTP apropriados.

Os status disponíveis são `PENDING`, `IN_PROGRESS` e `COMPLETED`.

## Pré-requisitos

- **Java 25**
- **Git**, caso queira clonar o repositório

O projeto inclui o Maven Wrapper (`mvnw`/`mvnw.cmd`), portanto não é necessário instalar o Maven separadamente.

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/com/example/todo_list/
│   │   ├── application/
│   │   │   ├── dto/
│   │   │   │   ├── request/       # Dados de entrada da API
│   │   │   │   └── response/      # Dados de saída da API
│   │   │   └── usecases/          # Casos de uso da aplicação
│   │   ├── domain/
│   │   │   ├── enums/             # Status da tarefa
│   │   │   ├── exception/         # Exceções do domínio
│   │   │   └── model/             # Entidade Task
│   │   └── infra/
│   │       ├── dto/               # Respostas de erro
│   │       ├── http/              # Controller e tratamento HTTP
│   │       └── repository/        # Persistência com Spring Data JPA
│   └── resources/
│       └── application.properties
└── test/                          # Testes automatizados
```

## Tecnologias

- **Java 25** — linguagem da aplicação.
- **Spring Boot** — configuração e execução do backend.
- **Spring Web MVC** — criação dos endpoints REST.
- **Spring Data JPA** — acesso e persistência de tarefas.
- **H2** — banco de dados incluído nas dependências do projeto.
- **Jakarta Bean Validation** — validação dos dados de entrada.
- **Springdoc OpenAPI / Swagger UI** — documentação interativa da API.
- **Maven** — gerenciamento de dependências e build.

## Como executar

Na raiz do projeto, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Em Linux ou macOS:

```bash
./mvnw spring-boot:run
```

Para compilar e executar os testes:

```powershell
.\mvnw.cmd clean verify
```

A aplicação fica disponível, por padrão, em `http://localhost:8080`.

## Documentação da API

Com a aplicação em execução, acesse:

- **Swagger UI:** http://localhost:8080/swagger-ui/index.html
- **Especificação OpenAPI:** http://localhost:8080/v3/api-docs

## Endpoints

| Método | Rota | Descrição | Resposta de sucesso |
| --- | --- | --- | --- |
| `POST` | `/tasks` | Cria uma tarefa | `201 Created` |
| `GET` | `/tasks` | Lista as tarefas | `200 OK` |
| `GET` | `/tasks/{id}` | Busca uma tarefa pelo ID | `200 OK` |
| `PUT` | `/tasks/{id}` | Atualiza título, descrição e status | `200 OK` |
| `PATCH` | `/tasks/finish/{id}` | Marca uma tarefa como concluída | `200 OK` |
| `DELETE` | `/tasks/{id}` | Exclui uma tarefa | `204 No Content` |

### Criar tarefa

`POST /tasks`

```json
{
  "title": "Estudar DDD",
  "description": "Revisar os conceitos e a estrutura do projeto"
}
```

### Atualizar tarefa

`PUT /tasks/{id}`

```json
{
  "title": "Estudar DDD",
  "description": "Revisar os conceitos e a estrutura do projeto",
  "status": "IN_PROGRESS"
}
```

Os campos de texto não podem ser vazios. No update, `status` deve ser um dos valores do enum: `PENDING`, `IN_PROGRESS` ou `COMPLETED`.

## DDD no projeto

**DDD (Domain-Driven Design, ou Design Orientado ao Domínio)** é uma abordagem de desenvolvimento que organiza o software em torno das regras e dos conceitos do negócio. Em vez de concentrar tudo em controllers ou serviços genéricos, o código separa responsabilidades para que as regras da aplicação fiquem mais claras e possam evoluir junto com o domínio.

Este projeto aplica uma **estrutura simplificada inspirada em DDD**:

- **Domínio (`domain`)**: representa os conceitos centrais, como a entidade `Task`, os estados possíveis em `TaskStatus` e a exceção de tarefa não encontrada.
- **Aplicação (`application`)**: contém os casos de uso — criar, consultar, atualizar, concluir e excluir tarefas — e os DTOs usados para entrada e saída.
- **Infraestrutura (`infra`)**: integra a aplicação com o mundo externo, incluindo endpoints HTTP, repositório JPA e tratamento das respostas de erro.

Por exemplo, o controller recebe a requisição HTTP e delega a operação a um caso de uso; o caso de uso executa o fluxo e usa o repositório para persistir a tarefa. Essa separação facilita localizar responsabilidades e manter a API, as regras da aplicação e o acesso a dados organizados. Como se trata de uma implementação didática, a entidade de domínio também usa anotações JPA para persistência.
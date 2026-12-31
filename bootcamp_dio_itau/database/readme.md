# Banco de Dados SQL, NoSQL e Integração com APIs REST

## 📑 Sumário

1. [Introdução](#-introdução)
2. [O que é um banco de dados?](#-o-que-é-um-banco-de-dados)
3. [Bancos de dados relacionais (SQL)](#-bancos-de-dados-relacionais-sql)
   - [Características](#características)
   - [Estrutura relacional](#estrutura-relacional)
   - [Principais comandos SQL](#principais-comandos-sql)
   - [Relacionamentos entre tabelas](#relacionamentos-entre-tabelas)
   - [Chaves primárias e estrangeiras](#chaves-primárias-e-estrangeiras)
   - [Normalização](#normalização)
   - [Transações e ACID](#transações-e-acid)
4. [Bancos de dados não relacionais (NoSQL)](#-bancos-de-dados-não-relacionais-nosql)
   - [Características](#características-1)
   - [Tipos de bancos NoSQL](#tipos-de-bancos-nosql)
   - [Exemplos de bancos NoSQL](#exemplos-de-bancos-nosql)
5. [SQL vs NoSQL](#-sql-vs-nosql)
6. [O que é uma API REST?](#-o-que-é-uma-api-rest)
7. [Como uma API REST se conecta ao banco de dados?](#-como-uma-api-rest-se-conecta-ao-banco-de-dados)
8. [Integração com Java e Spring Boot](#-integração-com-java-e-spring-boot)
9. [ORM, JPA e Hibernate](#-orm-jpa-e-hibernate)
10. [Banco de dados e arquitetura de uma aplicação](#-banco-de-dados-e-arquitetura-de-uma-aplicação)
11. [Boas práticas](#-boas-práticas)
12. [Resumo](#-resumo)
13. [Exercícios](#-exercícios)
14. [Referências](#-referências)

---

## 📌 Introdução

Praticamente toda aplicação moderna precisa armazenar e consultar informações.

Por exemplo:

- Sistemas bancários precisam armazenar contas, transações e clientes.
- E-commerces precisam armazenar produtos, pedidos e pagamentos.
- Redes sociais precisam armazenar usuários, publicações e interações.
- Sistemas de gestão precisam armazenar funcionários, departamentos e relatórios.

Para realizar essas operações, utilizamos bancos de dados.

Existem diferentes modelos de bancos de dados, sendo dois dos principais:

- **SQL:** bancos de dados relacionais, que organizam informações em tabelas e utilizam uma estrutura baseada em relacionamentos.
- **NoSQL:** bancos de dados não relacionais, que utilizam diferentes modelos de armazenamento, como documentos, chave-valor, grafos e colunas.

Além disso, aplicações backend frequentemente disponibilizam seus dados por meio de **APIs REST**, que permitem que outros sistemas e aplicações realizem operações utilizando requisições HTTP.

Compreender a relação entre bancos de dados e APIs REST é fundamental para desenvolver aplicações backend.

---

## 🗄️ O que é um banco de dados?

Um banco de dados é uma coleção organizada de informações que podem ser armazenadas, consultadas, atualizadas e removidas.

O gerenciamento dessas informações normalmente é realizado por um **SGBD (Sistema de Gerenciamento de Banco de Dados)**.

O SGBD é o software responsável por administrar o banco de dados, oferecendo recursos para:

- Armazenamento de informações.
- Consulta e manipulação de dados.
- Controle de acesso.
- Gerenciamento de transações.
- Integridade dos dados.
- Recuperação e backup.
- Controle de concorrência.

### Exemplos de SGBDs

<details>
<summary>Principais bancos relacionais</summary>

| Banco de dados  | Característica                                    |
| --------------- | ------------------------------------------------- |
| PostgreSQL      | Relacional, open source e com recursos avançados. |
| MySQL           | Relacional, bastante utilizado em aplicações web. |
| MariaDB         | Relacional, derivado do MySQL.                    |
| Oracle Database | Relacional, utilizado em ambientes corporativos.  |
| SQL Server      | Relacional, desenvolvido pela Microsoft.          |
| SQLite          | Relacional, leve e baseado em arquivo.            |

</details>

<details>
<summary>Principais bancos não relacionais</summary>

| Banco de dados   | Modelo                    |
| ---------------- | ------------------------- |
| MongoDB          | Documentos.               |
| Redis            | Chave-valor.              |
| Apache Cassandra | Colunas largas.           |
| Neo4j            | Grafos.                   |
| Amazon DynamoDB  | Chave-valor e documentos. |

</details>

É importante diferenciar:

- **Banco de dados:** local ou estrutura onde as informações são armazenadas.
- **SGBD:** software responsável por gerenciar essas informações.

---

# 🏛️ Bancos de dados relacionais (SQL)

SQL significa **Structured Query Language**, ou Linguagem de Consulta Estruturada.

É uma linguagem utilizada para definir estruturas, consultar, inserir, atualizar e remover informações em bancos de dados relacionais.

Bancos relacionais organizam os dados em tabelas compostas por linhas e colunas.

### Características

- Dados organizados em tabelas.
- Estrutura normalmente definida por um schema.
- Relacionamentos entre tabelas.
- Utilização de chaves primárias e estrangeiras.
- Suporte a transações.
- Restrições de integridade.
- Consultas utilizando SQL.

### Estrutura relacional

Imagine um sistema de gerenciamento de usuários.

Podemos ter uma tabela chamada `usuarios`:

| id  | nome  | email           |
| --- | ----- | --------------- |
| 1   | João  | joao@email.com  |
| 2   | Maria | maria@email.com |
| 3   | Pedro | pedro@email.com |

Cada elemento representa:

- **Tabela:** conjunto de registros relacionados.
- **Coluna:** atributo ou característica dos registros.
- **Linha:** registro armazenado na tabela.
- **Valor:** informação armazenada em uma coluna de determinado registro.

### Criando uma tabela

Podemos utilizar o comando `CREATE TABLE`:

```sql
CREATE TABLE usuarios (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    idade INTEGER
);
```

Nesse exemplo:

- `BIGINT`: número inteiro de maior capacidade.
- `VARCHAR(100)`: texto com até 100 caracteres.
- `NOT NULL`: impede valores nulos.
- `UNIQUE`: impede valores duplicados na coluna.
- `PRIMARY KEY`: identifica unicamente cada registro.

### Principais comandos SQL

Os comandos SQL podem ser organizados em categorias.

#### 1. DDL — Data Definition Language

Utilizada para definir e modificar estruturas do banco de dados.

| Comando  | Finalidade                                |
| -------- | ----------------------------------------- |
| CREATE   | Criar estruturas.                         |
| ALTER    | Modificar estruturas.                     |
| DROP     | Remover estruturas.                       |
| TRUNCATE | Remover todos os registros de uma tabela. |

Exemplo:

```sql
CREATE TABLE produtos (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    preco DECIMAL(10, 2) NOT NULL
);
```

#### 2. DML — Data Manipulation Language

Utilizada para manipular os registros armazenados.

| Comando | Finalidade           |
| ------- | -------------------- |
| INSERT  | Inserir registros.   |
| UPDATE  | Atualizar registros. |
| DELETE  | Remover registros.   |

**INSERT:**

```sql
INSERT INTO usuarios (id, nome, email, idade)
VALUES (1, 'João', 'joao@email.com', 25);
```

**UPDATE:**

```sql
UPDATE usuarios
SET idade = 26
WHERE id = 1;
```

**DELETE:**

```sql
DELETE FROM usuarios
WHERE id = 1;
```

É importante utilizar `WHERE` quando desejamos alterar ou excluir registros específicos. Sem essa condição, a operação pode afetar todos os registros da tabela.

#### 3. DQL — Data Query Language

Utilizada para consultar informações.

O principal comando é `SELECT`.

```sql
SELECT * FROM usuarios;
```

Selecionando colunas específicas:

```sql
SELECT nome, email
FROM usuarios;
```

Utilizando filtros:

```sql
SELECT *
FROM usuarios
WHERE idade >= 18;
```

Ordenando resultados:

```sql
SELECT *
FROM usuarios
ORDER BY nome ASC;
```

Limitando resultados:

```sql
SELECT *
FROM usuarios
LIMIT 10;
```

#### 4. DCL — Data Control Language

Utilizada para controlar permissões de acesso.

| Comando | Finalidade           |
| ------- | -------------------- |
| GRANT   | Conceder permissões. |
| REVOKE  | Revogar permissões.  |

Exemplo:

```sql
GRANT SELECT ON usuarios TO usuario_app;
```

#### 5. TCL — Transaction Control Language

Utilizada para controlar transações.

| Comando   | Finalidade                                         |
| --------- | -------------------------------------------------- |
| BEGIN     | Iniciar uma transação.                             |
| COMMIT    | Confirmar alterações.                              |
| ROLLBACK  | Desfazer alterações não confirmadas.               |
| SAVEPOINT | Criar um ponto de recuperação dentro da transação. |

Exemplo:

```sql
BEGIN;

UPDATE contas
SET saldo = saldo - 100
WHERE id = 1;

UPDATE contas
SET saldo = saldo + 100
WHERE id = 2;

COMMIT;
```

Se ocorrer um erro antes da confirmação, podemos executar `ROLLBACK` para desfazer as alterações ainda não confirmadas.

---

### Relacionamentos entre tabelas

Uma das principais características dos bancos relacionais é a capacidade de estabelecer relacionamentos entre diferentes tabelas.

Existem três relacionamentos principais:

#### 1. Um para um (1:1)

Um registro de uma tabela está relacionado a, no máximo, um registro de outra tabela, e vice-versa.

Exemplo:

- Uma pessoa possui um documento de identidade principal.
- Um documento pertence a uma pessoa.

#### 2. Um para muitos (1:N)

Um registro de uma tabela pode estar relacionado a vários registros de outra tabela.

Exemplo:

- Um cliente pode possuir vários pedidos.
- Cada pedido pertence a um cliente.

#### 3. Muitos para muitos (N:N)

Vários registros de uma tabela podem estar relacionados a vários registros de outra tabela.

Exemplo:

- Um aluno pode participar de várias disciplinas.
- Uma disciplina pode possuir vários alunos.

Normalmente, esse relacionamento é representado por uma terceira tabela, chamada tabela associativa.

### Exemplo de relacionamento

Imagine um sistema de pedidos.

Tabela `clientes`:

| id  | nome  |
| --- | ----- |
| 1   | João  |
| 2   | Maria |

Tabela `pedidos`:

| id  | valor  | cliente_id |
| --- | ------ | ---------- |
| 101 | 150.00 | 1          |
| 102 | 250.00 | 1          |
| 103 | 300.00 | 2          |

Nesse caso, um cliente pode possuir vários pedidos.

A coluna `cliente_id` permite relacionar cada pedido ao cliente correspondente.

Podemos consultar os dados utilizando `JOIN`:

```sql
SELECT
    clientes.nome,
    pedidos.id,
    pedidos.valor
FROM clientes
INNER JOIN pedidos
    ON clientes.id = pedidos.cliente_id;
```

O `JOIN` permite combinar informações de diferentes tabelas utilizando uma condição de relacionamento.

### Tipos de JOIN

| JOIN            | Funcionamento                                                                                         |
| --------------- | ----------------------------------------------------------------------------------------------------- |
| INNER JOIN      | Retorna registros que possuem correspondência nas duas tabelas.                                       |
| LEFT JOIN       | Retorna todos os registros da tabela da esquerda e suas correspondências na direita.                  |
| RIGHT JOIN      | Retorna todos os registros da tabela da direita e suas correspondências na esquerda.                  |
| FULL OUTER JOIN | Retorna registros correspondentes e não correspondentes das duas tabelas, quando suportado pelo SGBD. |

---

### Chaves primárias e estrangeiras

As chaves são fundamentais para identificar registros e estabelecer relacionamentos.

#### Primary Key (PK)

É a chave primária de uma tabela.

Características:

- Identifica unicamente cada registro.
- Não permite valores duplicados.
- Não permite valores `NULL`.

Exemplo:

```sql
CREATE TABLE usuarios (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(100)
);
```

#### Foreign Key (FK)

É a chave estrangeira.

Ela estabelece um relacionamento entre tabelas, referenciando uma chave candidata, normalmente a chave primária de outra tabela.

Exemplo:

```sql
CREATE TABLE pedidos (
    id BIGINT PRIMARY KEY,
    valor DECIMAL(10, 2),
    cliente_id BIGINT,

    CONSTRAINT fk_pedido_cliente
        FOREIGN KEY (cliente_id)
        REFERENCES clientes(id)
);
```

A chave estrangeira ajuda a garantir a integridade referencial, impedindo que um pedido referencie um cliente inexistente, conforme as regras e restrições configuradas.

---

### Normalização

A normalização é um processo de organização dos dados que busca reduzir redundâncias e evitar problemas de inserção, atualização e exclusão.

Seu objetivo é estruturar as tabelas de maneira consistente.

As formas normais mais conhecidas são:

| Forma normal | Objetivo                                                                                                             |
| ------------ | -------------------------------------------------------------------------------------------------------------------- |
| 1FN          | Garantir valores atômicos e evitar grupos repetitivos.                                                               |
| 2FN          | Estar na 1FN e eliminar dependências parciais de atributos não chave em relação a chaves candidatas.                 |
| 3FN          | Estar na 2FN e eliminar dependências transitivas inadequadas de atributos não chave em relação às chaves candidatas. |

#### Exemplo de problema

Imagine uma tabela que armazena pedidos e informações dos clientes:

| pedido_id | cliente_nome | cliente_email   | produto  |
| --------- | ------------ | --------------- | -------- |
| 1         | João         | joao@email.com  | Notebook |
| 2         | João         | joao@email.com  | Mouse    |
| 3         | Maria        | maria@email.com | Teclado  |

Os dados do João estão repetidos.

Uma alteração no e-mail precisaria ser replicada em vários registros, aumentando o risco de inconsistências.

Uma alternativa é separar as informações:

**Tabela clientes:**

| id  | nome  | email           |
| --- | ----- | --------------- |
| 1   | João  | joao@email.com  |
| 2   | Maria | maria@email.com |

**Tabela pedidos:**

| id  | cliente_id | produto  |
| --- | ---------- | -------- |
| 1   | 1          | Notebook |
| 2   | 1          | Mouse    |
| 3   | 2          | Teclado  |

Assim, as informações dos clientes ficam centralizadas.

**Observação:** normalização não significa que toda redundância seja proibida. Em determinadas situações, a desnormalização é utilizada intencionalmente para melhorar o desempenho de consultas.

---

### Transações e ACID

Uma transação é um conjunto de operações que deve ser tratado como uma unidade lógica de trabalho.

Por exemplo, uma transferência bancária envolve:

1. Debitar o valor da conta de origem.
2. Creditar o valor na conta de destino.

Não seria correto realizar apenas uma dessas operações.

Para garantir a confiabilidade das transações, bancos relacionais tradicionalmente utilizam as propriedades ACID.

| Propriedade                | Significado                                                                |
| -------------------------- | -------------------------------------------------------------------------- |
| Atomicity (Atomicidade)    | Todas as operações são realizadas ou nenhuma é confirmada.                 |
| Consistency (Consistência) | A transação deve preservar as regras de integridade do banco.              |
| Isolation (Isolamento)     | Transações concorrentes devem respeitar o nível de isolamento configurado. |
| Durability (Durabilidade)  | Alterações confirmadas devem persistir, mesmo após falhas.                 |

#### Níveis de isolamento

Os bancos relacionais podem oferecer diferentes níveis de isolamento para controlar como transações concorrentes interagem.

Os níveis definidos pelo padrão SQL são:

- Read Uncommitted.
- Read Committed.
- Repeatable Read.
- Serializable.

Cada nível oferece diferentes garantias e pode apresentar diferentes impactos no desempenho e na concorrência.

---

# 🌐 Bancos de dados não relacionais (NoSQL)

NoSQL significa tradicionalmente **Not Only SQL**.

São bancos de dados que não seguem necessariamente o modelo relacional tradicional baseado em tabelas e relacionamentos.

Eles foram desenvolvidos para atender diferentes necessidades de armazenamento, distribuição, escalabilidade e consulta.

### Características

- Podem utilizar estruturas diferentes de tabelas relacionais.
- Alguns possuem schema flexível.
- Podem facilitar a distribuição dos dados entre diferentes servidores.
- Podem ser adequados para grandes volumes de informações ou padrões específicos de acesso.
- Possuem diferentes modelos de consistência e transação.

É importante entender que NoSQL não significa ausência total de estrutura ou regras. Cada banco possui seu próprio modelo de dados e restrições.

### Tipos de bancos NoSQL

Existem quatro categorias bastante conhecidas.

### 1. Documentos

Armazenam informações em documentos, frequentemente utilizando formatos semelhantes a JSON ou BSON.

Exemplo de documento:

```json
{
  "_id": "123",
  "nome": "João",
  "email": "joao@email.com",
  "idade": 25,
  "enderecos": [
    {
      "cidade": "Fortaleza",
      "estado": "CE"
    }
  ]
}
```

Diferentemente de uma tabela relacional, informações relacionadas podem ser armazenadas dentro do próprio documento.

**Exemplo de banco:** MongoDB.

<details>
<summary>Quando utilizar?</summary>

- Catálogos de produtos com atributos variados.
- Sistemas de conteúdo.
- Aplicações que trabalham com documentos JSON.
- Estruturas que mudam frequentemente.

</details>

### 2. Chave-valor

Armazenam informações associando uma chave a um determinado valor.

Exemplo:

```text
usuario:123 -> "João"
sessao:abc -> "dados_da_sessao"
```

A chave é utilizada para localizar o valor correspondente.

**Exemplo de banco:** Redis.

<details>
<summary>Quando utilizar?</summary>

- Cache.
- Armazenamento de sessões.
- Dados temporários.
- Contadores e estruturas simples de acesso rápido.

</details>

### 3. Colunas largas (Wide-column)

Organizam informações em famílias de colunas, permitindo estruturas distribuídas e diferentes conjuntos de colunas por registro.

São diferentes das tabelas relacionais tradicionais, apesar de utilizarem conceitos de linhas e colunas.

**Exemplo de banco:** Apache Cassandra.

<details>
<summary>Quando utilizar?</summary>

- Grandes volumes de dados distribuídos.
- Sistemas com alta taxa de escrita.
- Aplicações que precisam operar em vários nós.
- Dados acessados por consultas previamente planejadas.

</details>

### 4. Grafos

Armazenam informações utilizando nós e relacionamentos entre eles.

São adequados para representar conexões complexas.

Exemplo:

```text
João ---- AMIGO_DE ---- Maria
  |
  |
SEGUE
  |
  |
Pedro
```

**Exemplo de banco:** Neo4j.

<details>
<summary>Quando utilizar?</summary>

- Redes sociais.
- Sistemas de recomendação.
- Detecção de relacionamentos.
- Análise de conexões entre entidades.
- Grafos de conhecimento.

</details>

---

### Exemplos de bancos NoSQL

<details>
<summary>MongoDB</summary>

<text color="secondary">Banco orientado a documentos</text>

<AsyncImage query="MongoDB logo green official" aspectRatio="16:5" fit="contain"/>

O <https://www.mongodb.com/> MongoDB armazena documentos em coleções, utilizando BSON, uma representação binária semelhante ao JSON.

Exemplo de documento:

```json
{
  "_id": 1,
  "nome": "Maria",
  "idade": 28
}
```

</details>

<details>
<summary>Redis</summary>

<text color="secondary">Banco de dados chave-valor</text>

<AsyncImage query="Redis official logo" aspectRatio="16:5" fit="contain"/>

O <https://redis.io/> Redis é utilizado principalmente para armazenamento em memória, cache, sessões e estruturas de dados.

Exemplo:

```text
SET usuario:1 "Maria"

GET usuario:1
```

</details>

<details>
<summary>Apache Cassandra</summary>

<text color="secondary">Banco de colunas largas</text>

<AsyncImage query="Apache Cassandra official logo" aspectRatio="16:5" fit="contain"/>

O <https://cassandra.apache.org/> Cassandra é um banco distribuído projetado para lidar com grandes volumes de dados e alta disponibilidade.

</details>

<details>
<summary>Neo4j</summary>

<text color="secondary">Banco orientado a grafos</text>

<AsyncImage query="Neo4j official logo" aspectRatio="16:5" fit="contain"/>

O <https://neo4j.com/> Neo4j representa dados por meio de nós, relacionamentos e propriedades.

</details>

---

## ⚖️ SQL vs NoSQL

Não existe um modelo universalmente melhor. A escolha depende das características e necessidades da aplicação.

| Critério        | SQL                                        | NoSQL                                                              |
| --------------- | ------------------------------------------ | ------------------------------------------------------------------ |
| Modelo          | Relacional                                 | Não relacional, com diferentes modelos                             |
| Estrutura       | Geralmente schema definido                 | Pode possuir schema flexível ou específico                         |
| Relacionamentos | Utiliza chaves e JOINs                     | Depende do modelo; pode utilizar documentos, referências ou grafos |
| Transações      | Forte suporte a ACID                       | Depende do banco e de sua configuração                             |
| Escalabilidade  | Pode utilizar escala vertical e horizontal | Muitos são projetados para distribuição horizontal                 |
| Consultas       | SQL                                        | Linguagens e APIs específicas de cada banco                        |
| Exemplos        | PostgreSQL, MySQL                          | MongoDB, Redis, Cassandra                                          |

### Escalabilidade vertical e horizontal

**Escalabilidade vertical (Scale Up):**

Consiste em aumentar os recursos de um servidor existente.

Exemplo:

- Mais memória RAM.
- Mais processadores.
- Mais capacidade de armazenamento.

**Escalabilidade horizontal (Scale Out):**

Consiste em adicionar mais servidores ou nós para distribuir o processamento e o armazenamento.

Exemplo:

- Adicionar novos nós ao cluster.
- Distribuir dados e requisições.
- Replicar informações entre servidores.

Muitos bancos NoSQL foram projetados considerando a escalabilidade horizontal, mas bancos relacionais modernos também podem utilizar diferentes estratégias de distribuição e replicação.

### Quando escolher SQL?

SQL costuma ser uma boa escolha quando:

- Os dados possuem relacionamentos bem definidos.
- Existem regras de integridade importantes.
- Transações complexas são necessárias.
- O sistema trabalha com informações estruturadas.
- Consistência transacional é uma necessidade central.

Exemplos:

- Sistemas bancários.
- Sistemas financeiros.
- Gestão empresarial.
- Sistemas de pedidos e estoque.

### Quando escolher NoSQL?

NoSQL pode ser uma boa escolha quando:

- O modelo de dados se encaixa melhor em documentos, grafos ou chave-valor.
- Existem padrões de consulta específicos que se beneficiam desse modelo.
- A aplicação precisa distribuir grandes volumes de dados.
- A estrutura dos dados varia frequentemente.
- Existem necessidades específicas de desempenho e escalabilidade.

Exemplos:

- Catálogos de produtos flexíveis.
- Cache de aplicações.
- Redes sociais.
- Sistemas de recomendação.

**Importante:** a escolha não deve ser baseada apenas no volume de dados ou na popularidade da tecnologia. É necessário analisar os padrões de leitura e escrita, consistência, transações, operação e custo de manutenção.

---

# 🔌 O que é uma API REST?

API significa **Application Programming Interface**, ou Interface de Programação de Aplicações.

Uma API define um conjunto de regras e contratos que permitem que diferentes sistemas se comuniquem.

REST significa **Representational State Transfer**.

É um estilo arquitetural utilizado para construir sistemas distribuídos, especialmente aplicações que se comunicam por HTTP.

Uma API REST geralmente disponibiliza recursos por meio de URLs e utiliza métodos HTTP para realizar operações.

### Exemplo

Imagine uma API responsável por gerenciar usuários.

Ela pode disponibilizar os seguintes endpoints:

| Método HTTP | Endpoint      | Finalidade                         |
| ----------- | ------------- | ---------------------------------- |
| GET         | `/usuarios`   | Listar usuários.                   |
| GET         | `/usuarios/1` | Buscar usuário por ID.             |
| POST        | `/usuarios`   | Criar usuário.                     |
| PUT         | `/usuarios/1` | Substituir um usuário.             |
| PATCH       | `/usuarios/1` | Atualizar parcialmente um usuário. |
| DELETE      | `/usuarios/1` | Remover um usuário.                |

### Principais métodos HTTP

#### GET

Utilizado para recuperar informações.

Exemplo:

```http
GET /usuarios/1
```

Resposta:

```json
{
  "id": 1,
  "nome": "João",
  "email": "joao@email.com"
}
```

#### POST

Utilizado para solicitar a criação de um recurso.

Requisição:

```http
POST /usuarios
Content-Type: application/json
```

Corpo:

```json
{
  "nome": "Maria",
  "email": "maria@email.com"
}
```

#### PUT

Utilizado para substituir a representação de um recurso existente.

```http
PUT /usuarios/1
Content-Type: application/json
```

```json
{
  "nome": "Maria Silva",
  "email": "maria.silva@email.com"
}
```

#### PATCH

Utilizado para realizar uma atualização parcial.

```http
PATCH /usuarios/1
Content-Type: application/json
```

```json
{
  "nome": "Maria Oliveira"
}
```

#### DELETE

Utilizado para solicitar a remoção de um recurso.

```http
DELETE /usuarios/1
```

### Códigos de status HTTP

As respostas de uma API utilizam códigos de status para indicar o resultado de uma requisição.

| Código | Significado           | Exemplo                                      |
| ------ | --------------------- | -------------------------------------------- |
| 200    | OK                    | Consulta ou operação realizada com sucesso.  |
| 201    | Created               | Recurso criado.                              |
| 204    | No Content            | Operação realizada sem conteúdo na resposta. |
| 400    | Bad Request           | Requisição inválida.                         |
| 401    | Unauthorized          | Autenticação necessária ou inválida.         |
| 403    | Forbidden             | Acesso não autorizado para o usuário.        |
| 404    | Not Found             | Recurso não encontrado.                      |
| 409    | Conflict              | Conflito com o estado atual do recurso.      |
| 500    | Internal Server Error | Erro interno no servidor.                    |

### Características importantes do REST

Uma API REST segue princípios arquiteturais, entre eles:

- **Client-Server:** separação entre cliente e servidor.
- **Stateless:** cada requisição deve conter as informações necessárias para ser processada, sem depender de um contexto de sessão mantido pelo servidor entre requisições.
- **Cacheable:** respostas podem indicar se são armazenáveis em cache.
- **Uniform Interface:** utilização de uma interface uniforme para interação com recursos.
- **Layered System:** a arquitetura pode possuir camadas intermediárias.
- **Code on Demand:** restrição opcional que permite ao servidor fornecer código executável ao cliente.

Uma API que utiliza HTTP e JSON não é automaticamente RESTful. É necessário considerar as restrições arquiteturais do REST.

---

# 🔄 Como uma API REST se conecta ao banco de dados?

Uma API REST normalmente atua como uma camada de comunicação entre o cliente e a lógica de negócio da aplicação.

O cliente não precisa acessar diretamente o banco de dados.

Em vez disso, ele realiza uma requisição HTTP para o backend, que processa a solicitação e executa as operações necessárias no banco.

### Fluxo de comunicação

<AsyncImage query="REST API backend database architecture diagram client HTTP controller service repository database clean architecture" aspectRatio="16:9" width="100%" fit="contain"/>

O fluxo geralmente acontece da seguinte maneira:

1. O cliente envia uma requisição HTTP.
2. O backend recebe a requisição por meio de um endpoint.
3. O Controller interpreta os dados recebidos.
4. O Service executa as regras de negócio.
5. O Repository acessa o banco de dados.
6. O banco executa a operação solicitada.
7. O resultado retorna ao Repository.
8. O Service processa o resultado.
9. O Controller retorna uma resposta HTTP ao cliente.

### Exemplo de fluxo

Imagine que o frontend deseja cadastrar um usuário.

**1. Requisição do frontend:**

```http
POST /usuarios
Content-Type: application/json
```

```json
{
  "nome": "João",
  "email": "joao@email.com"
}
```

**2. Controller recebe a requisição.**

**3. Service executa as regras de negócio.**

Por exemplo:

- Verificar se o e-mail é válido.
- Verificar se o usuário já existe.
- Aplicar regras de cadastro.

**4. Repository solicita a persistência.**

**5. Banco de dados armazena as informações.**

**6. API retorna a resposta:**

```http
HTTP/1.1 201 Created
Content-Type: application/json
```

```json
{
  "id": 1,
  "nome": "João",
  "email": "joao@email.com"
}
```

---

# ☕ Integração com Java e Spring Boot

No ecossistema Java, o Spring Boot facilita a construção de APIs REST e a comunicação com bancos de dados.

Para isso, existem diferentes componentes e bibliotecas.

### Principais tecnologias

| Tecnologia          | Finalidade                                        |
| ------------------- | ------------------------------------------------- |
| Spring Web          | Construção de APIs e endpoints HTTP.              |
| Spring Data JPA     | Abstração para persistência com JPA.              |
| Hibernate           | Implementação de JPA bastante utilizada.          |
| JDBC                | API Java para comunicação com bancos relacionais. |
| PostgreSQL Driver   | Driver JDBC para PostgreSQL.                      |
| Spring Data MongoDB | Integração com MongoDB.                           |
| Bean Validation     | Validação dos dados recebidos.                    |

### Exemplo de dependências Maven

Para uma aplicação com Spring Boot, PostgreSQL e JPA, podemos utilizar:

```xml
<dependencies>

    <!-- Construção de APIs REST -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>

    <!-- Persistência com JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>

    <!-- Driver PostgreSQL -->
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
        <scope>runtime</scope>
    </dependency>

    <!-- Validação -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-validation</artifactId>
    </dependency>

</dependencies>
```

---

## ⚙️ Configurando a conexão com PostgreSQL

No arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/meubanco
spring.datasource.username=postgres
spring.datasource.password=senha

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### Entendendo a configuração

| Propriedade                                  | Finalidade                                               |
| -------------------------------------------- | -------------------------------------------------------- |
| `spring.datasource.url`                      | Endereço de conexão com o banco.                         |
| `spring.datasource.username`                 | Usuário utilizado na conexão.                            |
| `spring.datasource.password`                 | Senha utilizada na conexão.                              |
| `spring.jpa.hibernate.ddl-auto`              | Define o comportamento de validação e geração do schema. |
| `spring.jpa.show-sql`                        | Exibe comandos SQL executados pelo Hibernate.            |
| `spring.jpa.properties.hibernate.format_sql` | Formata os comandos SQL exibidos.                        |

### Opções de ddl-auto

| Valor       | Funcionamento                                     |
| ----------- | ------------------------------------------------- |
| none        | Não realiza gerenciamento automático do schema.   |
| validate    | Valida se o schema é compatível com as entidades. |
| update      | Tenta atualizar o schema conforme as entidades.   |
| create      | Cria o schema ao iniciar.                         |
| create-drop | Cria o schema e o remove ao encerrar o contexto.  |

**Atenção:** em ambientes de produção, é comum utilizar ferramentas de migração, como Flyway ou Liquibase, para controlar a evolução do banco de dados de forma versionada e previsível.

---

## 🧱 Exemplo prático: criando uma API REST com Spring Boot

Vamos criar uma API simples para cadastrar e consultar usuários utilizando PostgreSQL.

### Estrutura do projeto

```text
src/
└── main/
    ├── java/
    │   └── com/exemplo/api/
    │       ├── controller/
    │       │   └── UsuarioController.java
    │       ├── service/
    │       │   └── UsuarioService.java
    │       ├── repository/
    │       │   └── UsuarioRepository.java
    │       ├── model/
    │       │   └── Usuario.java
    │       └── ApiApplication.java
    │
    └── resources/
        └── application.properties
```

### 1. Entidade

Uma entidade representa um objeto persistido no banco de dados.

```java
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;

    public Usuario() {
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
```

A annotation `@Entity` indica ao JPA que a classe representa uma entidade persistente.

A annotation `@Id` identifica a chave primária.

A annotation `@GeneratedValue` define a estratégia de geração do identificador.

### 2. Repository

O Repository é responsável por abstrair o acesso aos dados.

```java
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository
    extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);
}
```

Ao estender `JpaRepository`, recebemos métodos prontos para operações comuns, como:

- `save()`
- `findById()`
- `findAll()`
- `deleteById()`
- `existsById()`

O Spring Data JPA implementa a interface durante a execução.

Também podemos declarar consultas derivadas do nome dos métodos, como `existsByEmail()`.

### 3. Service

O Service concentra as regras de negócio da aplicação.

```java
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public Usuario cadastrar(Usuario usuario) {

        if (repository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException(
                "E-mail já cadastrado"
            );
        }

        return repository.save(usuario);
    }

    public Usuario buscarPorId(Long id) {

        return repository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Usuário não encontrado"
                )
            );
    }
}
```

O Service não precisa conhecer os detalhes de conexão com PostgreSQL. Ele utiliza o contrato disponibilizado pelo Repository.

### 4. Controller

O Controller disponibiliza os endpoints HTTP.

```java
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario cadastrar(@RequestBody Usuario usuario) {
        return service.cadastrar(usuario);
    }

    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }
}
```

### 5. Testando a API

Podemos utilizar ferramentas como Postman, Insomnia ou `curl` para testar os endpoints.

**Cadastrar usuário:**

```bash
curl -X POST http://localhost:8080/usuarios \
-H "Content-Type: application/json" \
-d '{
    "nome": "João",
    "email": "joao@email.com"
}'
```

**Buscar usuário:**

```bash
curl http://localhost:8080/usuarios/1
```

### O que acontece internamente?

Quando enviamos uma requisição para `POST /usuarios`:

1. O Spring identifica o método `cadastrar()` por meio de `@PostMapping`.
2. O JSON recebido é convertido em um objeto `Usuario`.
3. O Controller chama `UsuarioService`.
4. O Service verifica se o e-mail já existe.
5. O Repository utiliza o JPA para persistir a entidade.
6. O Hibernate gera e executa o SQL necessário por meio do JDBC.
7. O resultado é convertido em uma resposta HTTP.

**Observação:** esse exemplo é didático. Em uma API real, é recomendável utilizar DTOs, validação com Bean Validation, tratamento global de exceções e controle adequado das respostas HTTP, evitando expor diretamente entidades JPA.

---

## 🔗 ORM, JPA e Hibernate

Para entender como Java se comunica com bancos relacionais, é importante conhecer três conceitos.

### ORM — Object-Relational Mapping

ORM significa **Object-Relational Mapping**, ou Mapeamento Objeto-Relacional.

É uma técnica que permite relacionar objetos da aplicação com estruturas de bancos de dados relacionais.

Por exemplo:

Classe Java:

```java
public class Usuario {

    private Long id;

    private String nome;

    private String email;
}
```

Tabela SQL correspondente:

```sql
CREATE TABLE usuario (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(100),
    email VARCHAR(150)
);
```

O ORM facilita o mapeamento entre os atributos da classe e as colunas da tabela.

### JPA — Java Persistence API

JPA é uma especificação Java que define um conjunto de interfaces, annotations e regras para persistência de objetos em bancos relacionais.

Ela define como as entidades podem ser mapeadas e como as operações de persistência devem funcionar.

Exemplos de annotations:

| Annotation        | Finalidade                            |
| ----------------- | ------------------------------------- |
| `@Entity`         | Define uma entidade persistente.      |
| `@Id`             | Identifica a chave primária.          |
| `@GeneratedValue` | Define a geração do identificador.    |
| `@Column`         | Configura o mapeamento de uma coluna. |
| `@Table`          | Configura o mapeamento da tabela.     |
| `@OneToOne`       | Relacionamento um para um.            |
| `@OneToMany`      | Relacionamento um para muitos.        |
| `@ManyToOne`      | Relacionamento muitos para um.        |
| `@ManyToMany`     | Relacionamento muitos para muitos.    |

### Hibernate

Hibernate é uma implementação da especificação JPA.

Ele fornece mecanismos para:

- Mapear objetos para tabelas.
- Gerar comandos SQL.
- Gerenciar entidades.
- Executar consultas.
- Controlar operações de persistência.

### Diferença entre JDBC, JPA e Hibernate

| Tecnologia      | Papel                                                            |
| --------------- | ---------------------------------------------------------------- |
| JDBC            | API Java de baixo nível para comunicação com bancos relacionais. |
| JPA             | Especificação de persistência objeto-relacional.                 |
| Hibernate       | Implementação de JPA e framework ORM.                            |
| Spring Data JPA | Abstração do Spring que simplifica o acesso a repositórios JPA.  |

Uma forma simples de entender:

- JDBC fornece mecanismos de comunicação com o banco.
- JPA define contratos e comportamentos para persistência.
- Hibernate implementa esses contratos.
- Spring Data JPA simplifica a utilização dessas funcionalidades.

---

## 🏗️ Banco de dados e arquitetura de uma aplicação

Em aplicações backend, é comum organizar o código em camadas.

Uma arquitetura bastante utilizada em projetos Java com Spring Boot é:

```text
Cliente (Frontend)
       |
       | HTTP / JSON
       v
   Controller
       |
       v
    Service
       |
       v
   Repository
       |
       v
  ORM / Hibernate
       |
       v
  JDBC / Driver
       |
       v
 Banco de Dados
```

### Responsabilidades

| Camada         | Responsabilidade                                              |
| -------------- | ------------------------------------------------------------- |
| Controller     | Receber requisições e retornar respostas HTTP.                |
| Service        | Implementar regras de negócio e coordenar operações.          |
| Repository     | Abstrair operações de persistência.                           |
| ORM            | Realizar o mapeamento entre objetos e estruturas relacionais. |
| Driver         | Permitir a comunicação com o banco.                           |
| Banco de dados | Armazenar e gerenciar as informações.                         |

### Por que separar essas responsabilidades?

Imagine que toda a lógica de uma aplicação esteja concentrada no Controller.

Ele receberia requisições, validaria regras, executaria consultas SQL e controlaria transações.

Isso resultaria em:

- Alto acoplamento.
- Dificuldade para testar.
- Dificuldade para reutilizar regras de negócio.
- Maior complexidade de manutenção.

Separar as camadas permite organizar as responsabilidades e facilitar a evolução da aplicação.

### E quando utilizamos NoSQL?

A arquitetura pode continuar semelhante.

Por exemplo, utilizando MongoDB com Spring Data MongoDB, podemos ter:

- Controller.
- Service.
- Repository.
- Documentos persistidos no MongoDB.

A principal diferença está no modelo de persistência.

Uma entidade JPA tradicional utiliza `@Entity`, enquanto um documento MongoDB geralmente utiliza `@Document`.

Exemplo:

```java
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "usuarios")
public class Usuario {

    @Id
    private String id;

    private String nome;

    private String email;
}
```

Repository:

```java
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UsuarioRepository
    extends MongoRepository<Usuario, String> {
}
```

O Spring Data MongoDB fornece uma abstração semelhante à do Spring Data JPA, mas adaptada ao modelo de documentos.

---

## 🔐 Boas práticas

Ao desenvolver aplicações que utilizam bancos de dados e APIs REST, algumas práticas são importantes.

### Banco de dados

- Escolha o modelo de banco conforme as necessidades da aplicação.
- Utilize chaves primárias e restrições de integridade.
- Modele corretamente os relacionamentos.
- Utilize índices quando necessário para melhorar consultas.
- Evite armazenar informações duplicadas sem justificativa.
- Utilize transações para operações que precisam ser atômicas.
- Realize backups regularmente.
- Utilize ferramentas de migração, como Flyway e Liquibase.
- Evite expor credenciais diretamente no código-fonte.

### APIs REST

- Utilize corretamente os métodos HTTP.
- Retorne códigos de status adequados.
- Utilize DTOs para entrada e saída de dados.
- Valide os dados recebidos.
- Implemente tratamento global de exceções.
- Utilize autenticação e autorização quando necessário.
- Evite expor informações internas do banco.
- Documente endpoints utilizando OpenAPI/Swagger.
- Considere paginação, ordenação e filtros em consultas maiores.

### Integração entre API e banco

- Não permita que o frontend acesse diretamente o banco de dados.
- Concentre as regras de negócio na camada apropriada.
- Utilize Repository para abstrair a persistência.
- Evite executar consultas desnecessárias.
- Utilize parâmetros e mecanismos seguros contra SQL Injection.
- Configure corretamente o gerenciamento de transações.
- Considere o desempenho das consultas e o volume de dados retornados.

### DTO e Entity

Uma entidade representa a estrutura persistida no banco.

Um DTO (Data Transfer Object) representa os dados utilizados para comunicação entre camadas ou sistemas.

Não é obrigatório que os dois tenham a mesma estrutura.

Por exemplo:

**Entity:**

```java
@Entity
public class Usuario {

    @Id
    private Long id;

    private String nome;

    private String email;

    private String senha;
}
```

**DTO de resposta:**

```java
public record UsuarioResponseDTO(
    Long id,
    String nome,
    String email
) {
}
```

Dessa forma, a senha não é exposta na resposta da API.

**Importante:** senhas devem ser armazenadas utilizando algoritmos apropriados de hash, nunca em texto puro.

---

## 📝 Resumo

| Conceito         | Resumo                                                        |
| ---------------- | ------------------------------------------------------------- |
| Banco de dados   | Estrutura utilizada para armazenar informações.               |
| SGBD             | Software que gerencia o banco de dados.                       |
| SQL              | Linguagem utilizada para manipular bancos relacionais.        |
| Banco relacional | Organiza dados em tabelas relacionadas.                       |
| NoSQL            | Categoria de bancos com modelos não relacionais.              |
| Primary Key      | Identifica unicamente um registro.                            |
| Foreign Key      | Estabelece relacionamento entre tabelas.                      |
| JOIN             | Combina dados de diferentes tabelas.                          |
| Normalização     | Organiza dados para reduzir redundância e anomalias.          |
| ACID             | Propriedades relacionadas à confiabilidade das transações.    |
| API              | Interface de comunicação entre sistemas.                      |
| REST             | Estilo arquitetural para sistemas distribuídos.               |
| HTTP             | Protocolo utilizado na comunicação entre cliente e servidor.  |
| ORM              | Técnica de mapeamento entre objetos e estruturas relacionais. |
| JPA              | Especificação Java para persistência objeto-relacional.       |
| Hibernate        | Implementação de JPA e framework ORM.                         |
| JDBC             | API Java para comunicação com bancos relacionais.             |
| DTO              | Objeto utilizado para transferência de dados.                 |
| Repository       | Camada que abstrai o acesso aos dados.                        |

### 💡 Para memorizar

- SQL → dados organizados em tabelas e relacionamentos.
- NoSQL → diferentes modelos de armazenamento.
- REST → comunicação entre sistemas por meio de recursos e operações HTTP.
- Controller → recebe requisições.
- Service → executa regras de negócio.
- Repository → acessa os dados.
- JPA → especificação de persistência.
- Hibernate → implementação ORM.
- JDBC → comunicação Java com bancos relacionais.

---

## 🧠 Exercícios

### 1. Qual é a principal diferença entre bancos SQL e NoSQL?

- A) SQL não permite armazenar textos, enquanto NoSQL permite.
- B) SQL utiliza exclusivamente arquivos, enquanto NoSQL utiliza tabelas.
- C) SQL utiliza o modelo relacional, enquanto NoSQL contempla diferentes modelos não relacionais.
- D) NoSQL não permite realizar consultas.

### 2. Qual é a principal finalidade de uma chave primária (Primary Key)?

- A) Armazenar informações temporárias.
- B) Identificar unicamente cada registro de uma tabela.
- C) Estabelecer obrigatoriamente um relacionamento muitos para muitos.
- D) Impedir que uma tabela possua registros.

### 3. Qual é a finalidade de uma chave estrangeira (Foreign Key)?

- A) Armazenar arquivos externos.
- B) Garantir que todas as colunas sejam únicas.
- C) Estabelecer um relacionamento entre tabelas.
- D) Substituir a chave primária.

### 4. Qual comando SQL é utilizado para consultar informações?

- A) INSERT.
- B) UPDATE.
- C) DELETE.
- D) SELECT.

### 5. Qual comando SQL é utilizado para modificar registros existentes?

- A) UPDATE.
- B) CREATE.
- C) DROP.
- D) SELECT.

### 6. Qual relacionamento permite que um registro de uma tabela esteja associado a vários registros de outra tabela?

- A) Um para um.
- B) Um para muitos.
- C) Muitos para um exclusivamente.
- D) Nenhum relacionamento.

### 7. Qual é a principal finalidade da normalização?

- A) Aumentar a duplicação de informações.
- B) Eliminar a necessidade de chaves primárias.
- C) Organizar os dados e reduzir redundâncias e anomalias.
- D) Impedir a criação de relacionamentos.

### 8. O que significa a propriedade Atomicity do ACID?

- A) Uma transação deve executar todas as suas operações ou nenhuma delas deve ser confirmada.
- B) Uma transação pode executar apenas uma consulta.
- C) Os dados devem ser armazenados exclusivamente em memória.
- D) As transações não podem ocorrer simultaneamente.

### 9. Qual dos seguintes bancos utiliza o modelo orientado a documentos?

- A) Redis.
- B) MongoDB.
- C) Neo4j.
- D) PostgreSQL.

### 10. Qual banco NoSQL utiliza o modelo chave-valor e é bastante utilizado para cache?

- A) Cassandra.
- B) MongoDB.
- C) Redis.
- D) Neo4j.

### 11. Qual modelo de banco de dados é mais adequado para representar conexões complexas entre entidades?

- A) Relacional exclusivamente.
- B) Chave-valor.
- C) Documentos.
- D) Grafos.

### 12. O que significa REST?

- A) Relational Entity Storage Technology.
- B) Representational State Transfer.
- C) Remote Execution Service Technology.
- D) Resource Entity Storage Transfer.

### 13. Qual método HTTP é normalmente utilizado para solicitar a criação de um recurso?

- A) GET.
- B) DELETE.
- C) POST.
- D) OPTIONS.

### 14. Qual código HTTP representa a criação bem-sucedida de um recurso?

- A) 200.
- B) 201.
- C) 400.
- D) 404.

### 15. Em uma arquitetura Spring Boot, qual camada normalmente concentra as regras de negócio?

- A) Controller.
- B) Repository.
- C) Service.
- D) Driver JDBC.

### 16. Qual é a finalidade do Spring Data JPA?

- A) Substituir completamente o banco de dados.
- B) Facilitar a implementação de operações de persistência utilizando JPA.
- C) Criar automaticamente todos os endpoints REST.
- D) Substituir a linguagem SQL.

### 17. Qual alternativa descreve corretamente a relação entre JPA e Hibernate?

- A) JPA é uma implementação do Hibernate.
- B) Hibernate é um banco de dados relacional.
- C) JPA é uma especificação e Hibernate é uma implementação que oferece suporte a ela.
- D) São linguagens de programação diferentes.

### 18. Por que utilizar DTOs em uma API REST?

- A) Para substituir todas as entidades do banco.
- B) Para controlar os dados transferidos entre sistemas e evitar expor diretamente estruturas internas.
- C) Para realizar conexões HTTP diretamente com o banco.
- D) Para eliminar a necessidade de validação.

---

## 📚 Referências

### Bancos de dados e SQL

- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [MySQL Documentation](https://dev.mysql.com/doc/)
- [MongoDB Documentation](https://www.mongodb.com/docs/)
- [Redis Documentation](https://redis.io/docs/)
- [Apache Cassandra Documentation](https://cassandra.apache.org/doc/latest/)
- [Neo4j Documentation](https://neo4j.com/docs/)

### APIs REST e HTTP

- [MDN — HTTP](https://developer.mozilla.org/en-US/docs/Web/HTTP)
- [Fielding — Architectural Styles and the Design of Network-based Software Architectures](https://ics.uci.edu/~fielding/pubs/dissertation/top.htm)
- [OpenAPI Specification](https://spec.openapis.org/oas/latest.html)

### Java e Spring Boot

- [Spring Boot Documentation](https://docs.spring.io/spring-boot/index.html)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/reference/)
- [Spring Data MongoDB](https://docs.spring.io/spring-data/mongodb/reference/)
- [Hibernate Documentation](https://hibernate.org/orm/documentation/)
- [Jakarta Persistence Specification](https://jakarta.ee/specifications/persistence/)

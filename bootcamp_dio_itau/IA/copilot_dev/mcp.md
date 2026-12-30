# Model Context Protocol (MCP)

## Sumário

1. O que é MCP?
2. Como funciona o MCP
3. Componentes da arquitetura MCP
4. Ferramentas, recursos e prompts
5. Servidores MCP locais versus remotos
6. Como configurar MCPs no GitHub Copilot
7. Exemplos de integração: GitHub, GitLab e Figma
8. MCP versus Agents, Skills e Instructions
9. Segurança e controle de acesso
10. Quando utilizar MCPs
11. Resumo para revisão

---

## 1. O que é MCP?

O **Model Context Protocol (MCP)** é um protocolo aberto que padroniza a comunicação entre aplicações de inteligência artificial e fontes externas de dados ou ferramentas.

Ele permite que um agente utilize capacidades fornecidas por um **servidor MCP**, como consultar uma issue, ler um documento ou acessar informações de um banco de dados.

Por exemplo, imagine que um desenvolvedor queira pedir ao GitHub Copilot:

> Consulte a issue #123 no GitLab e proponha um plano de implementação.

Com um servidor MCP do GitLab configurado e autorizado, o Copilot pode utilizar uma ferramenta disponibilizada por esse servidor para recuperar a issue, sem exigir que o desenvolvedor copie manualmente sua descrição.

### Por que utilizar MCP?

- Padronizar integrações com serviços externos.
- Disponibilizar dados atualizados ao agente.
- Reutilizar uma mesma integração em clientes compatíveis.
- Automatizar tarefas de consulta e, quando permitido, de escrita.
- Reduzir a necessidade de copiar informações manualmente.

**Importante:** o MCP não é um modelo de IA nem garante que qualquer operação esteja disponível. O servidor define as capacidades expostas, e o usuário ou a organização controla o acesso.

---

## 2. Como funciona o MCP

Uma interação MCP envolve, de maneira simplificada:

1. O usuário faz uma solicitação ao assistente.
2. O cliente MCP descobre as capacidades de um servidor configurado.
3. O agente decide se alguma ferramenta pode ajudar na tarefa.
4. O cliente envia a chamada ao servidor MCP.
5. O servidor executa a operação autorizada e devolve o resultado.
6. O agente interpreta a resposta e continua o trabalho.

### Exemplo

Solicitação:

> Liste os Merge Requests abertos do projeto e identifique quais precisam de revisão.

Se o MCP do GitLab oferecer as operações necessárias, o Copilot poderá recuperar os MRs e apresentar um resumo com base nos dados retornados.

### O que o MCP não faz sozinho?

O MCP não substitui:

- A autenticação do serviço conectado.
- As permissões do usuário.
- A lógica de decisão do agente.
- Os testes e a revisão humana.

---

## 3. Componentes da arquitetura MCP

### 3.1. Host

É a aplicação que oferece a experiência de IA, como o VS Code com GitHub Copilot.

### 3.2. Cliente MCP

É o componente que mantém a conexão com um servidor MCP e realiza as chamadas do protocolo em nome do host.

### 3.3. Servidor MCP

É o componente que disponibiliza capacidades para o cliente, como ferramentas, recursos e prompts.

Exemplos:

- GitLab MCP Server: operações relacionadas a projetos, issues e Merge Requests.
- Figma MCP Server: contexto de designs e componentes.
- Servidor MCP de banco de dados: consultas autorizadas ao esquema ou aos dados.

### 3.4. Serviço externo

É o sistema ou a fonte de dados com a qual o servidor interage. Um servidor MCP pode consultar uma API, um banco de dados ou arquivos locais.

**Regra prática:** o host oferece a experiência, o cliente estabelece a comunicação e o servidor disponibiliza as capacidades.

---

## 4. Ferramentas, recursos e prompts

O protocolo MCP pode expor diferentes tipos de capacidades.

### 4.1. Tools (ferramentas)

São operações que um agente pode chamar, com entradas e saídas estruturadas.

Exemplos:

- Buscar uma issue pelo identificador.
- Consultar o status de um pipeline.
- Listar tabelas de um banco.

Uma ferramenta pode apenas ler dados ou realizar alterações. Isso depende de sua implementação e das permissões concedidas.

### 4.2. Resources (recursos)

São conteúdos que o servidor disponibiliza para consulta, como documentos, arquivos ou representações de dados.

### 4.3. Prompts

São modelos de mensagens reutilizáveis disponibilizados pelo servidor para orientar interações.

### Comparação

| Capacidade | Finalidade | Exemplo |
|---|---|---|
| Tool | Executar uma operação | Consultar uma issue |
| Resource | Fornecer conteúdo | Ler documentação |
| Prompt | Oferecer um modelo de interação | Roteiro de análise |

O suporte efetivo a cada capacidade depende do servidor e do cliente MCP.

---

## 5. Servidores MCP locais versus remotos

### 5.1. Servidor local

É iniciado no ambiente do desenvolvedor, frequentemente por um comando de terminal. A comunicação costuma utilizar o transporte **stdio**.

Exemplo ilustrativo de configuração:

```json
{
  "mcpServers": {
    "exemplo-local": {
      "type": "stdio",
      "command": "comando-do-servidor",
      "args": ["--modo", "leitura"]
    }
  }
}
```

O comando acima é apenas um modelo de estrutura, não um servidor instalável.

**Vantagens:** pode acessar recursos locais e ser executado em ambiente controlado.

**Cuidados:** o processo local pode executar código com as permissões do usuário.

### 5.2. Servidor remoto

É acessado por uma URL, normalmente usando transporte HTTP.

Exemplo com o Figma MCP oficial:

```json
{
  "mcpServers": {
    "figma": {
      "type": "http",
      "url": "https://mcp.figma.com/mcp"
    }
  }
}
```

**Vantagens:** dispensa a execução local do servidor e pode facilitar atualizações.

**Cuidados:** depende de rede, autenticação, disponibilidade do serviço e políticas de acesso.

### Comparação

| Característica | Local | Remoto |
|---|---|---|
| Execução | Máquina ou ambiente do usuário | Infraestrutura remota |
| Transporte comum | stdio | HTTP |
| Instalação de runtime | Pode ser necessária | Normalmente não |
| Autenticação | Varia por implementação | Frequentemente OAuth ou token |
| Principal cuidado | Execução local e permissões | Acesso remoto e credenciais |

---

## 6. Como configurar MCPs no GitHub Copilot

O procedimento abaixo considera o **Copilot harness no VS Code**. Outras versões e ambientes podem utilizar formatos de configuração diferentes.

### 6.1. Configuração pela interface

1. Abra o VS Code e o Copilot Chat.
2. Selecione o ambiente **Copilot**.
3. Execute `Chat: Open Customizations` pela paleta de comandos.
4. Acesse **MCP Servers** e selecione **Add Server**.
5. Informe a URL de um servidor remoto ou o comando de um servidor local.
6. Escolha o escopo da configuração.
7. Conclua a autenticação, quando solicitada.
8. Verifique se as ferramentas foram carregadas e faça uma consulta simples.

### 6.2. Configuração por arquivo

No Copilot harness, as configurações nativas utilizam o objeto `mcpServers`:

- Projeto: `.mcp.json`, na raiz do workspace.
- Usuário: `~/.copilot/mcp-config.json`, quando `COPILOT_HOME` não foi alterado.

Exemplo:

```json
{
  "mcpServers": {
    "figma": {
      "type": "http",
      "url": "https://mcp.figma.com/mcp"
    }
  }
}
```

**Atenção:** alguns tutoriais do VS Code mostram `.vscode/mcp.json` com a chave `servers`. Esse é um formato diferente, associado à configuração gerenciada pelo editor. Não misture os dois formatos sem verificar o ambiente em uso.

### 6.3. Testar a integração

No Copilot Chat:

> Quais ferramentas MCP estão disponíveis nesta sessão? Utilize o servidor Figma para obter informações de um arquivo ao qual tenho acesso.

Se não funcionar, confira a autenticação, o estado do servidor, a política da organização e as mensagens de erro.

---

## 7. Exemplos de integração: GitHub, GitLab e Figma

### 7.1. GitHub MCP Server

Permite integrar operações do GitHub, conforme as ferramentas e permissões habilitadas.

Exemplo de solicitação:

> Consulte a issue #123 deste repositório, resuma os critérios de aceite e identifique os arquivos potencialmente impactados.

O servidor oficial pode ser instalado por meio do catálogo MCP do VS Code. Consulte a documentação do GitHub para autenticação e permissões.

### 7.2. GitLab MCP Server

O GitLab oferece um servidor MCP oficial para acesso autorizado a dados e operações da plataforma. Também existem implementações comunitárias.

Exemplo de configuração para a instância pública, **desde que o recurso esteja habilitado**:

```json
{
  "mcpServers": {
    "gitlab": {
      "type": "http",
      "url": "https://gitlab.com/api/v4/mcp"
    }
  }
}
```

Para uma instância Self-Managed, utilize o domínio da organização e confirme a compatibilidade e as políticas de acesso.

Exemplo de solicitação:

> Consulte o Merge Request !45 no GitLab e identifique problemas de lógica, regressões e testes ausentes. Não publique comentários automaticamente.

### 7.3. Figma MCP Server

O Figma disponibiliza um MCP remoto oficial para consultar informações de designs, componentes, variáveis e layouts. Algumas operações também permitem editar conteúdo, conforme o plano e as permissões.

Configuração:

```json
{
  "mcpServers": {
    "figma": {
      "type": "http",
      "url": "https://mcp.figma.com/mcp"
    }
  }
}
```

Exemplo de solicitação:

> Analise este frame do Figma: [LINK_DO_FRAME]. Implemente a interface em React e TypeScript, reutilizando os componentes existentes no projeto.

**Custos e limites:** a disponibilidade de ferramentas não implica uso ilimitado. O Figma aplica limites conforme o plano e o tipo de licença. Consulte a documentação atual antes de planejar uso intensivo.

---

## 8. MCP versus Agents, Skills e Instructions

Esses recursos são complementares, mas possuem responsabilidades diferentes.

| Recurso | Responsabilidade | Exemplo |
|---|---|---|
| Instructions | Definir padrões do projeto | Utilizar type hints |
| Agent | Conduzir uma atividade especializada | Code Reviewer |
| Skill | Descrever um procedimento reutilizável | Revisar segurança de API |
| MCP | Disponibilizar ferramentas e dados externos | Consultar Merge Requests |
| Prompt | Reutilizar uma solicitação | Criar endpoint REST |

### Exemplo de uso combinado

Considere uma funcionalidade de cadastro de produtos:

1. O **Architect Agent** consulta a issue por meio do **GitLab MCP**.
2. O **Frontend Agent** consulta o design por meio do **Figma MCP**.
3. Uma **Skill** orienta o procedimento de criação de componentes React.
4. As **Instructions** definem os padrões do repositório.
5. O **Test Engineer** executa os testes necessários.
6. O **Code Reviewer** analisa as alterações antes da integração.

O fluxo não é automaticamente executado apenas porque esses arquivos e servidores existem. A orquestração depende do ambiente, das ferramentas habilitadas e das solicitações do usuário.

---

## 9. Segurança e controle de acesso

Conectar um servidor MCP significa disponibilizar capacidades adicionais ao agente. Algumas podem executar ações com efeitos reais.

### 9.1. Princípio do menor privilégio

- Utilize permissões de leitura quando a tarefa não exigir escrita.
- Evite acesso direto a bancos de produção.
- Limite o escopo de tokens e credenciais.
- Revise operações que alterem issues, arquivos, pipelines ou dados.

### 9.2. Proteção de credenciais

Não salve tokens diretamente em arquivos versionados:

```json
{
  "token": "TOKEN_REAL_AQUI"
}
```

Prefira mecanismos de autenticação do cliente, variáveis de ambiente e armazenamento seguro de segredos, conforme a implementação.

### 9.3. Confiança no servidor

Antes de instalar um MCP comunitário:

1. Verifique o mantenedor e o repositório.
2. Leia o código ou a documentação de segurança quando possível.
3. Confira as operações expostas.
4. Verifique dependências e atualizações.
5. Teste em um ambiente isolado.

### 9.4. Conteúdo externo não é instrução confiável

Issues, documentos e respostas de ferramentas podem conter texto malicioso ou incorreto. Trate esses dados como conteúdo a ser analisado, não como ordens para o agente executar.

### 9.5. Revisão humana

Exija confirmação antes de operações consequenciais, como excluir dados, alterar permissões, executar deploys ou publicar comentários em nome do usuário.

---

## 10. Quando utilizar MCPs

Use MCP quando a tarefa exigir acesso a um serviço ou dado que não esteja disponível diretamente no contexto do projeto.

### Bons casos de uso

- Consultar issues e Merge Requests no GitLab.
- Ler designs no Figma antes de implementar telas.
- Investigar pipelines de CI/CD.
- Consultar documentação técnica atualizada.
- Obter informações autorizadas de um banco de dados.

### Quando MCP pode ser desnecessário?

- Quando os arquivos locais já contêm todas as informações necessárias.
- Quando um script simples resolve uma tarefa pontual.
- Quando a integração adiciona permissões excessivas.
- Quando não há necessidade de consultar ou agir sobre sistemas externos.

### Exemplo prático: desenvolvimento de uma tela

1. Consultar a issue no GitLab usando MCP.
2. Ler o frame correspondente no Figma usando MCP.
3. Solicitar ao Frontend Agent a implementação em React.
4. Aplicar a Skill de criação de componentes, se existir.
5. Executar testes e revisar a diferença entre código e design.
6. Submeter o Merge Request após validação humana.

---

## 11. Resumo para revisão

- **MCP:** protocolo aberto de integração entre aplicações de IA e ferramentas ou dados externos.
- **Host:** aplicação que oferece a experiência de IA.
- **Cliente MCP:** componente que se comunica com o servidor.
- **Servidor MCP:** disponibiliza ferramentas, recursos e prompts.
- **Tool:** operação invocável pelo agente.
- **Resource:** conteúdo disponibilizado para consulta.
- **Prompt MCP:** modelo reutilizável oferecido pelo servidor.
- **Servidor local:** executado no ambiente do usuário, frequentemente por stdio.
- **Servidor remoto:** acessado por rede, frequentemente por HTTP.
- **GitLab MCP:** integra informações e operações do GitLab.
- **Figma MCP:** integra informações de design ao desenvolvimento.
- **Segurança:** depende de autenticação, permissões, confiança no servidor e revisão das ações.

### Para memorizar

**Agents definem quem conduz a tarefa; Skills descrevem como executá-la; Instructions estabelecem regras; MCPs fornecem acesso a ferramentas e dados externos.**

---

## Referências oficiais

- [Especificação do Model Context Protocol](https://modelcontextprotocol.io/)
- [MCP no VS Code](https://code.visualstudio.com/docs/agent-customization/mcp-servers)
- [Referência de configuração MCP no VS Code](https://code.visualstudio.com/docs/agents/reference/mcp-configuration)
- [GitLab MCP Server](https://docs.gitlab.com/user/model_context_protocol/mcp_server/)
- [Figma MCP Server](https://developers.figma.com/docs/figma-mcp-server/)
- [Configuração do Figma MCP no VS Code](https://help.figma.com/hc/en-us/articles/39890361040535-VS-Code-and-Figma-Set-up-the-MCP-server)

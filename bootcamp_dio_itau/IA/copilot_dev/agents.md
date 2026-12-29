# Guia de Utilização dos Agentes do GitHub Copilot

## 1. Objetivo

Este documento define como utilizar os agentes personalizados do GitHub Copilot durante o ciclo de desenvolvimento de software.

O objetivo é estabelecer um fluxo padronizado para:

- Planejamento arquitetural
- Implementação de funcionalidades
- Criação de testes automatizados
- Análise de segurança
- Revisão de código

Cada agente possui responsabilidades específicas e deve atuar dentro de seu escopo.

---

## 2. Estrutura dos Agentes

A estrutura recomendada para o projeto é:

```text
.github/
├── copilot-instructions.md
│
├── instructions/
│   ├── backend.instructions.md
│   ├── frontend.instructions.md
│   ├── security.instructions.md
│   └── tests.instructions.md
│
├── agents/
│   ├── architect.agent.md
│   ├── backend.agent.md
│   ├── test-engineer.agent.md
│   ├── security.agent.md
│   └── reviewer.agent.md
│
└── prompts/
    ├── implement-feature.prompt.md
    └── review-pr.prompt.md
```

### Responsabilidades

| Agente            | Responsabilidade                      |
| ----------------- | ------------------------------------- |
| Architect         | Planejamento e decisões arquiteturais |
| Backend Developer | Implementação de funcionalidades      |
| Test Engineer     | Criação e execução de testes          |
| Security Reviewer | Análise de vulnerabilidades           |
| Code Reviewer     | Revisão de qualidade do código        |

---

# 3. Fluxo de Desenvolvimento

O desenvolvimento deve seguir cinco etapas principais:

1. Planejamento
2. Implementação
3. Testes
4. Segurança
5. Revisão final

Cada etapa possui um agente responsável.

---

# 4. Etapa 1: Planejamento Arquitetural

## Agente responsável

`architect.agent.md`

## Objetivo

Analisar a demanda e definir a melhor abordagem técnica antes da implementação.

## Responsabilidades

- Analisar a arquitetura existente.
- Identificar componentes impactados.
- Definir responsabilidades entre camadas.
- Avaliar alternativas técnicas.
- Identificar riscos arquiteturais.
- Elaborar um plano de implementação.

## Restrições

- Não modificar arquivos.
- Não implementar funcionalidades.
- Não alterar decisões arquiteturais sem justificativa.
- Priorizar padrões existentes no projeto.

## Exemplo de utilização

### Cenário

Implementar autenticação JWT em uma API.

### Prompt

> Analise a arquitetura atual do projeto e proponha uma solução para implementar autenticação JWT.
>
> Considere:
>
> - Clean Architecture
> - Separação de responsabilidades
> - Injeção de dependências
> - Segurança
> - Reutilização de componentes existentes
>
> Identifique:
>
> 1. Componentes necessários.
> 2. Arquivos que precisam ser criados.
> 3. Arquivos que precisam ser modificados.
> 4. Fluxo de autenticação.
> 5. Riscos técnicos.
> 6. Plano de implementação.
>
> Não implemente código nesta etapa.

## Resultado esperado

Um plano técnico contendo:

- Descrição da solução.
- Componentes envolvidos.
- Estrutura proposta.
- Dependências.
- Etapas de implementação.
- Riscos identificados.

## Critério de conclusão

A etapa termina quando existe um plano técnico suficientemente detalhado para orientar a implementação.

---

# 5. Etapa 2: Implementação

## Agente responsável

`backend.agent.md`

## Objetivo

Implementar a funcionalidade conforme a arquitetura e os padrões definidos.

## Responsabilidades

- Implementar regras de negócio.
- Criar endpoints.
- Implementar serviços.
- Integrar repositórios.
- Aplicar validações.
- Tratar erros.
- Executar verificações relacionadas.

## Restrições

- Não modificar componentes fora do escopo.
- Não alterar contratos públicos sem necessidade.
- Não adicionar dependências sem justificativa.
- Não implementar regras de negócio diretamente nas rotas.
- Não ignorar padrões existentes.

## Exemplo de utilização

### Cenário

Implementar a autenticação JWT planejada anteriormente.

### Prompt

> Implemente a autenticação JWT conforme o planejamento arquitetural definido.
>
> Requisitos:
>
> - Seguir Clean Architecture.
> - Utilizar os serviços existentes.
> - Aplicar injeção de dependências.
> - Implementar tratamento de erros.
> - Utilizar type hints.
> - Respeitar os padrões do projeto.
>
> Antes de implementar, analise os arquivos relacionados.
>
> Não modifique componentes fora do escopo.
>
> Ao finalizar, apresente:
>
> 1. Arquivos criados.
> 2. Arquivos modificados.
> 3. Funcionalidades implementadas.
> 4. Verificações executadas.
> 5. Pendências identificadas.

## Resultado esperado

- Funcionalidade implementada.
- Código aderente à arquitetura.
- Alterações documentadas.
- Verificações executadas.

## Critério de conclusão

A implementação deve atender aos requisitos definidos e estar pronta para a etapa de testes.

---

# 6. Etapa 3: Testes Automatizados

## Agente responsável

`test-engineer.agent.md`

## Objetivo

Validar o comportamento da funcionalidade por meio de testes automatizados.

## Responsabilidades

- Criar testes unitários.
- Criar testes de integração.
- Identificar cenários não cobertos.
- Executar testes.
- Analisar falhas.
- Reportar problemas encontrados.

## Restrições

- Não modificar código de produção.
- Não alterar testes apenas para fazê-los passar.
- Evitar mocks desnecessários.
- Não ignorar falhas.
- Não declarar sucesso sem executar os testes.

## Exemplo de utilização

### Cenário

Validar o módulo de autenticação.

### Prompt

> Analise o módulo de autenticação implementado.
>
> Crie testes automatizados utilizando Pytest.
>
> Considere os seguintes cenários:
>
> 1. Login válido.
> 2. Senha incorreta.
> 3. Usuário inexistente.
> 4. Token expirado.
> 5. Token inválido.
> 6. Acesso sem autenticação.
> 7. Acesso com permissões insuficientes.
>
> Utilize o padrão Arrange, Act, Assert.
>
> Execute os testes e apresente:
>
> - Testes criados.
> - Cenários cobertos.
> - Resultados da execução.
> - Falhas identificadas.
> - Recomendações de correção.

## Resultado esperado

- Testes automatizados implementados.
- Cenários positivos e negativos cobertos.
- Resultado da execução documentado.
- Defeitos identificados.

## Critério de conclusão

Os testes relevantes devem passar.

Caso sejam encontrados defeitos, a implementação deve retornar ao agente responsável pelo desenvolvimento.

---

# 7. Etapa 4: Análise de Segurança

## Agente responsável

`security.agent.md`

## Objetivo

Identificar vulnerabilidades e riscos de segurança relacionados à funcionalidade.

## Referências

- OWASP Top 10
- OWASP API Security Top 10
- CWE
- Secure Coding Practices

## Responsabilidades

- Analisar autenticação.
- Analisar autorização.
- Identificar exposição de dados.
- Verificar validação de entradas.
- Identificar possíveis vulnerabilidades.
- Avaliar riscos de dependências.
- Recomendar correções.

## Restrições

- Não modificar código.
- Não executar comandos destrutivos.
- Não expor credenciais encontradas.
- Não afirmar que existe vulnerabilidade sem evidências.
- Não considerar ausência de alertas como garantia de segurança.

## Exemplo de utilização

### Cenário

Analisar a segurança da autenticação JWT.

### Prompt

> Realize uma revisão de segurança do módulo de autenticação.
>
> Utilize como referência:
>
> - OWASP Top 10
> - OWASP API Security Top 10
> - CWE
>
> Verifique:
>
> 1. Falhas de autenticação.
> 2. Falhas de autorização.
> 3. Validação inadequada de tokens.
> 4. Exposição de informações sensíveis.
> 5. Injeção de SQL.
> 6. Tratamento inadequado de erros.
> 7. Configurações inseguras.
>
> Para cada problema identificado, apresente:
>
> - Severidade.
> - Arquivo e localização.
> - Descrição.
> - Evidência.
> - Impacto.
> - Recomendação de correção.
>
> Não modifique arquivos.

## Integração com ferramentas DevSecOps

O agente pode complementar ferramentas como:

| Ferramenta       | Finalidade                                                  |
| ---------------- | ----------------------------------------------------------- |
| Trivy            | Identificação de vulnerabilidades e configurações inseguras |
| Gitleaks         | Detecção de segredos                                        |
| Dependency-Track | Monitoramento de riscos em componentes                      |
| Bandit           | Análise estática de segurança em Python                     |

Os relatórios dessas ferramentas podem ser fornecidos ao agente para análise.

## Resultado esperado

- Relatório de segurança.
- Vulnerabilidades identificadas.
- Evidências.
- Recomendações.
- Priorização das correções.

## Critério de conclusão

Os riscos identificados devem ser avaliados.

Problemas relevantes devem retornar para correção antes da aprovação da funcionalidade.

---

# 8. Etapa 5: Revisão de Código

## Agente responsável

`reviewer.agent.md`

## Objetivo

Realizar uma revisão técnica das alterações antes da integração com a branch principal.

## Responsabilidades

- Identificar possíveis bugs.
- Avaliar legibilidade.
- Identificar duplicações.
- Verificar tratamento de erros.
- Avaliar complexidade.
- Verificar aderência aos padrões.
- Identificar possíveis regressões.

## Restrições

- Não modificar arquivos.
- Não sugerir refatorações irrelevantes.
- Não criar problemas hipotéticos sem justificativa.
- Priorizar problemas que impactem o funcionamento ou a manutenção.

## Exemplo de utilização

### Cenário

Revisar a implementação da autenticação JWT.

### Prompt

> Revise as alterações realizadas no módulo de autenticação em comparação com a branch principal.
>
> Avalie:
>
> 1. Possíveis bugs.
> 2. Regressões.
> 3. Tratamento de erros.
> 4. Legibilidade.
> 5. Duplicação de código.
> 6. Complexidade desnecessária.
> 7. Aderência à arquitetura.
> 8. Qualidade dos testes.
>
> Classifique os problemas em:
>
> - Crítico
> - Importante
> - Sugestão
>
> Apresente evidências e recomendações.
>
> Não modifique arquivos.

## Resultado esperado

- Relatório de revisão.
- Problemas classificados.
- Recomendações objetivas.
- Identificação dos arquivos afetados.

## Critério de conclusão

Os problemas críticos e importantes devem ser resolvidos ou formalmente avaliados antes da aprovação.

---

# 9. Exemplo Completo: Recuperação de Senha

## Demanda

Implementar recuperação de senha por e-mail.

### Passo 1: Architect

**Objetivo:** planejar a solução.

Prompt:

> Analise a arquitetura atual e proponha a implementação de recuperação de senha por e-mail.
>
> Considere:
>
> - Tokens temporários.
> - Expiração dos tokens.
> - Persistência.
> - Integração com serviço de e-mail.
> - Segurança.
>
> Não implemente código.
>
> Apresente um plano técnico detalhado.

**Entrega:** plano arquitetural.

### Passo 2: Backend Developer

**Objetivo:** implementar a funcionalidade.

Prompt:

> Implemente a recuperação de senha conforme o planejamento arquitetural.
>
> Reutilize componentes existentes.
>
> Respeite os padrões do projeto.
>
> Não modifique componentes fora do escopo.
>
> Execute as verificações pertinentes.

**Entrega:** funcionalidade implementada.

### Passo 3: Test Engineer

**Objetivo:** validar a implementação.

Prompt:

> Crie e execute testes automatizados para recuperação de senha.
>
> Considere:
>
> - Token válido.
> - Token expirado.
> - Token inválido.
> - Token reutilizado.
> - Usuário inexistente.
> - Falha no envio de e-mail.
>
> Apresente os resultados dos testes.

**Entrega:** testes automatizados e relatório.

### Passo 4: Security Reviewer

**Objetivo:** avaliar riscos de segurança.

Prompt:

> Analise a segurança do fluxo de recuperação de senha.
>
> Verifique:
>
> - Enumeração de usuários.
> - Reutilização de tokens.
> - Expiração inadequada.
> - Armazenamento inseguro.
> - Exposição de informações.
> - Ausência de limitação de requisições.
>
> Classifique os riscos e apresente recomendações.

**Entrega:** relatório de segurança.

### Passo 5: Code Reviewer

**Objetivo:** realizar revisão final.

Prompt:

> Revise todas as alterações relacionadas à recuperação de senha.
>
> Verifique:
>
> - Bugs.
> - Regressões.
> - Qualidade do código.
> - Aderência aos padrões.
> - Tratamento de erros.
> - Cobertura dos testes.
>
> Não modifique arquivos.

**Entrega:** parecer técnico.

---

# 10. Estratégias de Orquestração

## 10.1. Orquestração Manual

O desenvolvedor seleciona o agente adequado para cada etapa.

Fluxo:

1. Selecionar Architect.
2. Solicitar planejamento.
3. Revisar e aprovar o plano.
4. Selecionar Backend Developer.
5. Solicitar implementação.
6. Selecionar Test Engineer.
7. Executar os testes.
8. Selecionar Security Reviewer.
9. Avaliar os riscos.
10. Selecionar Code Reviewer.
11. Revisar o resultado final.

### Vantagens

- Maior controle.
- Facilidade de revisão.
- Menor risco de alterações inesperadas.
- Melhor rastreabilidade.

### Recomendação

Utilizar inicialmente em projetos que estão adotando agentes personalizados.

---

## 10.2. Delegação para Subagentes

Em ambientes compatíveis, um agente principal pode delegar atividades para agentes especializados.

Exemplo:

1. O agente principal recebe a demanda.
2. Solicita análise arquitetural.
3. Utiliza o planejamento para orientar a implementação.
4. Solicita análise de segurança.
5. Consolida os resultados.

### Atenção

A disponibilidade da delegação e das ferramentas depende do ambiente utilizado.

Nem todos os recursos funcionam da mesma maneira no VS Code, Copilot CLI e Copilot cloud agent.

A delegação não elimina a necessidade de revisão humana.

---

# 11. Boas Práticas

## 11.1. Responsabilidades bem definidas

Cada agente deve possuir um objetivo específico.

Evite criar agentes com responsabilidades excessivamente semelhantes.

## 11.2. Princípio do menor privilégio

Conceda somente as ferramentas necessárias.

Exemplo:

| Agente            | Leitura | Edição | Execução |
| ----------------- | ------- | ------ | -------- |
| Architect         | Sim     | Não    | Não      |
| Backend Developer | Sim     | Sim    | Sim      |
| Test Engineer     | Sim     | Sim    | Sim      |
| Security Reviewer | Sim     | Não    | Não      |
| Code Reviewer     | Sim     | Não    | Não      |

As permissões efetivas dependem das ferramentas e configurações do ambiente.

## 11.3. Centralizar regras globais

Utilize:

`.github/copilot-instructions.md`

Para definir:

- Tecnologias.
- Arquitetura.
- Convenções.
- Padrões de código.
- Regras gerais.

Evite duplicar essas informações em todos os agentes.

## 11.4. Exigir evidências

Os agentes de revisão devem apresentar:

- Arquivo.
- Localização.
- Problema.
- Evidência.
- Impacto.
- Recomendação.

## 11.5. Evitar alterações fora do escopo

Agentes de implementação devem modificar somente os arquivos necessários.

## 11.6. Não confiar apenas na análise dos agentes

Utilize ferramentas automatizadas para complementar as análises:

- Pytest
- Ruff
- Mypy
- Trivy
- Gitleaks
- Bandit

## 11.7. Versionar os agentes

Mantenha os arquivos `.agent.md` no repositório.

Revise alterações nas instruções dos agentes como qualquer outra mudança relevante do projeto.

---

# 12. Checklist de Desenvolvimento

## Planejamento

- [ ] Demanda compreendida.
- [ ] Arquitetura analisada.
- [ ] Componentes impactados identificados.
- [ ] Riscos técnicos avaliados.
- [ ] Plano de implementação definido.

## Implementação

- [ ] Funcionalidade implementada.
- [ ] Padrões arquiteturais respeitados.
- [ ] Tratamento de erros implementado.
- [ ] Alterações restritas ao escopo.
- [ ] Verificações executadas.

## Testes

- [ ] Testes unitários criados.
- [ ] Testes de integração avaliados.
- [ ] Cenários positivos cobertos.
- [ ] Cenários negativos cobertos.
- [ ] Testes executados.
- [ ] Falhas corrigidas.

## Segurança

- [ ] Autenticação revisada.
- [ ] Autorização revisada.
- [ ] Entradas validadas.
- [ ] Dados sensíveis protegidos.
- [ ] Vulnerabilidades avaliadas.
- [ ] Riscos relevantes tratados.

## Revisão Final

- [ ] Código revisado.
- [ ] Possíveis regressões avaliadas.
- [ ] Padrões do projeto verificados.
- [ ] Problemas críticos resolvidos.
- [ ] Alterações prontas para integração.

---

# 13. Referências Oficiais

- [Custom Agents no VS Code](https://code.visualstudio.com/docs/agent-customization/custom-agents)
- [Referência dos arquivos de agentes](https://code.visualstudio.com/docs/agents/reference/custom-agent-file-reference)
- [Configuração de agentes no GitHub Copilot](https://docs.github.com/pt/copilot/reference/custom-agents-configuration)
- [Agentes no Copilot CLI](https://docs.github.com/pt/copilot/how-tos/copilot-cli/customize-copilot/create-custom-agents-for-cli)

---

# 14. Conclusão

A utilização de agentes personalizados permite organizar o desenvolvimento em responsabilidades especializadas.

O fluxo recomendado é:

1. **Architect:** planejar.
2. **Backend Developer:** implementar.
3. **Test Engineer:** testar.
4. **Security Reviewer:** analisar riscos.
5. **Code Reviewer:** revisar.

O objetivo não é substituir o desenvolvedor, mas tornar o processo mais consistente, rastreável e alinhado aos padrões do projeto.

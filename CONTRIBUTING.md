# Como contribuir

Toda mudança segue o mesmo fluxo: **issue → branch → commits → pull request → merge**. Nada entra na `main` sem PR.

## 1. Branches

Crie a branch a partir da `main` atualizada, com o tipo e o número da issue:

```
<tipo>/<numero-da-issue>-<descricao-curta>
```

Exemplos: `feat/9-tarifa-progressiva`, `docs/4-glossario`, `chore/23-multi-modulo`.

```bash
git switch main
git pull
git switch -c feat/9-tarifa-progressiva
```

## 2. Commits (Conventional Commits)

Formato:

```
<tipo>(<escopo opcional>): <descrição no imperativo, minúscula, sem ponto final>
```

| Tipo | Quando usar | Exemplo |
| --- | --- | --- |
| `feat` | Nova funcionalidade | `feat(dominio): calcula tarifa progressiva por faixa` |
| `fix` | Correção de bug | `fix(api): retorna 404 para imóvel inexistente` |
| `test` | Apenas testes | `test(dominio): cobre virada de hidrômetro` |
| `refactor` | Muda código sem mudar comportamento | `refactor(dominio): extrai calculadora de consumo` |
| `docs` | Documentação | `docs: adiciona glossário do domínio` |
| `chore` | Configuração, dependências, build | `chore: configura projeto maven do domínio` |
| `ci` | Pipelines de integração contínua | `ci: executa testes maven em pull requests` |
| `style` | Formatação, sem mudar lógica | `style(web): padroniza indentação do css` |
| `perf` | Melhoria de desempenho | `perf(db): cria índice em leitura por imóvel` |

Escopos usados no projeto: `dominio`, `db`, `api`, `web`, `legado`, `mobile`, `ci`.

Mudança que quebra compatibilidade: use `!` após o tipo e explique no rodapé.

```
feat(api)!: renomeia campo matricula para codigoImovel

BREAKING CHANGE: clientes da API precisam usar o novo nome do campo.
```

Boas práticas:

- Commits pequenos, cada um com uma única intenção.
- A descrição completa a frase "Este commit vai...": `adiciona`, `corrige`, `remove`.

## 3. Pull requests

- **Título** no padrão Conventional Commits, resumindo a issue: `feat(dominio): cálculo de tarifa progressiva por categoria`.
- **Descrição** pelo template (`.github/pull_request_template.md`), terminando com:

```
Closes #N
```

`Closes #N` fecha a issue automaticamente quando o PR é mesclado na `main`. Se o PR resolve mais de uma issue, use uma linha para cada: `Closes #4` e `Closes #5`.

Antes de pedir revisão:

- [ ] Todos os critérios de aceite da issue estão atendidos
- [ ] Os testes passam localmente
- [ ] A branch está atualizada com a `main`

O merge é sempre feito com **Squash and merge**: todos os commits da branch viram um único commit na `main`, com o título do PR como mensagem. Por isso o título do PR precisa seguir o Conventional Commits.

O GitHub apaga a branch remota automaticamente após o merge. Para apagar a cópia local:

```bash
git switch main
git pull
git branch -D feat/9-tarifa-progressiva
git fetch --prune
```

O `-D` (maiúsculo) é necessário porque, após um squash, o Git local não reconhece a branch como mesclada. Use apenas depois de confirmar que o PR foi mesclado. O `--prune` remove as referências locais das branches que o GitHub já apagou.

## 4. Board do projeto

O trabalho é acompanhado no GitHub Projects:

| Coluna | Significado |
| --- | --- |
| Backlog | Ainda não planejada para a fase atual |
| Ready | Planejada para a fase atual, pronta para começar |
| In Progress | Em desenvolvimento (no máximo 1 por vez) |
| In Review | PR aberto aguardando revisão |
| Done | PR mesclado e issue fechada |

No início de cada fase (milestone), as issues dela vão de Backlog para Ready. As automações do projeto movem os cards: issue criada vai para Backlog, PR vinculado leva a issue para In Review, e merge ou fechamento levam para Done.

# Gerenciador de Rotina

Projeto Final de Engenharia de Software (SOFT) — UDESC
Alunos: Paulo Henrique Gomes de Senna e Leonardo Floriani

## A ideia
Aplicação de console em Java para organizar as tarefas da rotina, com prazos,
prioridades e repetição (diária, semanal ou mensal).

## O que o sistema faz
Menu no terminal com 5 opções:
1. **Nova tarefa:** título, prazo (dd/mm/aaaa), prioridade (BAIXA, MEDIA, ALTA) e
   repetição (NENHUMA, DIARIA, SEMANAL, MENSAL).
2. **Listar tarefas:** do prazo mais próximo para o mais distante; no mesmo dia, a de
   maior prioridade primeiro. As atrasadas aparecem com `<< ATRASADA`.
3. **Concluir tarefa:** se ela se repete, a próxima ocorrência é criada na hora.
4. **Remover tarefa.**
5. **Ver atrasadas.** Ao abrir o programa, ele também avisa se há tarefas atrasadas.

Os dados ficam **só em memória** enquanto o programa roda. Ao abrir, ele já carrega
3 tarefas de exemplo (uma delas atrasada) para a demonstração.

## Classes (8)
```
src/
  Main.java                 menu do terminal
  GerenciadorTarefas.java   lista de tarefas: adicionar, buscar, remover, listar, atrasadas, concluir
  Tarefa.java               uma tarefa (título, prazo, prioridade, repetição, estado)
  EstadoTarefa.java         padrão State (classe abstrata)
  Pendente.java             estado inicial; pode ser concluída
  Concluida.java            estado final
  Prioridade.java           enum: BAIXA, MEDIA, ALTA
  Recorrencia.java          enum: NENHUMA, DIARIA, SEMANAL, MENSAL
docs/diagrama_classes.puml  diagrama de classes (PlantUML)
lib/                        jars do JUnit 4
```
**Padrão State:** o status da tarefa é um objeto (`Pendente` ou `Concluida`, filhas de
`EstadoTarefa`). Cada estado sabe se pode ser concluído; concluir duas vezes dá erro.

## Como rodar e testar
Requisito: Java 17 ou superior (JDK). No terminal do VS Code (PowerShell), use `.\` antes
do nome do arquivo; no Prompt de Comando, não precisa.

| O que fazer | Comando |
|---|---|
| Rodar o programa | `executar.bat` |
| Rodar todos os testes | `testar.bat` |
| Rodar uma classe de teste | `testar.bat NomeDaClasse` (ex.: `testar.bat TarefaTest`) |

No Linux/macOS: `./executar.sh` e `./testar.sh`.

São 20 testes JUnit 4 em 3 classes: `TarefaTest`, `EstadoTarefaTest` e
`GerenciadorTarefasTest`. Se tudo passar, a última linha mostra `OK (20 tests)`.

# Roteiro de sessões curtas — Java com Spring

Pensado para dias de folga do plantão 12x36. Uma sessão por vez, sem pressa.

| Sessão | Tempo | Objetivo | Sinal de conclusão |
|---|---:|---|---|
| 1 | 30 min | Rodar o projeto e chamar GET /tarefas | API responde no navegador ou curl |
| 2 | 40 min | Criar tarefas com POST e ver no H2 | Tarefa aparece na tabela do console |
| 3 | 40 min | Ler TarefaController linha a linha | Você explica cada anotação em voz alta |
| 4 | 45 min | Ler Service e Repository | Você desenha o fluxo Controller → Service → Banco |
| 5 | 40 min | Rodar mvn test e ler os testes | Testes verdes e você sabe o que cada um prova |
| 6 | 45 min | Adicionar campo prioridade | POST aceita prioridade e teste novo passa |
| 7 | 40 min | Buscar só concluídas | GET /tarefas?concluida=true funciona |
| 8 | 45 min | Trocar H2 por PostgreSQL local | API grava e lê no Postgres |
| 9 | 30 min | Revisar README com suas palavras | README explica o projeto sem copiar |
| 10 | 45 min | Publicar evolução e ver CI verde | GitHub Actions aprovado no repositório |

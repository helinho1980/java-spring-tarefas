# Java Spring Tarefas

API REST pequena e completa de tarefas, feita para praticar Java 21, Spring Boot 3, Spring Data JPA e banco SQL H2.

## Rodar
Requisitos: Java 21 e Maven.

```bash
mvn spring-boot:run
```
API em http://localhost:8080/tarefas e console H2 em http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:tarefas`, usuário `sa`, senha vazia).

## Testes
```bash
mvn test
```

## Exemplos
```bash
curl -X POST http://localhost:8080/tarefas -H "Content-Type: application/json" -d '{"titulo":"Estudar Spring","descricao":"Sessao de 40 minutos"}'
curl http://localhost:8080/tarefas
curl http://localhost:8080/tarefas/1
curl -X PUT http://localhost:8080/tarefas/1 -H "Content-Type: application/json" -d '{"titulo":"Estudar Spring","descricao":"Feito","concluida":true}'
curl -X DELETE http://localhost:8080/tarefas/1
```

## Estrutura
Controller recebe HTTP, Service guarda as regras, Repository fala com o banco SQL via JPA. Veja `ROTEIRO.md` para praticar em sessões curtas.

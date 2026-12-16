package br.com.helio.tarefas;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class TarefaServiceTest {
 @Autowired TarefaService service;
 @Test void gravaELeDoBancoSql(){Tarefa t=service.criar(new Tarefa("Ler do banco","H2"));assertNotNull(t.getId());assertEquals("Ler do banco",service.buscar(t.getId()).getTitulo());}
}

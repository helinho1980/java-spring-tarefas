package br.com.helio.tarefas;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/tarefas")
public class TarefaController {
 private final TarefaService service;
 public TarefaController(TarefaService service){this.service=service;}
 @GetMapping public List<Tarefa> listar(){return service.listar();}
 @GetMapping("/{id}") public Tarefa buscar(@PathVariable Long id){return service.buscar(id);}
 @PostMapping public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa t){return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(t));}
 @PutMapping("/{id}") public Tarefa atualizar(@PathVariable Long id,@Valid @RequestBody Tarefa t){return service.atualizar(id,t);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> apagar(@PathVariable Long id){service.apagar(id);return ResponseEntity.noContent().build();}
}

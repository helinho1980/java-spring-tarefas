package br.com.helio.tarefas;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class TarefaService {
 private final TarefaRepository repo;
 public TarefaService(TarefaRepository repo){this.repo=repo;}
 public List<Tarefa> listar(){return repo.findAll();}
 public Tarefa buscar(Long id){return repo.findById(id).orElseThrow(()->new TarefaNaoEncontradaException(id));}
 public Tarefa criar(Tarefa t){t.setConcluida(false);return repo.save(t);}
 public Tarefa atualizar(Long id,Tarefa dados){Tarefa t=buscar(id);t.setTitulo(dados.getTitulo());t.setDescricao(dados.getDescricao());t.setConcluida(dados.isConcluida());return repo.save(t);}
 public void apagar(Long id){repo.delete(buscar(id));}
}

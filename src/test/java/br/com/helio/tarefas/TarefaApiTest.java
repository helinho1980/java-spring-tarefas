package br.com.helio.tarefas;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class TarefaApiTest {
 @Autowired MockMvc mvc;
 @Test void criaListaAtualizaEApaga() throws Exception {
  String body=mvc.perform(post("/tarefas").contentType(MediaType.APPLICATION_JSON).content("{\"titulo\":\"Estudar Spring\",\"descricao\":\"Sessao curta\"}"))
   .andExpect(status().isCreated()).andExpect(jsonPath("$.titulo").value("Estudar Spring")).andReturn().getResponse().getContentAsString();
  String id=body.replaceAll(".*\"id\":(\\d+).*","$1");
  mvc.perform(get("/tarefas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].titulo").exists());
  mvc.perform(put("/tarefas/"+id).contentType(MediaType.APPLICATION_JSON).content("{\"titulo\":\"Estudar Spring\",\"descricao\":\"Feito\",\"concluida\":true}"))
   .andExpect(status().isOk()).andExpect(jsonPath("$.concluida").value(true));
  mvc.perform(delete("/tarefas/"+id)).andExpect(status().isNoContent());
  mvc.perform(get("/tarefas/"+id)).andExpect(status().isNotFound());
 }
 @Test void tituloVazioRetorna400() throws Exception {
  mvc.perform(post("/tarefas").contentType(MediaType.APPLICATION_JSON).content("{\"titulo\":\"\"}")).andExpect(status().isBadRequest());
 }
}

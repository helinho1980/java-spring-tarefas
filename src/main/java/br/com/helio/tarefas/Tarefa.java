package br.com.helio.tarefas;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
public class Tarefa {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank(message="titulo e obrigatorio") @Size(max=120) private String titulo;
 @Size(max=500) private String descricao;
 private boolean concluida;
 public Tarefa(){}
 public Tarefa(String titulo,String descricao){this.titulo=titulo;this.descricao=descricao;}
 public Long getId(){return id;} public String getTitulo(){return titulo;} public void setTitulo(String t){titulo=t;}
 public String getDescricao(){return descricao;} public void setDescricao(String d){descricao=d;}
 public boolean isConcluida(){return concluida;} public void setConcluida(boolean c){concluida=c;}
}

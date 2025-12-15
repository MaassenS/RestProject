package exemplo.modelDomain;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "tarefa")
@NamedQueries({
    @NamedQuery(name = "Tarefa.listarTodas", query = "SELECT t FROM Tarefa t"),
    @NamedQuery(name = "Tarefa.buscarPorId", query = "SELECT t FROM Tarefa t WHERE t.id = :id")
})
public class Tarefa implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String descricao;
    private boolean concluida;
    private int prioridade; // Ex: 1=Alta, 2=Média, 3=Baixa

    // Construtores
    public Tarefa() {
    }

    public Tarefa(int id, String descricao, boolean concluida, int prioridade) {
        this.id = id;
        this.descricao = descricao;
        this.concluida = concluida;
        this.prioridade = prioridade;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }
}

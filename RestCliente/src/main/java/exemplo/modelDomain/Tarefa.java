package exemplo.modelDomain;

// Classe espelho da entity no server
// Usada pelo GSON para serialyze e deserialyze o JSON.
public class Tarefa {

    private int id;
    private String descricao;
    private boolean concluida;
    private int prioridade;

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

    @Override
    public String toString() {
        return "Tarefa{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", concluida=" + concluida +
                ", prioridade=" + prioridade +
                '}';
    }
}

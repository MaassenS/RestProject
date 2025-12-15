package exemplo.dao;

import exemplo.modelDomain.Tarefa;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;

public class TarefaDao {

    private EntityManagerFactory emf;
    private EntityManager em;

    public TarefaDao() {
        this.emf = Persistence.createEntityManagerFactory("exemplo_RestWebServer_jar_v1PU");
        this.em = emf.createEntityManager();
    }

    public boolean inserir(Tarefa tarefa) {
        try {
            this.em.getTransaction().begin();
            this.em.persist(tarefa);
            this.em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (this.em.getTransaction().isActive()) {
                this.em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public boolean atualizar(Tarefa tarefa) {
        try {
            this.em.getTransaction().begin();
            this.em.merge(tarefa);
            this.em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (this.em.getTransaction().isActive()) {
                this.em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public Tarefa getTarefaPorId(int id) {
        try {
            return em.createNamedQuery("Tarefa.buscarPorId", Tarefa.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null; // Retorna nulo se não encontrar, para o Servlet tratar como 404
        }
    }

    public boolean excluir(int id) {
        Tarefa tarefa = this.getTarefaPorId(id);
        if (tarefa == null) {
            return false; // Não encontrou a tarefa para excluir
        }
        try {
            this.em.getTransaction().begin();
            this.em.remove(tarefa);
            this.em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (this.em.getTransaction().isActive()) {
                this.em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    public List<Tarefa> listarTarefas() {
        List<Tarefa> lista = em.createNamedQuery("Tarefa.listarTodas", Tarefa.class)
                .getResultList();
        return new ArrayList<>(lista);
    }
}

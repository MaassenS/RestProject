package exemplo.restcliente.cliente;

import exemplo.modelDomain.Tarefa;
import java.util.List;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.GenericType;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class TarefaRestCliente {

    private WebTarget baseTarget;
    private Client client;

    public TarefaRestCliente(String url) {
        this.client = ClientBuilder.newClient();
        this.baseTarget = client.target(url);
    }

    public List<Tarefa> listarTarefas() {
        Response response = baseTarget.request(MediaType.APPLICATION_JSON).get();
        if (response.getStatus() != Response.Status.OK.getStatusCode()) {
            throw new RuntimeException("Erro ao listar tarefas. Status: " + response.getStatus());
        }
        return response.readEntity(new GenericType<List<Tarefa>>() {});
    }

    public Tarefa getTarefaPorId(int id) {
        WebTarget targetComId = baseTarget.queryParam("id", id);
        Response response = targetComId.request(MediaType.APPLICATION_JSON).get();
        if (response.getStatus() != Response.Status.OK.getStatusCode()) {
            throw new RuntimeException("Erro ao buscar tarefa por ID. Status: " + response.getStatus());
        }
        return response.readEntity(Tarefa.class);
    }

    public boolean inserir(Tarefa tarefa) {
        Response response = baseTarget.request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(tarefa, MediaType.APPLICATION_JSON));
        return response.getStatus() == Response.Status.CREATED.getStatusCode();
    }

    public boolean alterar(Tarefa tarefa) {
        Response response = baseTarget.request(MediaType.APPLICATION_JSON)
                .put(Entity.entity(tarefa, MediaType.APPLICATION_JSON));
        return response.getStatus() == Response.Status.OK.getStatusCode();
    }

    public boolean delete(int id) {
        WebTarget targetComId = baseTarget.queryParam("id", id);
        Response response = targetComId.request().delete();
        return response.getStatus() == Response.Status.OK.getStatusCode();
    }
}

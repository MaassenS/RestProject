package exemplo.restcliente.teste;

import exemplo.modelDomain.Tarefa;
import exemplo.restcliente.cliente.TarefaRestCliente;

public class TesteCliente {

    public static void main(String[] args) {
        final String API_URL = "http://localhost:8080/RestWebServer/tarefa";
        TarefaRestCliente cliente = new TarefaRestCliente(API_URL);

        System.out.println("--- Testando a API de Tarefas ---");

        // 1. Inserir uma nova tarefa
        System.out.println("\n1. Inserindo nova tarefa...");
        Tarefa novaTarefa = new Tarefa(0, "Aprender a refatorar um projeto REST", false, 1);
        boolean inseriu = cliente.inserir(novaTarefa);
        System.out.println("Resultado da inserção: " + inseriu);

        // 2. Listar tarefas para encontrar a que foi inserida
        System.out.println("\n2. Listando tarefas...");
        Tarefa tarefaDoBanco = cliente.listarTarefas().stream()
                .filter(t -> "Aprender a refatorar um projeto REST".equals(t.getDescricao()))
                .findFirst()
                .orElse(null);

        if (tarefaDoBanco == null) {
            System.out.println("ERRO: Tarefa inserida não foi encontrada na listagem.");
            return;
        }
        System.out.println("Tarefa encontrada: " + tarefaDoBanco);

        // 3. Alterar a tarefa (marcar como concluída)
        System.out.println("\n3. Alterando a tarefa (marcando como concluída)...");
        tarefaDoBanco.setConcluida(true);
        tarefaDoBanco.setDescricao("Projeto REST refatorado com sucesso!");
        boolean alterou = cliente.alterar(tarefaDoBanco);
        System.out.println("Resultado da alteração: " + alterou);

        // 4. Buscar a tarefa por ID para confirmar a alteração
        System.out.println("\n4. Buscando tarefa por ID para confirmação...");
        Tarefa tarefaConfirmada = cliente.getTarefaPorId(tarefaDoBanco.getId());
        System.out.println("Tarefa confirmada: " + tarefaConfirmada);

        // 5. Deletar a tarefa para limpar o ambiente
        System.out.println("\n5. Deletando a tarefa...");
        boolean deletou = cliente.delete(tarefaConfirmada.getId());
        System.out.println("Resultado da deleção: " + deletou);

        System.out.println("\n--- FIM DO TESTE ---");
    }
}

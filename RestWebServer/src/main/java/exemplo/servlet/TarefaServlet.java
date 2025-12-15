package exemplo.servlet;

import com.google.gson.Gson;
import exemplo.dao.TarefaDao;
import exemplo.modelDomain.Tarefa;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.stream.Collectors;

@WebServlet("/tarefa")
public class TarefaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private final Gson gson = new Gson();

    // GET -> Lista todas as tarefas e Busca a tarefa com id 1
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        TarefaDao tarefaDao = new TarefaDao();
        String idParam = req.getParameter("id");

        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                Tarefa tarefa = tarefaDao.getTarefaPorId(id);
                if (tarefa != null) {
                    resp.setStatus(HttpServletResponse.SC_OK);
                    resp.getWriter().println(gson.toJson(tarefa));
                } else {
                    resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    resp.getWriter().println("{\"message\": \"Tarefa não encontrada\"}");
                }
            } catch (NumberFormatException e) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().println("{\"message\": \"ID inválido\"}");
            }
        } else {
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().println(gson.toJson(tarefaDao.listarTarefas()));
        }
    }

    // POST -> Cria nova tarefa
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String requestBody = req.getReader().lines().collect(Collectors.joining(System.lineSeparator()));
        Tarefa tarefa = gson.fromJson(requestBody, Tarefa.class);
        
        TarefaDao tarefaDao = new TarefaDao();

        if (tarefaDao.inserir(tarefa)) {
            resp.setStatus(HttpServletResponse.SC_CREATED);
            resp.getWriter().println("{\"message\": \"true\"}");
        } else {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().println("{\"message\": \"false\"}");
        }
    }

    // PUT -> Atualiza tarefa
    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String requestBody = req.getReader().lines().collect(Collectors.joining(System.lineSeparator()));
        Tarefa tarefa = gson.fromJson(requestBody, Tarefa.class);

        TarefaDao tarefaDao = new TarefaDao();

        if (tarefaDao.atualizar(tarefa)) {
            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().println("{\"message\": \"true\"}");
        } else {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().println("{\"message\": \"false\"}");
        }
    }

    // DELETE -> Deleta tarefa
    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        String idParam = req.getParameter("id");
        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println("{\"message\": \"Parâmetro 'id' é obrigatório para exclusão.\"}");
            return;
        }

        try {
            int id = Integer.parseInt(idParam);
            TarefaDao tarefaDao = new TarefaDao();
            if (tarefaDao.excluir(id)) {
                resp.setStatus(HttpServletResponse.SC_OK);
                resp.getWriter().println("{\"message\": \"true\"}");
            } else {
                resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
                resp.getWriter().println("{\"message\": \"Tarefa com id '" + id + "' não encontrada para exclusão.\"}");
            }
        } catch (NumberFormatException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println("{\"message\": \"ID inválido\"}");
        }
    }
}

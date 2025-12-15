# Projeto REST: Gerenciador de Tarefas (To-Do List)

Bem-vindo ao projeto! Esta é uma aplicação **full-stack** desenvolvida em Java que demonstra uma API RESTful para gerenciamento de tarefas, completa com um frontend web interativo.

## O Que o Programa Faz?

O projeto simula uma aplicação de "To-Do List" e é composto por duas partes principais:

1.  **`RestWebServer` (O Backend):**
    *   Um serviço web que roda em um servidor Apache Tomcat.
    *   Expõe uma API REST no endpoint `/tarefa` para criar, ler, atualizar e deletar tarefas.
    *   Usa **JPA (EclipseLink)** para persistir os dados em um banco de dados **MySQL**.
    *   **Cria automaticamente o banco de dados `rest_api_db` e a tabela `tarefa`** se eles não existirem.

2.  **`RestCliente` (O Cliente de Teste):**
    *   Um aplicativo de console que executa um teste automatizado de ponta a ponta na API, garantindo que todas as operações (CRUD) estão funcionando como esperado.

---

## Como Executar a Aplicação (Guia Rápido)

### Passo 1: Pré-requisitos

1.  **MySQL:** Você precisa ter um servidor MySQL rodando na sua máquina.
2.  **Credenciais:** Se o seu usuário e senha do MySQL não forem `root` e `123123`, você precisará abrir o arquivo `RestWebServer/src/main/resources/META-INF/persistence.xml` e atualizar as credenciais.

### Passo 2: Executar o Script de Implantação

Este projeto inclui um script que automatiza todo o processo. Nenhuma configuração de banco de dados manual é necessária.

*   **No Windows:**
    *   Execute o arquivo `Deploy_Windows.bat`.
*   **No Linux/macOS:**
    *   Execute o arquivo `CliqueAqui_Deploy_WebApp.sh` (pode ser necessário dar permissão com `chmod +x CliqueAqui_Deploy_WebApp.sh`).

### O Que Acontece em Seguida?

O script cuidará de tudo para você:

*   Compilará o projeto do servidor (`RestWebServer`).
*   Copiará a nova versão para o Tomcat.
*   Iniciará o Tomcat.
*   **Após 15 segundos, ele abrirá automaticamente o seu navegador** na página da aplicação: `http://localhost:8080/RestWebServer/`.

Você verá a interface da sua lista de tarefas, pronta para ser usada!

---

### Para Testar Apenas a API (Opcional)

Se você quiser verificar se a API está funcionando sem a interface gráfica:

1.  Certifique-se de que o servidor está no ar (após executar o script de deploy).
2.  No seu IDE, abra o projeto `RestCliente`.
3.  Execute o método `main` da classe `TesteCliente.java`.
4.  Observe o console do seu IDE para ver o resultado dos testes automatizados.

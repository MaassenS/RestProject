document.addEventListener('DOMContentLoaded', () => {
    // URL revertida para a versão completa e explícita
    const apiUrl = 'http://localhost:8080/RestWebServer/tarefa';
    const form = document.getElementById('nova-tarefa-form');
    const listaTarefas = document.getElementById('lista-tarefas');

    // --- FUNÇÕES DE INTERAÇÃO COM A API ---

    const buscarTarefas = async () => {
        try {
            const response = await fetch(apiUrl);
            if (!response.ok) {
                throw new Error('Erro ao buscar tarefas: ' + response.statusText);
            }
            const tarefas = await response.json();
            renderizarTarefas(tarefas);
        } catch (error) {
            console.error('Falha na busca de tarefas:', error);
        }
    };

    const adicionarTarefa = async (descricao, prioridade) => {
        const novaTarefa = {
            descricao: descricao,
            concluida: false,
            prioridade: prioridade
        };

        try {
            const response = await fetch(apiUrl, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(novaTarefa)
            });

            if (response.ok) {
                buscarTarefas(); // Atualiza a lista
            } else {
                throw new Error('Erro ao adicionar tarefa');
            }
        } catch (error) {
            console.error('Falha ao adicionar tarefa:', error);
        }
    };

    const alterarTarefa = async (tarefa) => {
        try {
            const response = await fetch(apiUrl, {
                method: 'PUT',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(tarefa)
            });

            if (!response.ok) {
                throw new Error('Erro ao alterar tarefa');
            }
        } catch (error) {
            console.error('Falha ao alterar tarefa:', error);
        }
    };

    const deletarTarefa = async (id) => {
        try {
            const response = await fetch(`${apiUrl}?id=${id}`, {
                method: 'DELETE'
            });

            if (response.ok) {
                buscarTarefas(); // Atualiza a lista
            } else {
                throw new Error('Erro ao deletar tarefa');
            }
        } catch (error) {
            console.error('Falha ao deletar tarefa:', error);
        }
    };

    // --- FUNÇÃO PARA RENDERIZAR A LISTA ---

    const renderizarTarefas = (tarefas) => {
        listaTarefas.innerHTML = ''; // Limpa a lista antes de renderizar
        tarefas.sort((a, b) => a.prioridade - b.prioridade || a.id - b.id); // Ordena por prioridade

        tarefas.forEach(tarefa => {
            const item = document.createElement('li');
            item.className = 'tarefa-item';
            if (tarefa.concluida) {
                item.classList.add('concluida');
            }

            // Checkbox para concluir
            const checkbox = document.createElement('input');
            checkbox.type = 'checkbox';
            checkbox.checked = tarefa.concluida;
            checkbox.addEventListener('change', () => {
                tarefa.concluida = checkbox.checked;
                alterarTarefa(tarefa).then(() => {
                    item.classList.toggle('concluida', checkbox.checked);
                });
            });

            // Descrição da tarefa
            const descricaoSpan = document.createElement('span');
            descricaoSpan.className = 'descricao';
            descricaoSpan.textContent = tarefa.descricao;

            // Prioridade
            const prioridadeSpan = document.createElement('span');
            prioridadeSpan.className = `prioridade prioridade-${tarefa.prioridade}`;
            prioridadeSpan.textContent = `P${tarefa.prioridade}`;

            // Botão de deletar
            const deleteBtn = document.createElement('button');
            deleteBtn.className = 'delete-btn';
            deleteBtn.innerHTML = '&times;'; // Símbolo 'x'
            deleteBtn.addEventListener('click', () => {
                deletarTarefa(tarefa.id);
            });

            item.appendChild(checkbox);
            item.appendChild(descricaoSpan);
            item.appendChild(prioridadeSpan);
            item.appendChild(deleteBtn);
            listaTarefas.appendChild(item);
        });
    };

    // --- EVENT LISTENERS ---

    form.addEventListener('submit', (e) => {
        e.preventDefault();
        const descricaoInput = document.getElementById('descricao-tarefa');
        const prioridadeInput = document.getElementById('prioridade-tarefa');
        
        const descricao = descricaoInput.value.trim();
        const prioridade = parseInt(prioridadeInput.value, 10);

        if (descricao) {
            adicionarTarefa(descricao, prioridade);
            descricaoInput.value = '';
            prioridadeInput.value = '3';
            descricaoInput.focus();
        }
    });

    // --- CARGA INICIAL ---
    buscarTarefas();
});

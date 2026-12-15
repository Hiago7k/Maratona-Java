package CollectionsEGenercis.LaboratorioCollections;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private List<String> tarefas = new ArrayList<>();

    public void adicionarTarefa(String tarefa) {
        if (tarefa == null || tarefa.isEmpty()) {
            System.out.printf("Tarefa não pode ser vazia%n");
            return;
        }
        tarefas.add(tarefa);
    }

    public void removerTarefa(String tarefa) {
        boolean removeu = false;

        for (String t : tarefas) {
            if (tarefa.equals(t)) {
                System.out.printf("Removendo tarefa %s%n", t);
                tarefas.remove(t);
                removeu = true;
            }
        }

        if (!removeu) {
            System.out.printf("Tarefa não encontrada na lista%n");
        }
    }

    public void listarTarefas() {
        int quantidadetotalTarefas = 0;

        for (int i = 0; i < tarefas.size(); i++) {
            System.out.printf("Indice %d Tarefa %s%n", i, tarefas.get(i));
            quantidadetotalTarefas++;
        }
        System.out.printf("Total de tarefas %d%n", quantidadetotalTarefas);
    }

    public void buscarTarefaIndice(int indice) {
        boolean achou = false;
        for (int i = 0; i < tarefas.size(); i++) {
            if (indice == i) {
                System.out.printf("Achou: %s - indice %d%n", tarefas.get(i), i);
                achou = true;
            }
        }

        if (!achou) {
            System.out.printf("Nenhuma tarefa com esse indice foi encontrada%n");
        }
    }

    public boolean verificarTarefaExiste(String tarefa) {
        for (String t : tarefas) {
            if (tarefa.equals(t)) {
                return true;
            }
        }
        return false;
    }

}

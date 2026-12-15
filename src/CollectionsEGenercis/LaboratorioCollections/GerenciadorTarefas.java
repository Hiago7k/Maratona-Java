package CollectionsEGenercis.LaboratorioCollections;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorTarefas {
    private List<String> tarefas = new ArrayList<>();

    public void adicionarTarefa(String tarefa){
        if (tarefa == null || tarefa.isEmpty()){
            System.out.printf("Tarefa não pode ser vazia%n");
            return;
        }

        System.out.printf("Tarefa adicionada na lista%n");
        tarefas.add(tarefa);

    }

}

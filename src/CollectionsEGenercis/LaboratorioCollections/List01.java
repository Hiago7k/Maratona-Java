package CollectionsEGenercis.LaboratorioCollections;

public class List01 {
    static void main() {
        GerenciadorTarefas gT = new GerenciadorTarefas();


        gT.adicionarTarefa("Estudar Java");
        gT.adicionarTarefa("Estudar POO");
        gT.adicionarTarefa("Estudar SQL");

        gT.removerTarefa("Estudar POO");
       // gT.listarTarefas();
        gT.buscarTarefaIndice(1);
      //  gT.listarTarefas();

        System.out.println(gT.verificarTarefaExiste("Estudar Java"));
    }
}

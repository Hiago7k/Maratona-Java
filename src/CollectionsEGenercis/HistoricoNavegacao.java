package CollectionsEGenercis;

import java.util.LinkedList;
import java.util.List;

public class HistoricoNavegacao {
    private List<String> paginasVisitas = new LinkedList<>();
    private List<String> historico = new LinkedList<>();

    public void visitar(String pagina) {
        paginasVisitas.add(pagina);
    }

    public void exibirPaginaAtual() {
        if (paginasVisitas.isEmpty()){
            return;
        }
        System.out.println(paginasVisitas.getLast());
    }


    public void voltarPaginaAnterior() {
        if (paginasVisitas.size() == 1) {
            System.out.printf("Erro está na primeira página%n");
            return;
        }

        historico.add(paginasVisitas.getLast());
        paginasVisitas.removeLast();

    }

    public void avancarPagina(){
        if (historico.isEmpty()){
            System.out.printf("Nenhuma página para avançar%n");
            return;
        }

        paginasVisitas.add(historico.getLast());
        historico.removeLast();
        System.out.printf("Página atual %s%n", paginasVisitas.getLast());

    }
}

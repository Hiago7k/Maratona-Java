package CollectionsEGenercis.LaboratorioCollections;

import CollectionsEGenercis.HistoricoNavegacao;

public class List02 {
    static void main() {
        HistoricoNavegacao historico = new HistoricoNavegacao();
        historico.visitar("Google");
        historico.visitar("Youtube");
        historico.visitar("Github");


        historico.voltarPaginaAnterior();
        historico.voltarPaginaAnterior();


        historico.avancarPagina();
        historico.avancarPagina();


       historico.exibirPaginaAtual();

    }
}

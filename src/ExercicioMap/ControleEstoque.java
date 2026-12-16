package ExercicioMap;

import java.util.HashMap;
import java.util.Map;

public class ControleEstoque {
    private Map<Integer, Integer> estoque = new HashMap<>();

    public void cadastrarProduto(Integer id, Integer qtd) {

        if (qtd < 0) {
            System.out.printf("Erro quantidade negativa%n");
            return;
        }

        if (estoque.containsKey(id)) {
            System.out.printf("Já esta cadastro!%n");
            return;
        }

        System.out.printf("Produto, cadastrado!%n");
        estoque.put(id, qtd);

    }


    public void consultarId(Integer id) {
        if (!estoque.containsKey(id)) {
            System.out.printf("Produto não existe%n");
            return;
        }


        System.out.printf("%s%n", estoque.get(id));
    }

    public void atualizarQuantidadeProduto(Integer id, Integer qtd) {
        if (!estoque.containsKey(id)) {
            System.out.printf("Produto não existe%n");
            return;

        }

        System.out.printf("Atualizando quantidade%n");
        estoque.put(id, qtd);
    }

    public void remvoerProduto(Integer id) {
        if (!estoque.containsKey(id)) {
            System.out.printf("Erro produto não existe%n");
            return;
        }

        System.out.printf("Removido%n");
        estoque.remove(id);
    }

    public void exibirProdutos() {
        System.out.printf("---- Exibindo todos os Produtos ----%n");
        for (var items : estoque.entrySet()) {
            System.out.printf("ID %d - Estoque %d%n", items.getKey(), items.getValue());
        }
    }
}

package ExercicioMap;

import java.util.HashMap;
import java.util.Map;

public class ControleEstoque {
    private Map<Integer, Integer> estoque = new HashMap<>();

    public void cadastrarProduto(Integer id, Integer qtd){

        if (qtd < 0){
            System.out.printf("Erro quantidade negativa%n");
            return;
        }

        if (estoque.containsKey(id)){
            System.out.printf("Já esta cadastro!%n");
            return;
        }

        System.out.printf("Produto, cadastrado!%n");
        estoque.put(id, qtd);

    }
}

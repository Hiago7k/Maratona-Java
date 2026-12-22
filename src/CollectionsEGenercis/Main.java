package CollectionsEGenercis;

import java.io.IOException;
import java.util.*;

public class Main {
    static void main() {


        try {
            int numero = 10 / 0;
            // a exceção não condiz com o catch
            // no entanto o finally é executado mesmo assim
            // depois o programa morre
        }catch (StackOverflowError e){
            System.out.printf("Erro%s");
        }finally {
            System.out.printf("Continua%n");
        }


        // Lista Encadeada
        List<Integer> lista = new LinkedList<>();

        // Array List
        List<Integer> lista02 = new ArrayList<>();

        // Lista Generica
        List<Object> listaGenericas = new ArrayList<>();

        // hash Map
        //<k, v> key e value
        Map<Integer, String> listaDeCompras = new HashMap<>();

        // Adicionar item no map
        listaDeCompras.put(1, "Arroz");
        listaDeCompras.put(2, "Feijão");
        listaDeCompras.put(3, "Carne");
        listaDeCompras.put(3, "Picanha"); // ele sobrescreve a o Valor
        //listaDeCompras.putIfAbsent(3, "Alcatra"); so adicionar caso não exista

        System.out.printf("%s%n", listaDeCompras);

        // iterar sobre um hash map


        // Exibie as keys
        for (Integer chave : listaDeCompras.keySet()){
            System.out.printf("%d%n", chave);
        }

        // iterar para mostrar os valores
        for (String valor : listaDeCompras.values()){
            System.out.printf("%s%n", valor);
        }

        for (var elementos : listaDeCompras.entrySet()){
            System.out.printf("Key: %d - Value: %s%n", elementos.getKey(), elementos.getValue());
        }

    }
}

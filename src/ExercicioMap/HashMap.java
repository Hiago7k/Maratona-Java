package ExercicioMap;

public class HashMap {
    static void main() {
        ControleEstoque controleEstoque = new ControleEstoque();

        controleEstoque.cadastrarProduto(10, 20);
        controleEstoque.cadastrarProduto(20, 15);
        controleEstoque.consultarId(10);

        controleEstoque.atualizarQuantidadeProduto(10, 8);
        controleEstoque.consultarId(10);
        controleEstoque.remvoerProduto(20);

        controleEstoque.exibirProdutos();
    }
}

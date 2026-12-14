package PineappleStore;

import java.util.InputMismatchException;
import java.util.MissingFormatArgumentException;
import java.util.Scanner;

public class Menu {
    private int opcao = -1;
    private final Scanner teclado = new Scanner(System.in);


    public void start() {

        do {
            try{
                exibeMenu();

                switch (opcao) {
                    case 1:
                        System.out.printf("--- Cadastro de Cliente ---%n");
                        break;
                    case 2:
                        System.out.printf("--- Cadastro de Vendedor ---%n");
                        break;
                    case 3:
                        System.out.printf("--- Cadastro de Produto ---%n");
                        break;
                    case 4:
                        System.out.printf("--- Lista de Produtos ---%n");
                        break;
                    case 5:
                        System.out.printf("--- Pesquisa de Produto ---%n");
                        break;
                    case 6:
                        System.out.printf("--- Deposito de saldo ---%n");
                        break;
                    case 7:
                        System.out.printf("--- Realizar pedido ---%n");
                        break;
                    case 8:
                        System.out.printf("--- Adicionar produto ao pedido ---%n");
                        break;
                    case 9:
                        System.out.printf("--- Finalizar pedido ---%n");
                        break;
                    case 10:
                        System.out.printf("--- Consultar histórico de pedidos ---%n");
                        break;
                    case 11:
                        System.out.printf("--- Consultar Estoque ---%n");
                        break;
                    case 0:
                        System.out.printf("Até logo%n");
                        break;
                    default:
                        System.out.printf("Por gentileza digite uma opção valida%n");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.printf("Ops ocorreu algum problema, %s%n", e.getMessage());
                teclado.nextLine();
            }

        } while (opcao != 0);


    }

    public void exibeMenu() {
        System.out.printf("%n");
        System.out.printf("========== PINEAPPLE STORE ==========%n");
        System.out.printf("%n");
        System.out.printf("1 - Cadastrar cliente%n");
        System.out.printf("2 - Cadastrar vendedor%n");
        System.out.printf("3 - Cadastrar produto%n");
        System.out.printf("4 - Listar produtos%n");
        System.out.printf("5 - Pesquisar produto%n");
        System.out.printf("6 - Adicionar saldo ao cliente%n");
        System.out.printf("7 - Criar pedido%n");
        System.out.printf("8 - Adicionar produto ao pedido%n");
        System.out.printf("9 - Finalizar pedido%n");
        System.out.printf("10 - Consultar histórico de pedidos%n");
        System.out.printf("11 - Consultar estoque%n");
        System.out.printf("10 - Encerrar sistema%n");
        System.out.printf("%n");
        System.out.printf("=====================================\n%n");
        opcao = teclado.nextInt();
        teclado.nextLine();
    }
}

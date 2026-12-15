package ExercicioSet;

import java.util.LinkedHashSet;

public class Eventos {
    private LinkedHashSet<String> eventoA = new LinkedHashSet();
    private LinkedHashSet<String> eventoB = new LinkedHashSet();

    private LinkedHashSet<String> intersecao = new LinkedHashSet();


    public void adicionarPessoaEventoA(String pessoa) {
        eventoA.add(pessoa);
    }

    public void adicionarPessoaEventoB(String pessoa) {
        eventoB.add(pessoa);
    }


    public void ExibirEventoA() {
        System.out.printf("---- Evento A ----%n");
        for (String p : eventoA) {
            System.out.printf("%s%n", p);
        }
    }

    public void ExibirEventoB() {
        System.out.printf("---- Evento B ----%n");

        for (String p : eventoB) {
            System.out.printf("%s%n", p);
        }
    }


    public void intersecao(){
        intersecao.addAll(eventoA);
        intersecao.retainAll(eventoB);

        for (String s : intersecao){
            System.out.printf("%s%n", s);
        }

    }



}

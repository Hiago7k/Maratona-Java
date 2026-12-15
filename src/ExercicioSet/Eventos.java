package ExercicioSet;

import java.util.LinkedHashSet;

public class Eventos {
    private LinkedHashSet<String> eventoA = new LinkedHashSet();
    private LinkedHashSet<String> eventoB = new LinkedHashSet();

    private LinkedHashSet<String> intersecao = new LinkedHashSet();
    private LinkedHashSet<String> uniao = new LinkedHashSet();
    private LinkedHashSet<String> exclusiveA = new LinkedHashSet();
    private LinkedHashSet<String> exclusiveB = new LinkedHashSet();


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


    public void intersecao() {
        intersecao.addAll(eventoA);
        intersecao.retainAll(eventoB);

        for (String s : intersecao) {
            System.out.printf("%s%n", s);
        }
    }

    public void uniao() {
        uniao.addAll(eventoA);
        uniao.addAll(eventoB);

        for (String s : uniao) {
            System.out.printf("%s%n", s);
        }
    }

    public void exclusivoA() {
        exclusiveA.addAll(eventoA);
        exclusiveA.removeAll(eventoB);

        for (String s : exclusiveA) {
            System.out.printf("%s%n", s);
        }
    }

    public void exclusivoB() {
        exclusiveB.addAll(eventoB);
        exclusiveB.removeAll(eventoA);

        for (String s : exclusiveB) {
            System.out.printf("%s%n", s);
        }

    }


}

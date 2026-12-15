package ExercicioSet;

import java.util.HashSet;

public class CadastroEmail {
    private HashSet<String> emails = new HashSet();

    public void cadastrarEmail(String email) {
        email = email.toLowerCase();

        if (email == null || email.isEmpty()) {
            System.out.printf("Erro email inválido!%n");
            return;
        }


        // Set ja faz essa validacao
//        if (emails.contains(email)) {
//            System.out.printf("ERRO email ja existe%n");
//            return;
//        }

        emails.add(email);

    }

    public void removerEmail(String email) {
        if (emails.contains(email)) {
            emails.remove(email);
            System.out.printf("Removido%n");
        } else {
            System.out.printf("Email não esta cadastrado%n");
        }
    }

    public boolean emailEstaCadastrado(String email) {
        return emails.contains(email);
    }

    public void exibirEmails() {
        int quantidade = 0;
        for (String email : emails) {
            System.out.printf("%s%n", email);
            quantidade++;
        }

        System.out.printf("Quantidade de emails %d%n", quantidade);

    }

}

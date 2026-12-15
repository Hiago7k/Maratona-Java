package ExercicioSet;

public class Main {
    static void main() {
        CadastroEmail cadastroEmail = new CadastroEmail();


        cadastroEmail.cadastrarEmail("a@gmail.com");
        cadastroEmail.cadastrarEmail("b@gmail.com");
        cadastroEmail.cadastrarEmail("a@gmail.com");


       // System.out.println(cadastroEmail.emailEstaCadastrado("a@gmail.com"));

     //   cadastroEmail.removerEmail("b@gmail.com");

        cadastroEmail.exibirEmails();
    }
}

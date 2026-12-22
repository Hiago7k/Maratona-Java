package CollectionsEGenercis;

public interface Implementa {
    void votar();


      private void mensagem(){
          System.out.printf("Exibindo mesagem%n");
      }

      default void exibeMensagem(){
          mensagem();
      }


}

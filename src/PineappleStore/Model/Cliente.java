package PineappleStore.Model;

public class Cliente {
    private static int Incremento;
    private int id;
    private String nome;
    private double saldo;
    // historico de pedidos


    public Cliente(String nome, double saldo) {
        if (nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("Erro nome inválido!");
        }

        if (saldo < 0){
            throw new IllegalArgumentException("Erro saldo não pode ser negátivo");
        }


        this.id = ++Incremento;
        this.nome = nome;
        this.saldo = saldo;
    }

    public static int getIncremento() {
        return Incremento;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return String.format("ID %d | %s | saldo R$ %.2f%n",
                this.getId(),
                this.getNome(),
                this.getSaldo());
    }
}

package PineappleStore.Model;

public class Cliente {
    private static int Incremento;
    private int id;
    private String nome;
    private double saldo;
    // historico de pedidos


    public Cliente(int id, String nome, double saldo) {
        this.id = id;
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

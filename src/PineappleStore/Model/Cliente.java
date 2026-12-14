package PineappleStore.Model;

public class Cliente {
    private static int Incremento;
    private int id;
    private String nome;
    private String email;
    private double saldo;
    // historico de pedidos


    public Cliente(String nome, String email, double saldo) {
        if (nome == null || nome.isEmpty()){
            throw new IllegalArgumentException("Erro nome inválido!");
        }

        if (email == null || email.isEmpty()){
            throw new IllegalArgumentException("Erro email inválido!");
        }

        if (saldo < 0){
            throw new IllegalArgumentException("Erro saldo não pode ser negátivo");
        }


        this.id = ++Incremento;
        this.nome = nome;
        this.email = email;
        this.saldo = saldo;
    }

    public void adicionarSaldo(double valor){
        if (valor <= 0){
            throw  new IllegalArgumentException("saldo não pode ser negativo!");
        }

        this.saldo += valor;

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

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("ID %d | %s | email %s |saldo R$ %.2f%n",
                this.getId(),
                this.getNome(),
                this.email,
                this.getSaldo());
    }
}

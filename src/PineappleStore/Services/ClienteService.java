package PineappleStore.Services;

import PineappleStore.Model.Cliente;

import java.util.ArrayList;

public class ClienteService {

    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void cadastrarCliente(String nome, String email, double saldo) {
        try {
            Cliente cliente = new Cliente(nome, email, saldo);
            salvarCliente(cliente);
            System.out.printf("---- Cliente %s Criado com Êxito ---%n", cliente);
        } catch (IllegalArgumentException e) {
            System.out.printf("Não foi possível realizar o cadastro do cliente: %s%n", e.getMessage());
        }
    }

    public void salvarCliente(Cliente cliente) {
        try {
            buscarEmail(cliente.getEmail());
            clientes.add(cliente);
        } catch (IllegalArgumentException e) {
            System.out.printf("Operação cancelada %s%n", e.getMessage());
        }

    }

    public void buscarEmail(String email) {
        for (Cliente c : clientes) {
            if (c.getEmail().equals(email)) {
                throw new IllegalArgumentException("Email já está cadastrado");
            }
        }
    }


}

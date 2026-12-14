package PineappleStore.Services;

import PineappleStore.Model.Cliente;

import java.util.ArrayList;

public class ClienteService {

    private ArrayList<Cliente> clientes = new ArrayList<>();

    public void cadastrarCliente(String nome, double saldo){
        try {
            System.out.printf("---- Cliente %s Criado com Êxito ---%n");
            Cliente cliente = new Cliente(nome, saldo);
            clientes.add(cliente);
        }catch (IllegalArgumentException e){
            System.out.printf("Não foi possível realizar o cadastro do cliente: %s%n", e.getMessage());
        }
    }




}

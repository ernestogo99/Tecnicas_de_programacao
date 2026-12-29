package org.example.facade;

public class CrmService {

    public static void gravarCliente(String nome, String cep, String cidade, String estado) {
        System.out.println("Cliente salvo no sistema de CRM: " + nome + ", " + cep + ", " + cidade + ", " + estado);
    }
}

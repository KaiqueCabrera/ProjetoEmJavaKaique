/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projetosimulado2;

/**
 *
 * @author Kaique Cabrera
 */


import java.util.ArrayList;
import java.util.Scanner;

public class ProjetoSimulado2 {

    static class Usuario {
        String nome, email, celular, genero, orcamento;
        int idade;

        Usuario(String nome, int idade, String email, String celular, String genero, String orcamento) {
            this.nome = nome;
            this.idade = idade;
            this.email = email;
            this.celular = celular;
            this.genero = genero;
            this.orcamento = orcamento;
        }

        void exibir() {
            System.out.println(nome + " | " + idade + " anos | " + email + " | " + celular + " | " + genero
            + orcamento);
        }
    }

    public static void mostrarUsuarios(ArrayList<Usuario> lista) {
        System.out.println("\n=== CLIENTES CADASTRADOS ===");

        if (lista.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Usuario u : lista) {
                u.exibir();
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Usuario> lista = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n=== CADASTRO PARA VIAGENS ===");

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Idade: ");
            while (!sc.hasNextInt()) {
                System.out.print("Digite um numero valido: ");
                sc.next();
            }
            int idade = sc.nextInt();
            sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Celular: ");
            String celular = sc.nextLine();

            System.out.print("Genero: ");
            String genero = sc.nextLine();
            
            System.out.print("Descreva seu plano de viagem: ");
            String orcamento = sc.nextLine();

            lista.add(new Usuario(nome, idade, email, celular, genero, orcamento));

            System.out.println("\n1 - Continuar | 2 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

        } while (opcao == 1);
 
        mostrarUsuarios(lista);

        sc.close();
    }
}
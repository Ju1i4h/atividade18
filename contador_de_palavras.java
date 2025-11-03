package atividade18;

import java.util.Scanner;

public class contador_de_palavras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma frase:");
        String frase = sc.nextLine();
        String contarPalavras = sc.nextLine();
        int quantidade= 0;
        // Usa while para garantir que o usuário digite algo
        while (frase.isEmpty()) {
            System.out.println("A frase não pode estar vazia! Digite novamente:");
            frase = sc.nextLine();
        }
        System.out.println("A frase possui " + quantidade + " palavra(s).");

        sc.close();
    }
    }



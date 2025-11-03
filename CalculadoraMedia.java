package atividade18;

import java.util.Scanner;

public class CalculadoraMedia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantas notas? ");
        int qtd = sc.nextInt();
        double soma = 0;
        for (int i = 1; i <= qtd; i++) {
            System.out.print("Nota " + i + ": ");
            double nota = sc.nextDouble();
            soma += nota;
        }
        double media = soma / qtd;
        System.out.println("Média: " + media);
        if (media >= 7) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }
        sc.close();
    }
}

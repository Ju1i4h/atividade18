package atividade18;

import java.util.Scanner;

public class conversorMoeda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - Real → Dólar");
        System.out.println("2 - Real → Euro");
        System.out.println("3 - Dólar → Real");
        System.out.println("4 - Euro → Real");
        System.out.print("Escolha a conversão: ");
        int opcao = sc.nextInt();
        System.out.print("Digite o valor: ");
        double valor = sc.nextDouble();
        double convertido = 0;
        if (opcao == 1) convertido = valor / 5.5;
        else if (opcao == 2) convertido = valor / 6.0;
        else if (opcao == 3) convertido = valor * 5.5;
        else if (opcao == 4) convertido = valor * 6.0;
        else System.out.println("Opção inválida!");
        System.out.println("Valor convertido: " + convertido);
        sc.close();
    }
}

package atividade18;

import java.util.Scanner;

public class conversorDeTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite '1' para Celsius → Fahrenheit ou '2' para Fahrenheit → Celsius:");
        int opcao = sc.nextInt();
        System.out.print("Digite a temperatura: ");
        double temp = sc.nextDouble();
        if (opcao == 1) {
            double f = (temp * 9 / 5) + 32;
            System.out.println("Em Fahrenheit: " + f);
        } else if (opcao == 2) {
            double c = (temp - 32) * 5 / 9;
            System.out.println("Em Celsius: " + c);
        } else {
            System.out.println("Opção inválida!");
        }
        sc.close();
    }
}

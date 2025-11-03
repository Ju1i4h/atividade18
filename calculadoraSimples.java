package atividade18;

import java.util.Scanner;

public class calculadoraSimples {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        double num1 = sc.nextDouble();
        System.out.print("Digite o segundo número: ");
        double num2 = sc.nextDouble();
        System.out.println("Escolha a operação:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.print("Opção: ");
        int opcao = sc.nextInt();
        double resultado = calcular(num1, num2, opcao);
        mostrarResultado(resultado, opcao);
        sc.close();
    }

    public static double calcular(double a, double b, int opcao) {
        if (opcao == 1) {
            return somar(a, b);
        } else if (opcao == 2) {
            return subtrair(a, b);
        } else if (opcao == 3) {
            return multiplicar(a, b);
        } else if (opcao == 4) {
            if (b == 0) {
                System.out.println("Erro: divisão por zero!");
                return 0;
            } else {
                return dividir(a, b);
            }
        } else {
            System.out.println("Opção inválida!");
            return 0;
        }
    }

    public static double somar(double a, double b) {
        return a + b;
    }

    public static double subtrair(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        return a / b;
    }

    public static void mostrarResultado(double resultado, int opcao) {
        if (opcao >= 1 && opcao <= 4) {
            System.out.println("Resultado: " + resultado);
        }
    }
}
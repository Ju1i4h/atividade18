package atividade18;

import java.util.Scanner;

public class calculadoraDeFatorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int num = sc.nextInt();
        int i = 1;
        int fat = 1;
        while (i <= num) {
            fat *= i;
            i++;
        }
        System.out.println("Fatorial: " + fat);
        sc.close();
    }
}

package atividade18;

import java.util.Scanner;

public class calculadoraJurosCompostos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Capital inicial: ");
        double capital = sc.nextDouble();
        System.out.print("Taxa de juros (%): ");
        double taxa = sc.nextDouble();
        System.out.print("Meses: ");
        int meses = sc.nextInt();
        int i = 0;
        while (i < meses) {
            capital += capital * (taxa / 100);
            i++;
        }
        System.out.println("Valor final: R$ " + capital);
        sc.close();
    }
}

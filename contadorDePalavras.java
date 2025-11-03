package atividade18;

import java.util.Scanner;

public class contadorDePalavras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite uma frase:");
        String frase = sc.nextLine();
        String[] palavras = frase.split(" ");
        int cont = 0;
        for (String p : palavras) {
            if (!p.isEmpty()) {
                cont++;
            }
        }
        System.out.println("Quantidade de palavras: " + cont);
        sc.close();
    }
}

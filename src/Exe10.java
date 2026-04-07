import java.util.Scanner;

/*Escreva um programa que leia diversos números inteiros fornecidos pelo
usuário e distribua esses valores entre dois vetores: o vetor dos ímpares e o vetor dos
pares. Cada um terá tamanho de 10 elementos. O término do algoritmo se dará quando o
usuário digitar zero ou um dos vetores tiver sido totalmente preenchido. Mostre o
conteúdo dos dois vetores no final.*/
public class Exe10 {
    static void main() {

        Scanner leitor = new Scanner(System.in);
        int A[] = new int[10];
        int B[] = new int[10];
        int num = 0, i = 0, p = 0;

        System.out.println("Digite um número");
        do {
            num = leitor.nextInt();

            if (num != 0 && num % 2 == 0) {
                A[i] = num;
                i++;
            } else if (num % 2 != 0) {
                B[p] = num;
                p++;
            }

        } while (num != 0 && i != 10 && p != 10);

        for (int c = 0; c < A.length; c++) {
            System.out.printf("%d, ", A[c]);
        }
        System.out.printf("\n");
        for (int c = 0; c < B.length; c++) {
            System.out.printf("%d, ", B[c]);
        }
    }
}

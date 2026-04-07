import java.util.Scanner;

/*Escreva um programa que leia pelo teclado 2 vetores (A e B) de 10 elementos
inteiros. Crie um terceiro vetor (C) que seja a união dos dois primeiros (10 + 10). Mostre o
vetor resultante.*/
public class Exe9 {
    static void main() {

        Scanner leitor = new Scanner(System.in);
        int A[] = new int[10];
        int B[] = new int[10];

        int C[] = new int[20];

        System.out.println("Digite 10 números: ");
        for (int i = 0; i < A.length; i++) {
            A[i] = leitor.nextInt();
        }
        System.out.println("Digite 10 números: ");
        for (int i = 0; i < B.length; i++) {
            B[i] = leitor.nextInt();
        }

        for (int i = 0; i < C.length; i++) {
            if (i < 10) {
                C[i] = A[i];
            } else {
                int p = i - 10;
                C[i] = B[p];
            }
        }

        for (int i = 0; i < C.length; i++) {
            System.out.println(C[i]);
        }
    }
}

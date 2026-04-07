import java.util.Scanner;

/*Ler um vetor M de 10 elementos e imprimi-lo (ler pelo teclado os 10
elementos do tipo inteiro). Troque a seguir o 1o elemento com o 6o, o 2o com o 7o, e assim
por diante até o 5o com 10o, e escreva o vetor M modificado.*/
public class Exe8 {
    static void main() {

        Scanner leitor = new Scanner(System.in);
        int M[] = new int[10];
        int a = 0;

        System.out.println("Digite 10 numeros");
        for (int i = 0; i < M.length; i++) {
            M[i] = leitor.nextInt();
        }

        for (int i = 0; i < 5; i++) {
                int p = i + 5;
                a = M[i];
                M[i] = M[p];
                M[p] = a;
        }

        for (int i = 0; i < M.length; i++) {
            System.out.printf("indice %d: %d\n", i, M[i]);
        }
    }
}

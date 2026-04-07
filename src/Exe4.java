import java.util.Scanner;

/*Escreva um programa que leia e mostre um vetor de 20 elementos inteiros
(inicializado em tempo de compilação). A seguir, conte e diga quantos valores pares existem no vetor. */
public class Exe4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int vetor[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 ,12 ,13 ,14, 15, 16, 17, 18, 19, 20};
        int i, contagem = 0;

        for (i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 0) {
                contagem++;
            }
            System.out.println(vetor[i]);
        }
        System.out.println(contagem);
    }
}
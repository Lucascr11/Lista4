import java.util.Scanner;

/*Ler um vetor X de 10 elementos (ler pelo teclado os 10 elementos do tipo
inteiro). Crie um vetor Y da seguinte forma: (a) os elementos de ordem par de Y (elementos
com índice 0, 2, 4, 6, 8) receberão os respectivos elementos de X multiplicados por 2; (b)
Os elementos de ordem ímpar de Y (elementos com índices 1, 3, 5, 7, 9) receberão os
respectivos elementos de X multiplicados por 3. Escrever o vetor Y.*/
public class Exe7 {
    static void main() {

        Scanner leitor = new Scanner(System.in);
        int X[] = new int[10];
        int Y[] = new int[10];

        System.out.println("Digite 10 numeros: ");
        for (int i = 0; i < X.length; i++) {
            X[i] = leitor.nextInt();
        }

        for (int i = 0; i < X.length; i++) {
            if (i % 2 == 0) {
                Y[i] = X[i] * 2;
            } else {
                Y[i] = X[i] * 3;
            }
        }

        for (int i = 0; i < X.length; i++) {
            System.out.printf("%d X indice %d: %d\n",X[i], i, Y[i]);
        }
    }
}

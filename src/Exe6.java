/*(ExeVetor06) Escreva um programa que leia um vetor de 10 posições de números inteiros
(inicializado em tempo de compilação) e mostre somente os positivos com suas
respectivas posições.*/
public class Exe6 {
    public static void main() {

        int vetor[] = {-1, 2, -3, 4, 5, -6, 7, -8, 9, -10};

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] > 0) {
                System.out.printf("Indice %d: %d\n", i, vetor[i]);
            }
        }
    }
}

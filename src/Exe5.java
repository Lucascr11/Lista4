/*Escreva um programa que leia dois vetores (A e B) de 10 posições e faça a
multiplicação dos elementos de mesmo índice em ambos os vetores colocando o resultado
no mesmo índice em um terceiro vetor (C). Mostre o vetor resultante.*/
public class Exe5 {
    public static void main(String[] args) {

        int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] b = {4, 3, 2, 1, 5, 8, 7, 6, 10, 9};

        int[] c = new int[10];

        for (int i = 0; i < a.length; i++) {
            System.out.printf("%d ,", a[i]);
        }
        System.out.print("\n");
        for (int j = 0; j < b.length; j++) {
            System.out.printf("%d ,", b[j]);
        }
        System.out.print("\n");
        for (int h = 0; h < c.length; h++) {
            c[h] = a[h] * b[h];
            System.out.printf("%d,",c[h]);
        }
    }
}
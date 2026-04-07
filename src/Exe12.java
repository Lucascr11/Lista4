/*Faça um programa que leia dois vetores (A e B) de 30 posições e crie um
terceiro (C) com a intersecção dos dois primeiros, isto é, coloque em C apenas os
elementos que coexistem em A e B. Mostre C.*/

public class Exe12 {
    static void main() {

        int a[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 33, 35, 37, 39, 40, 42, 46, 50};
        int b[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 40, 41, 45, 49, 50};

        int c[] = new int[30];
        int j = 0;

        while (j < b.length) {
            for (int i = 0; i < b.length; i++){
                if (a[i] == b[j]) {
                    c[i] = a[i];
                }
            }
            j++;
        }
        for (int i = 0; i < c.length; i++) {
            System.out.printf("%d, ", c[i]);
        }
    }
}
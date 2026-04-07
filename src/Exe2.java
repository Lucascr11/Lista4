/*Preencher um vetor A de 10 elementos (índices de 0 a 9) em tempo de
execução com os números inteiros 10, 20, 30, 40, 50, ..., 100. Escrever o vetor A após o
seu total preenchimento.*/

public class Exe2 {
    public static void main (String[] args) {
        int [] a = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};

        for (int i = 0; i < a.length; i++){
            System.out.println(a[i]);
        }
    }
}
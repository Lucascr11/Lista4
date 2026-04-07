/*Preencher um vetor B de 10 elementos em tempo de execução com o
número 10 se o índice do elemento for ímpar, e com o número 20 se for par. Escrever o
vetor B após o seu total preenchimento.*/

public class Exe3 {
    public static void main(String[] args){

        int b[] = new int[10];

        for (int i = 0; i< b.length; i++) {
        if (i % 2 == 0) {
            b[i] = 20;
        } else {
            b[i] = 10;
        }
    }
        for (int i = 0; i< b.length; i++) {
            System.out.println(b[i]);
        }
    }
}

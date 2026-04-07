import java.util.Scanner;

/*Elabore um programa que leia pelo teclado um vetor de 6 posições e
também uma variável identificadora (1, 2, 3 ou 4 conforme o menu a seguir) que calcule a
operação conforme as opções do menu mostrado a seguir. O menu deverá ser impresso na tela assim
que os elementos do vetor forem lidos apresentando as opções de operação para o usuário:
Escolha a opcao desejada:
1- Soma dos elementos
2- Produto dos elementos
3- Média dos elementos
4- Mostre o vetor
?*/
public class Exe11 {
    static void main() {

        Scanner leitor = new Scanner(System.in);
        int vetor[] = new int[6];
        int operacao;

        System.out.println("Escreva 6 numeros: ");
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = leitor.nextInt();
        }

        System.out.printf("%s\n%s\n%s\n%s\n%s\n%s",
                "Escolha a opcao desejada:",
                "1. Soma dos elementos",
                "2. Produto dos elementos",
                "3. Média dos elementos",
                "4: Mostre o vetor",
                "?: "
        );

        operacao = leitor.nextInt();

        switch (operacao) {
            case 1:
                int soma = 0;
                for (int i = 0; i < vetor.length; i++) {
                    soma += vetor[i];
                }
                System.out.printf("Soma = %d", soma);
                break;
            case 2:
                int produto = 1;
                for (int i = 0; i < vetor.length; i++) {
                    produto *= vetor[i];
                }
                System.out.printf("Produto = %d", produto);
                break;
            case 3:
                int media = 0;
                for (int i = 0; i < vetor.length; i++) {
                    media += vetor[i];
                }
                System.out.printf("Media = %d", (media / 6));
                break;
            case 4:
                for (int i = 0; i < vetor.length; i++) {
                    System.out.printf("%d, ", vetor[i]);
                }
                break;
        }
    }
}
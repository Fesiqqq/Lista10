import java.util.Scanner;

public class Fila {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] gravidade = new int[7];

        System.out.println("Digite as 7 notas de gravidade (1 a 10):");
        for (int i = 0; i < 7; i++) {
            gravidade[i] = sc.nextInt();
        }

        selectionSortDecrescente(gravidade);

        System.out.println("\nFila de atendimento:");
        for (int i = 0; i < gravidade.length; i++) {
            System.out.println((i + 1) + "° - Gravidade: " + gravidade[i]);
        }
    }

    public static void selectionSortDecrescente(int[] vetor) {
        int n = vetor.length;

        for (int i = 0; i < n - 1; i++) {
            int indiceMaior = i;


            for (int j = i + 1; j < n; j++) {
                if (vetor[j] > vetor[indiceMaior]) {
                    indiceMaior = j;
                }
            }


            int temp = vetor[indiceMaior];
            vetor[indiceMaior] = vetor[i];
            vetor[i] = temp;
        }
    }
}
import java.util.Scanner;
import java.util.Arrays;

public class Placar {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] pontuacoes = new int[6];

        System.out.println("Digite as 6 pontuações:");
        for (int i = 0; i < 6; i++) {
            pontuacoes[i] = entrada.nextInt();
        }

        bubbleSort(pontuacoes);

        System.out.print("Placar final: ");
        for (int p : pontuacoes) {
            System.out.print(p + " ");
        }
    }

    public static void bubbleSort(int[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                if (v[j] > v[j + 1]) {
                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;
                }
            }

            System.out.println("Após passagem " + (i + 1) + ": " + Arrays.toString(v));
        }
    }
}
import java.util.Scanner;

public class Achados {

    public static void main(String[] args) {
        int[] itens = {1021, 3045, 2089, 4401, 5310, 6782, 7654, 8899};

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o código: ");
        int cod = sc.nextInt();

        int pos = buscaLinear(itens, cod);

        if (pos != -1) {

            System.out.println("Item encontrado na posição " + (pos + 1) + ".");
        } else {
            System.out.println("Item não encontrado no sistema.");
        }
    }

    public static int buscaLinear(int[] vetor, int procurado) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == procurado) {
                return i;
            }
        }
        return -1;
    }
}
import java.util.Scanner;

public class Biblioteca {

    public static void main(String[] args) {
        int[] livros = {101, 203, 315, 420, 534, 601, 719, 825, 940, 1002};

        Scanner input = new Scanner(System.in);
        System.out.print("Digite o ID do livro: ");
        int idProcurado = input.nextInt();

        int posicao = buscaBinaria(livros, idProcurado);

        if (posicao != -1) {
            System.out.println("Livro encontrado na posição " + (posicao + 1) + ".");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    public static int buscaBinaria(int[] vetor, int alvo) {
        int inicio = 0;
        int fim = vetor.length - 1;
        int contador = 0;

        while (inicio <= fim) {
            contador++;
            int meio = (inicio + fim) / 2;

            if (vetor[meio] == alvo) {
                System.out.println("Comparações realizadas: " + contador);
                return meio;
            }

            if (vetor[meio] < alvo) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        System.out.println("Comparações realizadas: " + contador);
        return -1;
    }
}
import java.util.Scanner;

public class Controle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] estoque = new int[8];

        System.out.println("Digite os 8 códigos dos produtos:");
        for (int i = 0; i < 8; i++) {
            estoque[i] = sc.nextInt();
        }


        ordenarEstoque(estoque);


        System.out.print("Estoque organizado: ");
        for (int cod : estoque) {
            System.out.print(cod + " ");
        }
        System.out.println();


        System.out.print("Digite o código do produto para buscar: ");
        int busca = sc.nextInt();

        int resultado = buscaBinaria(estoque, busca);

        if (resultado != -1) {
            System.out.println("Produto " + busca + " encontrado na posição " + (resultado + 1) + ".");
        } else {
            System.out.println("Produto " + busca + " não encontrado no estoque.");
        }
    }

    public static void ordenarEstoque(int[] v) {
        for (int i = 0; i < v.length - 1; i++) {
            int menor = i;
            for (int j = i + 1; j < v.length; j++) {
                if (v[j] < v[menor]) {
                    menor = j;
                }
            }
            int aux = v[menor];
            v[menor] = v[i];
            v[i] = aux;
        }
    }

    public static int buscaBinaria(int[] v, int alvo) {
        int ini = 0, fim = v.length - 1;

        while (ini <= fim) {
            int meio = (ini + fim) / 2;
            if (v[meio] == alvo) return meio;

            if (v[meio] < alvo) {
                ini = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return -1;
    }
}
package ordenacao;

import java.util.Arrays;

/**
 * Implementação do algoritmo Merge Sort.
 *
 * O Merge Sort divide o vetor em partes menores,
 * ordena cada parte recursivamente
 * e depois junta tudo já em ordem.
 *
 * Complexidade:
 * - Melhor caso: O(n log n)
 * - Caso médio: O(n log n)
 * - Pior caso: O(n log n)
 *
 * Vantagem:
 * - Muito eficiente para grandes volumes de dados.
 *
 * Desvantagem:
 * - Usa memória extra para criar vetores auxiliares.
 */
public class MergeSort {

    /**
     * Método principal para ordenar o vetor.
     *
     * @param lista vetor que será ordenado
     */
    public static void ordenar(int[] lista) {
        if (lista == null || lista.length <= 1) {
            return;
        }

        mergeSort(lista, 0, lista.length - 1);
    }

    /**
     * Divide o vetor recursivamente em partes menores.
     *
     * @param lista vetor original
     * @param inicio índice inicial
     * @param fim índice final
     */
    private static void mergeSort(int[] lista, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }

        int meio = inicio + (fim - inicio) / 2;

        // ordena a metade esquerda
        mergeSort(lista, inicio, meio);

        // ordena a metade direita
        mergeSort(lista, meio + 1, fim);

        // junta as duas metades em ordem
        intercalar(lista, inicio, meio, fim);
    }

    /**
     * Junta duas partes já ordenadas do vetor.
     *
     * @param lista vetor original
     * @param inicio início da primeira parte
     * @param meio fim da primeira parte
     * @param fim fim da segunda parte
     */
    private static void intercalar(int[] lista, int inicio, int meio, int fim) {

        // cria vetores auxiliares com cópias das duas metades
        int[] esquerda = Arrays.copyOfRange(lista, inicio, meio + 1);
        int[] direita = Arrays.copyOfRange(lista, meio + 1, fim + 1);

        int i = 0; // percorre esquerda
        int j = 0; // percorre direita
        int k = inicio; // escreve no vetor original

        // compara os elementos das duas metades
        while (i < esquerda.length && j < direita.length) {
            if (esquerda[i] <= direita[j]) {
                lista[k] = esquerda[i];
                i++;
            } else {
                lista[k] = direita[j];
                j++;
            }
            k++;
        }

        // copia o restante da esquerda, se houver
        while (i < esquerda.length) {
            lista[k] = esquerda[i];
            i++;
            k++;
        }

        // copia o restante da direita, se houver
        while (j < direita.length) {
            lista[k] = direita[j];
            j++;
            k++;
        }
    }
}
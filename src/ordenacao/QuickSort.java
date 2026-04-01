package ordenacao;

/**
 * Implementação do algoritmo Quick Sort.
 *
 * O Quick Sort escolhe um pivô e reorganiza o vetor:
 * - menores que o pivô ficam à esquerda
 * - maiores que o pivô ficam à direita
 *
 * Depois, repete o processo nas duas partes.
 *
 * Complexidade:
 * - Melhor caso: O(n log n)
 * - Caso médio: O(n log n)
 * - Pior caso: O(n²)
 *
 * Vantagem:
 * - Muito rápido na prática
 * - Bastante usado em sistemas reais
 */
public class QuickSort {

    /**
     * Método principal para ordenar o vetor.
     *
     * @param lista vetor que será ordenado
     */
    public static void ordenar(int[] lista) {
        if (lista == null || lista.length <= 1) {
            return;
        }

        quickSort(lista, 0, lista.length - 1);
    }

    /**
     * Aplica a lógica recursiva do Quick Sort.
     *
     * @param lista vetor original
     * @param inicio índice inicial
     * @param fim índice final
     */
    private static void quickSort(int[] lista, int inicio, int fim) {
        if (inicio < fim) {
            int indicePivo = particionar(lista, inicio, fim);

            // ordena a parte esquerda
            quickSort(lista, inicio, indicePivo - 1);

            // ordena a parte direita
            quickSort(lista, indicePivo + 1, fim);
        }
    }

    /**
     * Organiza o vetor em torno de um pivô.
     *
     * @param lista vetor original
     * @param inicio início do trecho
     * @param fim fim do trecho
     * @return posição final do pivô
     */
    private static int particionar(int[] lista, int inicio, int fim) {

        // escolhe o último elemento como pivô
        int pivo = lista[fim];

        // índice do menor elemento
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {

            // se o elemento atual for menor ou igual ao pivô
            if (lista[j] <= pivo) {
                i++;

                trocar(lista, i, j);
            }
        }

        // coloca o pivô na posição correta
        trocar(lista, i + 1, fim);

        return i + 1;
    }

    /**
     * Troca dois elementos de posição no vetor.
     *
     * @param lista vetor original
     * @param i índice 1
     * @param j índice 2
     */
    private static void trocar(int[] lista, int i, int j) {
        int temp = lista[i];
        lista[i] = lista[j];
        lista[j] = temp;
    }
}
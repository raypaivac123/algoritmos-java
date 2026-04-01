package ordenacao;

/**
 * Implementação do algoritmo Bubble Sort.
 *
 * O Bubble Sort compara elementos vizinhos e troca de posição
 * quando estão fora de ordem.
 *
 * O maior valor "sobe" para o final da lista a cada repetição,
 * como uma bolha (bubble).
 *
 * Complexidade:
 * O(n²)
 */
public class BubbleSort {

    /**
     * Ordena um vetor de inteiros em ordem crescente.
     *
     * @param lista vetor que será ordenado
     */
    public static void ordenar(int[] lista) {

        // validação
        if (lista == null || lista.length == 0) {
            return;
        }

        int tamanho = lista.length;

        // percorre a lista várias vezes
        for (int i = 0; i < tamanho - 1; i++) {

            // percorre até o último elemento não ordenado
            for (int j = 0; j < tamanho - 1 - i; j++) {

                // compara os elementos vizinhos
                if (lista[j] > lista[j + 1]) {

                    // troca os valores de posição
                    int temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;

                }

            }

        }

    }

}
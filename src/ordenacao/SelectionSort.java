package ordenacao;

/**
 * Selection Sort percorre a lista procurando o menor valor
 * e coloca ele na posição correta.
 *
 * Complexidade:
 * O(n²)
 */
public class SelectionSort {

    public static void ordenar(int[] lista) {

        if (lista == null || lista.length == 0) {
            return;
        }

        int tamanho = lista.length;

        for (int i = 0; i < tamanho - 1; i++) {

            // assume que o menor elemento é o primeiro
            int indiceMenor = i;

            // procura o menor valor no restante da lista
            for (int j = i + 1; j < tamanho; j++) {

                if (lista[j] < lista[indiceMenor]) {

                    indiceMenor = j;

                }

            }

            // troca os valores
            int temp = lista[i];
            lista[i] = lista[indiceMenor];
            lista[indiceMenor] = temp;

        }

    }

}
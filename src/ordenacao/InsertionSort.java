package ordenacao;

/**
 * Insertion Sort funciona como organizar cartas na mão.
 *
 * Pegamos um elemento e inserimos na posição correta
 * dentro da parte já ordenada da lista.
 *
 * Complexidade:
 * O(n²)
 */
public class InsertionSort {

    public static void ordenar(int[] lista) {

        if (lista == null || lista.length == 0) {
            return;
        }

        for (int i = 1; i < lista.length; i++) {

            int atual = lista[i];

            int j = i - 1;

            // move os elementos maiores para frente
            while (j >= 0 && lista[j] > atual) {

                lista[j + 1] = lista[j];

                j--;

            }

            lista[j + 1] = atual;

        }

    }

}
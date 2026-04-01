package busca;

/**
 * Classe responsável por realizar busca linear em um vetor de inteiros.
 *
 * A busca linear percorre todos os elementos da lista um por um
 * até encontrar o valor desejado.
 *
 * Complexidade:
 * - Pior caso: O(n)
 * - Melhor caso: O(1)
 *
 * Exemplo de uso:
 * int posicao = BuscaLinear.buscar(lista, 10);
 */
public class BuscaLinear {

    /**
     * Procura um valor dentro de um vetor utilizando o algoritmo de busca linear.
     *
     * @param lista vetor de números inteiros onde será feita a busca
     * @param valor número que desejamos encontrar
     * @return posição do valor encontrado ou -1 caso não exista na lista
     */
    public static int buscar(int[] lista, int valor) {

        // valida se a lista foi informada corretamente
        if (lista == null || lista.length == 0) {
            System.out.println("A lista está vazia ou não foi informada.");
            return -1;
        }

        // percorre cada posição do vetor
        for (int i = 0; i < lista.length; i++) {

            // verifica se o valor atual é igual ao valor procurado
            if (lista[i] == valor) {

                // retorna a posição onde o valor foi encontrado
                return i;
            }

        }

        // se não encontrou o valor, retorna -1
        return -1;
    }

}
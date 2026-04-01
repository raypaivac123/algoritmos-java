package busca;

/**
 * Classe responsável por realizar busca binária em um vetor ordenado.
 *
 * A busca binária é um algoritmo eficiente que divide a lista pela metade
 * a cada tentativa, reduzindo drasticamente o número de comparações.
 *
 * IMPORTANTE:
 * O vetor precisa estar ORDENADO para o algoritmo funcionar corretamente.
 *
 * Complexidade:
 * - Melhor caso: O(1)
 * - Pior caso: O(log n)
 *
 * Exemplo:
 * int posicao = BuscaBinaria.buscar(lista, 10);
 */
public class BuscaBinaria {

    /**
     * Procura um valor dentro de um vetor ordenado utilizando busca binária.
     *
     * @param lista vetor de números inteiros ORDENADO
     * @param valor número que desejamos encontrar
     * @return posição do valor encontrado ou -1 caso não exista na lista
     */
    public static int buscar(int[] lista, int valor) {

        // valida se a lista foi informada corretamente
        if (lista == null || lista.length == 0) {
            return -1;
        }

        // índice inicial do vetor
        int inicio = 0;

        // índice final do vetor
        int fim = lista.length - 1;

        // enquanto o intervalo de busca for válido
        while (inicio <= fim) {

            /*
             calcula o meio do vetor

             usamos essa fórmula para evitar overflow em listas muito grandes:
             meio = inicio + (fim - inicio) / 2
            */
            int meio = inicio + (fim - inicio) / 2;

            // verifica se encontramos o valor
            if (lista[meio] == valor) {
                return meio;
            }

            // se o valor procurado for maior que o elemento do meio,
            // descartamos a metade esquerda do vetor
            if (lista[meio] < valor) {

                inicio = meio + 1;

            } else {

                // caso contrário, descartamos a metade direita
                fim = meio - 1;

            }

        }

        // valor não encontrado
        return -1;
    }

}
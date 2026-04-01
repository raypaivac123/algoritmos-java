import model.Aluno;
import ordenacao.MergeSort;
import ordenacao.OrdenacaoAlunos;
import ordenacao.QuickSort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe principal para testar os algoritmos.
 *
 * Aqui testamos:
 * - Merge Sort
 * - Quick Sort
 * - Ordenação de objetos com Comparator
 */
public class Main {

    public static void main(String[] args) {

        testarMergeSort();

        testarQuickSort();

        testarOrdenacaoDeObjetos();

    }


    /**
     * Testa o algoritmo Merge Sort.
     */
    private static void testarMergeSort() {

        int[] numeros = {8, 3, 1, 7, 0, 10, 2};

        MergeSort.ordenar(numeros);

        System.out.println("\n=== MERGE SORT ===");
        System.out.println(Arrays.toString(numeros));

    }


    /**
     * Testa o algoritmo Quick Sort.
     */
    private static void testarQuickSort() {

        int[] numeros = {9, 4, 6, 2, 8, 1, 5};

        QuickSort.ordenar(numeros);

        System.out.println("\n=== QUICK SORT ===");
        System.out.println(Arrays.toString(numeros));

    }


    /**
     * Testa ordenação de objetos usando Comparator.
     */
    private static void testarOrdenacaoDeObjetos() {

        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("Rayssa", 8.5, 25));
        alunos.add(new Aluno("Carlos", 7.0, 19));
        alunos.add(new Aluno("Ana", 9.2, 21));
        alunos.add(new Aluno("Bruno", 6.8, 23));

        System.out.println("\n=== LISTA ORIGINAL ===");
        alunos.forEach(System.out::println);

        OrdenacaoAlunos.ordenarPorNome(alunos);

        System.out.println("\nOrdenado por nome:");
        alunos.forEach(System.out::println);

        OrdenacaoAlunos.ordenarPorNota(alunos);

        System.out.println("\nOrdenado por nota crescente:");
        alunos.forEach(System.out::println);

        OrdenacaoAlunos.ordenarPorNotaDecrescente(alunos);

        System.out.println("\nOrdenado por nota decrescente:");
        alunos.forEach(System.out::println);

        OrdenacaoAlunos.ordenarPorIdade(alunos);

        System.out.println("\nOrdenado por idade:");
        alunos.forEach(System.out::println);

    }

}
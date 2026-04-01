package ordenacao;

import model.Aluno;

import java.util.Comparator;
import java.util.List;

/**
 * Exemplos de ordenação de objetos usando Comparator.
 *
 * Comparator é muito útil quando queremos definir
 * diferentes critérios de ordenação para objetos.
 */
public class OrdenacaoAlunos {

    /**
     * Ordena os alunos por nome em ordem alfabética.
     *
     * @param alunos lista de alunos
     */
    public static void ordenarPorNome(List<Aluno> alunos) {
        alunos.sort(Comparator.comparing(Aluno::getNome));
    }

    /**
     * Ordena os alunos por nota em ordem crescente.
     *
     * @param alunos lista de alunos
     */
    public static void ordenarPorNota(List<Aluno> alunos) {
        alunos.sort(Comparator.comparingDouble(Aluno::getNota));
    }

    /**
     * Ordena os alunos por nota em ordem decrescente.
     *
     * @param alunos lista de alunos
     */
    public static void ordenarPorNotaDecrescente(List<Aluno> alunos) {
        alunos.sort(Comparator.comparingDouble(Aluno::getNota).reversed());
    }

    /**
     * Ordena os alunos por idade em ordem crescente.
     *
     * @param alunos lista de alunos
     */
    public static void ordenarPorIdade(List<Aluno> alunos) {
        alunos.sort(Comparator.comparingInt(Aluno::getIdade));
    }
}
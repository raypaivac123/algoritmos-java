package model;

/**
 * Classe que representa um aluno.
 */
public class Aluno {

    private String nome;
    private double nota;
    private int idade;

    public Aluno(String nome, double nota, int idade) {
        this.nome = nome;
        this.nota = nota;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public double getNota() {
        return nota;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "nome='" + nome + '\'' +
                ", nota=" + nota +
                ", idade=" + idade +
                '}';
    }
}
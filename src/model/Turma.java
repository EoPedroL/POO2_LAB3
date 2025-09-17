package model;

import java.util.Arrays;

public class Turma {
    private String nomeTurma;
    private String[] alunos;

    public Turma() {
        this.nomeTurma = "Sem Nome";
        this.alunos = new String[5]; // Posições iniciam como null
    }

    public Turma(String nomeTurma, String[] alunos) {
        this.nomeTurma = nomeTurma;
        this.alunos = alunos;
    }

    public void imprimirTurma() {
        System.out.println("Nome da Turma: " + this.nomeTurma);
        System.out.println("Alunos: " + Arrays.toString(this.alunos));
    }

    public int quantidadeAlunos() {
        int contador = 0;
        for (String aluno : this.alunos) {
            if (aluno != null && !aluno.isEmpty()) {
                contador++;
            }
        }
        return contador;
    }

    public boolean buscarAluno(String nomeAluno) {
        for (String aluno : this.alunos) {
            // Verifica se a posição não é nula antes de comparar
            if (aluno != null && aluno.equals(nomeAluno)) {
                return true;
            }
        }
        return false;
    }
}
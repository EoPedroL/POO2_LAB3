package model;

import java.util.Arrays;

public class Aluno {

    private String nome;
    private double[] notas;

    public Aluno() {
        this.nome = "Desconhecido";
        this.notas = new double[4];

    }

    public Aluno(String nome, double[] notas) {
        this.nome = nome;
        this.notas = notas;
    }

    public void imprimirInformacoes() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Notas: " + Arrays.toString(this.notas));

    }

    public double calcularMedia() {
    double soma = 0.0;
    for (double nota : this.notas) {
            soma += nota;
    }
    return soma / this.notas.length;

    }

    public boolean verificarNotaAprovacao(double notaMinima) {
        for (double nota : this.notas) {
            if (nota < notaMinima) {
                return false;
            }
        }
            return true;
    }
}
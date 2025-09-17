package model;

import java.util.Arrays;

public class Estoque {
    private String produto;
    private int[] quantidades;

    public Estoque() {
        this.produto = "Produto Desconhecido";
        this.quantidades = new int[5]; // Posições iniciam com 0
    }

    public Estoque(String produto, int[] quantidades) {
        this.produto = produto;
        this.quantidades = quantidades;
    }

    public void imprimirEstoque() {
        System.out.println("Produto: " + this.produto);
        System.out.println("Quantidades por lote: " + Arrays.toString(this.quantidades));
    }

    public int calcularTotalEstoque() {
        int total = 0;
        for (int quantidade : this.quantidades) {
            total += quantidade;
        }
        return total;
    }

    public boolean verificarDisponibilidade(int quantidadeMinima) {
        for (int quantidade : this.quantidades) {
            if (quantidade > quantidadeMinima) {
                return true;
            }
        }
        return false;
    }
}

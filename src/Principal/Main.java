package Principal;

import model.Aluno;
import model.Turma;
import model.Empresa;
import model.Estoque;
import model.Biblioteca;

public class Main {

    public static void main(String[] args) {

        System.out.println("--- INÍCIO DO EXERCÍCIO 1: CLASSE ALUNO ---\n");

        System.out.println("-> Aluno 1 (criado com construtor padrão):");
        Aluno aluno1 = new Aluno();
        aluno1.imprimirInformacoes();
        System.out.println();

        System.out.println("-> Aluno 2 (criado com construtor com parâmetros):");
        double[] notasJoana = {8.5, 7.0, 9.0, 6.5};
        Aluno aluno2 = new Aluno("Joana Marcondes", notasJoana);
        aluno2.imprimirInformacoes();
        System.out.printf("Média da Aluna 2: %.2f\n", aluno2.calcularMedia());
        System.out.println("Todas as notas da Aluna 2 são >= 6.0? " + aluno2.verificarNotaAprovacao(6.0));
        System.out.println("Todas as notas da Aluna 2 são >= 7.0? " + aluno2.verificarNotaAprovacao(7.0));

        System.out.println("\n--- FIM DO EXERCÍCIO 1 ---\n\n");

        //_____________________________________________________________________________________________________________________

        System.out.println("--- INÍCIO DO EXERCÍCIO 2: CLASSE TURMA ---\n");

        System.out.println("-> Turma 1 (criada com construtor padrão):");
        Turma turma1 = new Turma();
        turma1.imprimirTurma();
        System.out.println();

        System.out.println("-> Turma 2 (criada com construtor com parâmetros):");
        String[] alunosADS = {"Carlos", "Ana", "Beatriz", null, "Daniel"};
        Turma turma2 = new Turma("Análise e Desenvolvimento de Sistemas", alunosADS);
        turma2.imprimirTurma();
        System.out.println("Quantidade de alunos cadastrados: " + turma2.quantidadeAlunos());
        System.out.println("Aluno 'Ana' está na turma? " + turma2.buscarAluno("Ana"));
        System.out.println("Aluno 'Lucas' está na turma? " + turma2.buscarAluno("Lucas"));

        System.out.println("\n--- FIM DO EXERCÍCIO 2 ---\n\n");

        //_____________________________________________________________________________________________________________________

        System.out.println("--- INÍCIO DO EXERCÍCIO 3: CLASSE BIBLIOTECA ---\n");

        System.out.println("-> Biblioteca 1 (criada com construtor padrão):");
        Biblioteca biblioteca1 = new Biblioteca();
        biblioteca1.imprimirLivros();
        System.out.println();

        System.out.println("-> Biblioteca 2 (criada com construtor com parâmetros):");
        String[] acervo = {"O Senhor dos Anéis", null, "Duna", "Fundação", null, "1984"};
        Biblioteca biblioteca2 = new Biblioteca("Biblioteca Central", acervo);
        biblioteca2.imprimirLivros();
        System.out.println("Quantidade de livros disponíveis: " + biblioteca2.contarLivrosDisponiveis());
        System.out.println("Livro 'Duna' está disponível? " + biblioteca2.verificarDisponibilidade("Duna"));
        System.out.println("Livro 'Harry Potter' está disponível? " + biblioteca2.verificarDisponibilidade("Harry Potter"));

        System.out.println("\n--- FIM DO EXERCÍCIO 3 ---\n\n");

        //_____________________________________________________________________________________________________________________

        System.out.println("--- INÍCIO DO EXERCÍCIO 4: CLASSE EMPRESA ---\n");

        System.out.println("-> Empresa 1 (criada com construtor padrão):");
        Empresa empresa1 = new Empresa();
        empresa1.imprimirFuncionarios();
        System.out.println();

        System.out.println("-> Empresa 2 (criada com construtor com parâmetros):");
        String[] equipe = {"Renata", "Marcos", null, "Júlia", null, null, null, "Felipe"};
        Empresa empresa2 = new Empresa("Tech Inova Soluções", equipe);
        empresa2.imprimirFuncionarios();
        System.out.println("Quantidade de funcionários: " + empresa2.contarFuncionarios());
        System.out.println("Funcionário 'Marcos' está na empresa? " + empresa2.verificarFuncionario("Marcos"));
        System.out.println("Funcionário 'Pedro' está na empresa? " + empresa2.verificarFuncionario("Pedro"));

        System.out.println("\n--- FIM DO EXERCÍCIO 4 ---\n\n");

        //_____________________________________________________________________________________________________________________

        System.out.println("--- INÍCIO DO EXERCÍCIO 5: CLASSE ESTOQUE ---\n");

        System.out.println("-> Estoque 1 (criado com construtor padrão):");
        Estoque estoque1 = new Estoque();
        estoque1.imprimirEstoque();
        System.out.println();

        System.out.println("-> Estoque 2 (criado com construtor com parâmetros):");
        int[] lotesParafusos = {150, 200, 80, 300, 120};
        Estoque estoque2 = new Estoque("Parafuso Sextavado M6", lotesParafusos);
        estoque2.imprimirEstoque();
        System.out.println("Total de itens no estoque: " + estoque2.calcularTotalEstoque());
        System.out.println("Existe algum lote com mais de 250 itens? " + estoque2.verificarDisponibilidade(250));
        System.out.println("Existe algum lote com mais de 350 itens? " + estoque2.verificarDisponibilidade(350));

        System.out.println("\n--- FIM DO EXERCÍCIO 5 ---");
    }
}
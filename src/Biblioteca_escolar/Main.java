package Biblioteca_escolar;

import Biblioteca_escolar.Entities.Livro;
import Biblioteca_escolar.Entities.Aluno;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Livro controleLivros = new Livro();

        System.out.println("=== SISTEMA DE CONTROLE DE BIBLIOTECA ESCOLAR ===");
        System.out.print("Informe sua matricula: ");
        String matriculaDigitada = sc.nextLine().trim();

        if (matriculaDigitada.isEmpty()) {
            System.out.println("Aluno nao encontrado.");
        } else {
            Aluno alunoAtivo = new Aluno(matriculaDigitada);

            if (alunoAtivo.isPossuiMultas()) {
                System.out.println("Emprestimo bloqueado por multa.");
            } else if (alunoAtivo.getLivrosEmprestados() >= 3) {
                System.out.println("Limite de emprestimos atingido.");
            } else {
                System.out.print("Informe o codigo do livro desejado: ");
                String codigoLivro = sc.nextLine().trim();

                if (controleLivros.verificarLivroDisponivel(codigoLivro)) {
                    controleLivros.registrarEmprestimo(codigoLivro);
                    System.out.println("Emprestimo realizado com sucesso.");
                } else {
                    System.out.println("Livro indisponivel.");
                }
            }
        }
        System.out.println("\nProcesso encerrado.");
    }
}
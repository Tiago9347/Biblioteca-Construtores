package Biblioteca_escolar.Entities;

public class Aluno {
    private String matricula;
    private boolean possuiMultas;
    private int livrosEmprestados;

    public Aluno(String matricula) {
        this.matricula = matricula;
        this.possuiMultas = false;
        this.livrosEmprestados = 1;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public boolean isPossuiMultas() {
        return this.possuiMultas;
    }

    public int getLivrosEmprestados() {
        return this.livrosEmprestados;
    }
}
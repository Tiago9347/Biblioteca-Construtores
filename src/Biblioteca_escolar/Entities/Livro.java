package Biblioteca_escolar.Entities;

public class Livro {
    private String[] codigosLivros;
    private boolean[] disponivel;

    public Livro() {
        this.codigosLivros = new String[]{"101", "102", "103", "104"};
        this.disponivel = new boolean[]{true, false, true, true};
    }

    public boolean verificarLivroDisponivel(String codigo) {
        for (int i = 0; i < codigosLivros.length; i++) {
            if (codigosLivros[i].equals(codigo)) {
                return disponivel[i];
            }
        }
        return false;
    }

    public void registrarEmprestimo(String codigo) {
        for (int i = 0; i < codigosLivros.length; i++) {
            if (codigosLivros[i].equals(codigo)) {
                disponivel[i] = false;
            }
        }
    }
}
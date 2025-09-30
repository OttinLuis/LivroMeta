package Entities;

public class LivrosLidos {
    private String nomeLivro;
    private String generoLivro;

    public LivrosLidos() {
    }

    public LivrosLidos(String nomeLivro, String generoLivro) {
        this.nomeLivro = nomeLivro;
        this.generoLivro = generoLivro;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        this.nomeLivro = nomeLivro;
    }

    public String getGeneroLivro() {
        return generoLivro;
    }

    public void setGeneroLivro(String generoLivro) {
        this.generoLivro = generoLivro;
    }

    @Override
    public String toString() {
        return "\nNome do Livro: " + getNomeLivro() +
                "Genero do livro: " + getGeneroLivro();
    }
}

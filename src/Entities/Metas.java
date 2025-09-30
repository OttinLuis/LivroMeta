package Entities;


public class Metas  extends LivrosLidos {
    private Integer quantidadeALer;

    public Metas(){

    }

    public Metas(String nomeLivro, String generoLivro, Integer quantidadeALer) {
        super(nomeLivro, generoLivro);
        this.quantidadeALer = quantidadeALer;
    }

    public Integer getQuantidadeALer() {
        return quantidadeALer;
    }

    public void setQuantidadeALer(Integer quantidadeALer) {
        this.quantidadeALer = quantidadeALer;
    }
}

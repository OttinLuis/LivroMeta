package Application;

import Entities.LivrosLidos;
import Entities.Metas;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metas metas = new Metas();

        // Pergunta a meta de leitura
        System.out.println("Digite a quantidade de livros que pretende ler esse ano: ");
        int metaLer = sc.nextInt();
        sc.nextLine(); // consome a quebra de linha pendente
        metas.setQuantidadeALer(metaLer); // salva no objeto Metas

        ArrayList<LivrosLidos> livros = new ArrayList<>();
        String resposta;

        do {
            LivrosLidos livro = new LivrosLidos();

            System.out.println("Digite o nome do livro ja lido: ");
            String nomeLivro = sc.nextLine();
            livro.setNomeLivro(nomeLivro);

            System.out.println("Digite o gênero do livro: ");
            String genLivro = sc.nextLine();
            livro.setGeneroLivro(genLivro);

            livros.add(livro);

            System.out.println("Deseja adicionar outro livro? (sim/não)");
            resposta = sc.nextLine().toLowerCase();
        } while (resposta.equals("sim"));

        // Exibe resultados
        System.out.println("\nMeta de leitura anual: " + metas.getQuantidadeALer() + " livros\n");

        System.out.println("Livros lidos até o momento:");
        for (LivrosLidos livro : livros) {
            System.out.println("- " + livro.getNomeLivro());
            System.out.println("Gênero: " + livro.getGeneroLivro());
        }

        sc.close();
    }
}

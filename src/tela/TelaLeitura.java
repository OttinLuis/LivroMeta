package tela;

import Entities.LivrosLidos;
import Entities.Metas;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;

public class TelaLeitura extends Application {

    private ObservableList<LivrosLidos> livros = FXCollections.observableArrayList();
    private Metas metas = new Metas();

    @Override
    public void start(Stage stage) {
        stage.setTitle("📚 Controle de Leitura");

        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);

        // ===== Campo Meta anual =====
        TextField metaField = new TextField();
        metaField.setPromptText("Meta anual de livros");
        Button salvarMeta = criarBotao("💾 Salvar Meta");

        VBox metaBox = new VBox(10, metaField, salvarMeta);
        metaBox.setPadding(new Insets(10));
        metaBox.setAlignment(Pos.CENTER);
        TitledPane metaPane = new TitledPane("Definir Meta", metaBox);
        metaPane.setCollapsible(false);

        // ===== Cadastro de Livros =====
        TextField nomeLivroField = new TextField();
        nomeLivroField.setPromptText("Nome do livro");
        TextField generoLivroField = new TextField();
        generoLivroField.setPromptText("Gênero do livro");
        Button adicionarLivro = criarBotao("➕ Adicionar Livro");

        VBox livroBox = new VBox(10, nomeLivroField, generoLivroField, adicionarLivro);
        livroBox.setPadding(new Insets(10));
        livroBox.setAlignment(Pos.CENTER);
        TitledPane livroPane = new TitledPane("Adicionar Livro", livroBox);
        livroPane.setCollapsible(false);

        // ===== Lista de livros =====
        ListView<String> listaLivros = new ListView<>();
        listaLivros.setPrefHeight(200);
        listaLivros.setStyle("-fx-font-size: 14px;");

        VBox listaBox = new VBox(10, new Label("📖 Livros Lidos:"), listaLivros);
        listaBox.setPadding(new Insets(10));
        listaBox.setStyle("-fx-border-color: #90CAF9; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;");

        // ===== Botões de ações =====
        Button recomendarLivro = criarBotao("⭐ Recomendar Livro");
        Button salvarPDF = criarBotao("📄 Salvar Lista");
        HBox botoesBox = new HBox(15, recomendarLivro, salvarPDF);
        botoesBox.setAlignment(Pos.CENTER);

        // ===== Eventos =====
        salvarMeta.setOnAction(e -> {
            try {
                int meta = Integer.parseInt(metaField.getText());
                metas.setQuantidadeALer(meta);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Meta salva: " + meta + " livros");
            } catch (NumberFormatException ex) {
                mostrarAlerta(Alert.AlertType.ERROR, "Digite um número válido");
            }
        });

        adicionarLivro.setOnAction(e -> {
            String nome = nomeLivroField.getText().trim();
            String genero = generoLivroField.getText().trim();
            if (!nome.isEmpty() && !genero.isEmpty()) {
                LivrosLidos livro = new LivrosLidos();
                livro.setNomeLivro(nome);
                livro.setGeneroLivro(genero);
                livros.add(livro);
                atualizarLista(listaLivros, null);
                nomeLivroField.clear();
                generoLivroField.clear();
            } else {
                mostrarAlerta(Alert.AlertType.WARNING, "Preencha nome e gênero do livro");
            }
        });

        recomendarLivro.setOnAction(e -> {
            if (livros.isEmpty()) {
                mostrarAlerta(Alert.AlertType.INFORMATION, "Cadastre alguns livros para receber recomendações.");
            } else {
                LivrosLidos livroRecomendado = livros.get(livros.size() - 1);
                atualizarLista(listaLivros, livroRecomendado);
                mostrarAlerta(Alert.AlertType.INFORMATION, "Livro recomendado: " + livroRecomendado.getNomeLivro());
            }
        });

        salvarPDF.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Salvar Lista de Livros");
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Texto", "*.txt"));
            var file = fileChooser.showSaveDialog(stage);
            if (file != null) {
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("Meta anual: " + metas.getQuantidadeALer() + "\n\n");
                    writer.write("Livros lidos:\n");
                    for (LivrosLidos livro : livros) {
                        writer.write("- " + livro.getNomeLivro() + " (" + livro.getGeneroLivro() + ")\n");
                    }
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Lista salva com sucesso!");
                } catch (IOException ex) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Erro ao salvar arquivo");
                }
            }
        });

        // ===== Montagem final =====
        root.getChildren().addAll(metaPane, livroPane, listaBox, botoesBox);

        Scene scene = new Scene(root, 500, 600);
        stage.setScene(scene);
        stage.show();
    }

    // Atualiza lista de livros
    private void atualizarLista(ListView<String> lista, LivrosLidos recomendado) {
        lista.getItems().clear();
        for (LivrosLidos livro : livros) {
            if (livro.equals(recomendado)) {
                lista.getItems().add("⭐ " + livro.getNomeLivro() + " - " + livro.getGeneroLivro());
            } else {
                lista.getItems().add(livro.getNomeLivro() + " - " + livro.getGeneroLivro());
            }
        }
    }

    // Botão estilizado
    private Button criarBotao(String texto) {
        Button btn = new Button(texto);
        btn.setStyle("""
            -fx-background-color: #2196F3;
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-background-radius: 8;
            -fx-padding: 8 16;
        """);
        btn.setOnMouseEntered(e -> btn.setStyle("""
            -fx-background-color: #1976D2;
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-background-radius: 8;
            -fx-padding: 8 16;
        """));
        btn.setOnMouseExited(e -> btn.setStyle("""
            -fx-background-color: #2196F3;
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-background-radius: 8;
            -fx-padding: 8 16;
        """));
        return btn;
    }

    // Mostrar alertas
    private void mostrarAlerta(Alert.AlertType tipo, String mensagem) {
        Alert alert = new Alert(tipo, mensagem);
        alert.setHeaderText(null);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

package br.com.seuprojeto.views;

import br.com.seuprojeto.dao.CidadeDAO;
import br.com.seuprojeto.model.Cidade;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class CidadeView {

    private ObservableList<Cidade> cidades;
    private TableView<Cidade> table;
    private CidadeDAO dao = new CidadeDAO();

    public void start(Stage stage) {
        table = new TableView<>();

        // Colunas
        TableColumn<Cidade, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Cidade, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Cidade, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        table.getColumns().addAll(colId, colNome, colEstado);

        cidades = FXCollections.observableArrayList(dao.findAll());
        table.setItems(cidades);

        // Campos
        TextField tfNome = new TextField();
        tfNome.setPromptText("Nome da cidade");

        TextField tfEstado = new TextField();
        tfEstado.setPromptText("Estado");

        // Botões
        Button btnAdicionar = new Button("Adicionar");
        btnAdicionar.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        
        Button btnAtualizar = new Button("Atualizar");
        btnAtualizar.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");
        
        Button btnRemover = new Button("Remover");
        btnRemover.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");
        
        // Evento de seleção da tabela
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                tfNome.setText(newSel.getNome());
                tfEstado.setText(newSel.getEstado());
            }
        });

        // Adicionar
        btnAdicionar.setOnAction(e -> {
            String nome = tfNome.getText();
            String estado = tfEstado.getText();

            if (!nome.isEmpty() && !estado.isEmpty()) {
                Cidade nova = new Cidade(null, nome, estado);
                dao.insert(nova);
                atualizarTabela();
                tfNome.clear();
                tfEstado.clear();
            }
        });

        // Atualizar
        btnAtualizar.setOnAction(e -> {
            Cidade selecionada = table.getSelectionModel().getSelectedItem();
            if (selecionada != null) {
                selecionada.setNome(tfNome.getText());
                selecionada.setEstado(tfEstado.getText());
                dao.update(selecionada);
                atualizarTabela();
                table.getSelectionModel().clearSelection();
                tfNome.clear();
                tfEstado.clear();
            }
        });

        // Remover
        btnRemover.setOnAction(e -> {
            Cidade selecionada = table.getSelectionModel().getSelectedItem();
            if (selecionada != null) {
                dao.delete(selecionada.getId());
                atualizarTabela();
                tfNome.clear();
                tfEstado.clear();
            }
        });

        HBox form = new HBox(10, tfNome, tfEstado);
        HBox buttons = new HBox(10, btnAdicionar, btnAtualizar, btnRemover);
        VBox layout = new VBox(10, table, form, buttons);
        layout.setStyle("-fx-padding: 10;");

        Scene scene = new Scene(layout, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Gerenciar Cidades");
        stage.show();
    }

    private void atualizarTabela() {
        cidades.setAll(dao.findAll());
    }
}

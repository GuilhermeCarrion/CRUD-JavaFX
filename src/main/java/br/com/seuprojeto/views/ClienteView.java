package br.com.seuprojeto.views;

import br.com.seuprojeto.dao.CidadeDAO;
import br.com.seuprojeto.dao.ClienteDAO;
import br.com.seuprojeto.model.Cidade;
import br.com.seuprojeto.model.Cliente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ClienteView {

    private TableView<Cliente> table;
    private ObservableList<Cliente> clientes;
    private ObservableList<Cidade> cidades;
    private ClienteDAO clienteDAO = new ClienteDAO();
    private CidadeDAO cidadeDAO = new CidadeDAO();

    public void start(Stage stage) {
        // Tabela de Clientes
        table = new TableView<>();

        TableColumn<Cliente, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Cliente, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

        TableColumn<Cliente, String> colSenha = new TableColumn<>("Senha");
        colSenha.setCellValueFactory(new PropertyValueFactory<>("senha"));

        TableColumn<Cliente, String> colCidade = new TableColumn<>("Cidade");
        colCidade.setCellValueFactory(data -> {
            Cidade cidade = data.getValue().getCidade();
            return new javafx.beans.property.SimpleStringProperty(cidade != null ? cidade.getNome() : "");
        });

        table.getColumns().addAll(colId, colNome, colSenha, colCidade);
        clientes = FXCollections.observableArrayList(clienteDAO.findAll());
        table.setItems(clientes);

        // Campos
        TextField tfNome = new TextField();
        tfNome.setPromptText("Nome");

        PasswordField tfSenha = new PasswordField();
        tfSenha.setPromptText("Senha");

        ComboBox<Cidade> cbCidade = new ComboBox<>();
        cidades = FXCollections.observableArrayList(cidadeDAO.findAll());
        cbCidade.setItems(cidades);
        cbCidade.setPromptText("Selecione a cidade");
        cbCidade.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(Cidade cidade, boolean empty) {
                super.updateItem(cidade, empty);
                setText(empty || cidade == null ? null : cidade.getNome() + " - " + cidade.getEstado());
            }
        });
        cbCidade.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Cidade cidade, boolean empty) {
                super.updateItem(cidade, empty);
                setText(empty || cidade == null ? null : cidade.getNome() + " - " + cidade.getEstado());
            }
        });

        // Botões
        Button btnAdicionar = new Button("Adicionar");
        btnAdicionar.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");

        Button btnAtualizar = new Button("Atualizar");
        btnAtualizar.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");

        Button btnRemover = new Button("Remover");
        btnRemover.setStyle("-fx-background-color: #f44336; -fx-text-fill: white;");

        Button btnNovaCidade = new Button("Nova Cidade");
        btnNovaCidade.setStyle("-fx-background-color: #9E9E9E; -fx-text-fill: white;");

        // Ações dos botões

        // Preencher campos ao selecionar
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                tfNome.setText(newSel.getNome());
                tfSenha.setText(newSel.getSenha());
                cbCidade.setValue(newSel.getCidade());
            }
        });

        // Adicionar
        btnAdicionar.setOnAction(e -> {
            String nome = tfNome.getText();
            String senha = tfSenha.getText();
            Cidade cidade = cbCidade.getValue();

            if (nome.isEmpty() || senha.isEmpty() || cidade == null) {
                mostrarAlerta("Preencha todos os campos!");
                return;
            }

            Cliente novo = new Cliente(null, nome, senha, cidade);
            clienteDAO.insert(novo);
            atualizarTabela();
            limparCampos(tfNome, tfSenha, cbCidade);
        });

        // Atualizar
        btnAtualizar.setOnAction(e -> {
            Cliente selecionado = table.getSelectionModel().getSelectedItem();
            if (selecionado != null) {
                selecionado.setNome(tfNome.getText());
                selecionado.setSenha(tfSenha.getText());
                selecionado.setCidade(cbCidade.getValue());
                clienteDAO.update(selecionado);
                atualizarTabela();
                limparCampos(tfNome, tfSenha, cbCidade);
            }
        });

        // Remover
        btnRemover.setOnAction(e -> {
            Cliente selecionado = table.getSelectionModel().getSelectedItem();
            if (selecionado != null) {
                clienteDAO.delete(selecionado.getId());
                atualizarTabela();
                limparCampos(tfNome, tfSenha, cbCidade);
            }
        });

        // Nova Cidade
        btnNovaCidade.setOnAction(e -> {
            Stage cidadeStage = new Stage();
            new CidadeView().start(cidadeStage);
        });

        // Layout
        HBox campos = new HBox(10, tfNome, tfSenha, cbCidade);
        HBox botoes = new HBox(10, btnAdicionar, btnAtualizar, btnRemover, btnNovaCidade);
        VBox layout = new VBox(10, table, campos, botoes);
        layout.setStyle("-fx-padding: 10;");

        Scene scene = new Scene(layout, 700, 450);
        stage.setScene(scene);
        stage.setTitle("Gerenciar Clientes");
        stage.show();
    }

    private void atualizarTabela() {
        clientes.setAll(clienteDAO.findAll());
        cidades.setAll(cidadeDAO.findAll());
    }

    private void limparCampos(TextField nome, TextField senha, ComboBox<Cidade> cbCidade) {
        nome.clear();
        senha.clear();
        cbCidade.setValue(null);
        table.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Aviso");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

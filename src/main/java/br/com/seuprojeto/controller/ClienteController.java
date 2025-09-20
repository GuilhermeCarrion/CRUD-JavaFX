package br.com.seuprojeto.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import br.com.seuprojeto.model.Cliente;

/*
  Controller mínimo: conecte ids do FXML com estes campos.
  Implemente initialize() para carregar lista de clientes e cidades no ComboBox.
*/
public class ClienteController {

    @FXML private TextField txtNome;
    @FXML private TextField txtSenha;
    @FXML private ComboBox<String> cbCidade;

    @FXML private TableView<Cliente> tableClientes;
    @FXML private TableColumn<Cliente, Integer> colId;
    @FXML private TableColumn<Cliente, String> colNome;
    @FXML private TableColumn<Cliente, String> colCidade;

    // TODO: métodos para adicionar, editar, deletar e atualizar tabela
}

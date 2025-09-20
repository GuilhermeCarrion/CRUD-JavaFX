package br.com.seuprojeto.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import br.com.seuprojeto.model.Cidade;

public class CidadeController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEstado;
    @FXML private TableView<Cidade> tableCidades;

    // TODO: métodos CRUD para cidades
}

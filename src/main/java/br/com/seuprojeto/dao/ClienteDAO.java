package br.com.seuprojeto.dao;

import br.com.seuprojeto.model.Cidade;
import br.com.seuprojeto.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public List<Cliente> findAll() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT cliente.*, cidade.nome as cidade_nome, cidade.estado as cidade_estado " +
                     "FROM cliente INNER JOIN cidade ON cliente.id_cidade = cidade.id";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cidade cidade = new Cidade(
                        rs.getInt("id_cidade"),
                        rs.getString("cidade_nome"),
                        rs.getString("cidade_estado")
                );

                Cliente cliente = new Cliente(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("senha"),
                        cidade
                );

                clientes.add(cliente);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return clientes;
    }

    public void insert(Cliente cliente) {
        String sql = "INSERT INTO cliente (nome, senha, id_cidade) VALUES (?, ?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getSenha());
            stmt.setInt(3, cliente.getCidade().getId());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Cliente cliente) {
        String sql = "UPDATE cliente SET nome = ?, senha = ?, id_cidade = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getSenha());
            stmt.setInt(3, cliente.getCidade().getId());
            stmt.setInt(4, cliente.getId());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package br.com.seuprojeto.dao;

import br.com.seuprojeto.model.Cidade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CidadeDAO {
    public List<Cidade> findAll() {
        List<Cidade> cidades = new ArrayList<>();

        String sql = "SELECT * FROM cidade";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cidade cidade = new Cidade();
                cidade.setId(rs.getInt("id"));
                cidade.setNome(rs.getString("nome"));
                cidade.setEstado(rs.getString("estado"));
                cidades.add(cidade);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cidades;
    }
    
    public void insert(Cidade cidade) {
        String sql = "INSERT INTO cidade (nome, estado) VALUES (?, ?)";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cidade.getNome());
            stmt.setString(2, cidade.getEstado());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void update(Cidade cidade) {
        String sql = "UPDATE cidade SET nome = ?, estado = ? WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cidade.getNome());
            stmt.setString(2, cidade.getEstado());
            stmt.setInt(3, cidade.getId());
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM cidade WHERE id = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

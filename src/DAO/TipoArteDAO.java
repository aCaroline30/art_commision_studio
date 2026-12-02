package DAO;

import Conexao.ConexaoBD;
import DTO.TipoArteDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TipoArteDAO {

    public boolean salvar(TipoArteDTO tipoArte) {
        String sql = "INSERT INTO tipo_arte " +
                "(artista_id, nome, categoria_principal, descricao, preco_base, prazo_estimado_dias) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, tipoArte.getArtistaId());
            stmt.setString(2, tipoArte.getNome());
            stmt.setString(3, tipoArte.getCategoriaPrincipal());
            stmt.setString(4, tipoArte.getDescricao());
            stmt.setDouble(5, tipoArte.getPrecoBase());
            stmt.setInt(6, tipoArte.getPrazoEstimadoDias());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar tipo de arte: " + e.getMessage());
            return false;
        }
    }

    public List<TipoArteDTO> listar() {
        List<TipoArteDTO> tipos = new ArrayList<>();
        String sql = "SELECT id, artista_id, nome, categoria_principal, descricao, preco_base, prazo_estimado_dias " +
                "FROM tipo_arte";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                TipoArteDTO tipo = new TipoArteDTO();
                tipo.setId(rs.getInt("id"));
                tipo.setArtistaId(rs.getInt("artista_id"));
                tipo.setNome(rs.getString("nome"));
                tipo.setCategoriaPrincipal(rs.getString("categoria_principal"));
                tipo.setDescricao(rs.getString("descricao"));
                tipo.setPrecoBase(rs.getDouble("preco_base"));
                tipo.setPrazoEstimadoDias(rs.getInt("prazo_estimado_dias"));
                tipos.add(tipo);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar tipos de arte: " + e.getMessage());
        }

        return tipos;
    }
}
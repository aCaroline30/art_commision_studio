package DAO;

import Conexao.ConexaoBD;
import DTO.TipoArteTagDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TipoArteTagDAO {

    public boolean salvar(TipoArteTagDTO vinculo) {
        String sql = "INSERT INTO tipo_arte_tag (tipo_arte_id, tag_id) VALUES (?, ?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, vinculo.getTipoArteId());
            stmt.setInt(2, vinculo.getTagId());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao vincular tag ao tipo de arte: " + e.getMessage());
            return false;
        }
    }

    public List<TipoArteTagDTO> listar() {
        List<TipoArteTagDTO> lista = new ArrayList<>();
        String sql = "SELECT tipo_arte_id, tag_id FROM tipo_arte_tag";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                TipoArteTagDTO dto = new TipoArteTagDTO();
                dto.setTipoArteId(rs.getInt("tipo_arte_id"));
                dto.setTagId(rs.getInt("tag_id"));
                lista.add(dto);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar vínculos tipo_arte_tag: " + e.getMessage());
        }

        return lista;
    }

    public List<TipoArteTagDTO> listarPorTipoArte(int tipoArteId) {
        List<TipoArteTagDTO> lista = new ArrayList<>();
        String sql = "SELECT tipo_arte_id, tag_id FROM tipo_arte_tag WHERE tipo_arte_id = ?";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, tipoArteId);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    TipoArteTagDTO dto = new TipoArteTagDTO();
                    dto.setTipoArteId(rs.getInt("tipo_arte_id"));
                    dto.setTagId(rs.getInt("tag_id"));
                    lista.add(dto);
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar tags do tipo de arte: " + e.getMessage());
        }

        return lista;
    }

    public boolean remover(int tipoArteId, int tagId) {
        String sql = "DELETE FROM tipo_arte_tag WHERE tipo_arte_id = ? AND tag_id = ?";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, tipoArteId);
            stmt.setInt(2, tagId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Erro ao remover vínculo tipo_arte_tag: " + e.getMessage());
            return false;
        }
    }
}
package DAO;

import Conexao.ConexaoBD;
import DTO.TagEstiloDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TagEstiloDAO {

    public boolean salvar(TagEstiloDTO tagEstilo) {
        String sql = "INSERT INTO tag_estilo (nome) VALUES (?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tagEstilo.getNome());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar tag de estilo: " + e.getMessage());
            return false;
        }
    }

    public List<TagEstiloDTO> listar() {
        List<TagEstiloDTO> tags = new ArrayList<>();
        String sql = "SELECT id, nome FROM tag_estilo";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                TagEstiloDTO tag = new TagEstiloDTO();
                tag.setId(rs.getInt("id"));
                tag.setNome(rs.getString("nome"));
                tags.add(tag);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar tags de estilo: " + e.getMessage());
        }

        return tags;
    }
}
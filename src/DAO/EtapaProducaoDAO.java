package DAO;

import Conexao.ConexaoBD;
import DTO.EtapaProducaoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class EtapaProducaoDAO {

    public boolean salvar(EtapaProducaoDTO etapa) {
        String sql = "INSERT INTO etapa_producao " +
                "(encomenda_id, nome_etapa, status_etapa, data_atualizacao) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, etapa.getEncomendaId());
            stmt.setString(2, etapa.getNomeEtapa());
            stmt.setString(3, etapa.getStatusEtapa());

            if (etapa.getDataAtualizacao() != null) {
                stmt.setTimestamp(4, Timestamp.valueOf(etapa.getDataAtualizacao()));
            } else {
                stmt.setTimestamp(4, Timestamp.valueOf(java.time.LocalDateTime.now()));
            }

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar etapa de produção: " + e.getMessage());
            return false;
        }
    }

    public List<EtapaProducaoDTO> listar() {
        List<EtapaProducaoDTO> etapas = new ArrayList<>();
        String sql = "SELECT id, encomenda_id, nome_etapa, status_etapa, data_atualizacao " +
                "FROM etapa_producao";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                EtapaProducaoDTO etapa = new EtapaProducaoDTO();
                etapa.setId(rs.getInt("id"));
                etapa.setEncomendaId(rs.getInt("encomenda_id"));
                etapa.setNomeEtapa(rs.getString("nome_etapa"));
                etapa.setStatusEtapa(rs.getString("status_etapa"));

                Timestamp ts = rs.getTimestamp("data_atualizacao");
                if (ts != null) {
                    etapa.setDataAtualizacao(ts.toLocalDateTime());
                }

                etapas.add(etapa);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar etapas de produção: " + e.getMessage());
        }

        return etapas;
    }
}
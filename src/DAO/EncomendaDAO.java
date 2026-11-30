package DAO;

import Conexao.ConexaoBD;
import DTO.EncomendaDTO;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class EncomendaDAO {

    public boolean salvar(EncomendaDTO encomenda) {
        String statusFinal = (encomenda.getStatus() == null || encomenda.getStatus().trim().isEmpty())
                ? "Solicitada"
                : encomenda.getStatus().trim();

        String sql = "INSERT INTO encomenda " +
                "(cliente_id, artista_id, tipo_arte_id, descricao_personalizada, valor_total, status, data_entrega_prevista, data_conclusao) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, encomenda.getClienteId());
            stmt.setInt(2, encomenda.getArtistaId());
            stmt.setInt(3, encomenda.getTipoArteId());
            stmt.setString(4, encomenda.getDescricaoPersonalizada());
            stmt.setBigDecimal(5, encomenda.getValorTotal());
            stmt.setString(6, statusFinal);

            if (encomenda.getDataEntregaPrevista() != null) {
                stmt.setDate(7, Date.valueOf(encomenda.getDataEntregaPrevista()));
            } else {
                stmt.setNull(7, java.sql.Types.DATE);
            }

            if (encomenda.getDataConclusao() != null) {
                stmt.setTimestamp(8, Timestamp.valueOf(encomenda.getDataConclusao()));
            } else {
                stmt.setNull(8, java.sql.Types.TIMESTAMP);
            }

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar encomenda: " + e.getMessage());
            return false;
        }
    }

    public List<EncomendaDTO> listar() {
        List<EncomendaDTO> encomendas = new ArrayList<>();
        String sql = "SELECT id, cliente_id, artista_id, tipo_arte_id, descricao_personalizada, " +
                "valor_total, status, data_solicitacao, data_entrega_prevista, data_conclusao " +
                "FROM encomenda";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                EncomendaDTO e = new EncomendaDTO();
                e.setId(rs.getInt("id"));
                e.setClienteId(rs.getInt("cliente_id"));
                e.setArtistaId(rs.getInt("artista_id"));
                e.setTipoArteId(rs.getInt("tipo_arte_id"));
                e.setDescricaoPersonalizada(rs.getString("descricao_personalizada"));
                e.setValorTotal(rs.getBigDecimal("valor_total"));
                e.setStatus(rs.getString("status"));
                e.setDataSolicitacao(rs.getTimestamp("data_solicitacao"));

                Date dataEntrega = rs.getDate("data_entrega_prevista");
                if (dataEntrega != null) {
                    e.setDataEntregaPrevista(dataEntrega.toLocalDate());
                }

                Timestamp dataConclusao = rs.getTimestamp("data_conclusao");
                if (dataConclusao != null) {
                    e.setDataConclusao(dataConclusao.toLocalDateTime());
                }

                encomendas.add(e);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar encomendas: " + e.getMessage());
        }

        return encomendas;
    }
}
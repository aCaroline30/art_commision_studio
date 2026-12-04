package DAO;

import Conexao.ConexaoBD;
import DTO.RelatorioEncomendaDTO;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RelatorioDAO {

    public List<RelatorioEncomendaDTO> listarResumoEncomendas(Integer clienteId, Integer artistaId) {
        List<RelatorioEncomendaDTO> lista = new ArrayList<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT e.id, c.nome AS cliente_nome, a.nome AS artista_nome, ");
        sql.append("t.nome AS tipo_arte_nome, e.data_entrega_prevista, e.status, e.valor_total ");
        sql.append("FROM encomenda e ");
        sql.append("INNER JOIN cliente c ON e.cliente_id = c.id ");
        sql.append("INNER JOIN artista a ON e.artista_id = a.id ");
        sql.append("INNER JOIN tipo_arte t ON e.tipo_arte_id = t.id ");
        sql.append("WHERE 1=1 ");

        if (clienteId != null) {
            sql.append("AND e.cliente_id = ? ");
        }
        if (artistaId != null) {
            sql.append("AND e.artista_id = ? ");
        }

        sql.append("ORDER BY e.id ASC");

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;
            if (clienteId != null) {
                stmt.setInt(paramIndex++, clienteId);
            }
            if (artistaId != null) {
                stmt.setInt(paramIndex++, artistaId);
            }

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    RelatorioEncomendaDTO dto = new RelatorioEncomendaDTO();
                    dto.setEncomendaId(rs.getInt("id"));
                    dto.setNomeCliente(rs.getString("cliente_nome"));
                    dto.setNomeArtista(rs.getString("artista_nome"));
                    dto.setNomeTipoArte(rs.getString("tipo_arte_nome"));

                    Date prazo = rs.getDate("data_entrega_prevista");
                    if (prazo != null) {
                        dto.setPrazoEntrega(prazo.toLocalDate());
                    }

                    dto.setStatus(rs.getString("status"));
                    dto.setValorTotal(rs.getDouble("valor_total"));
                    lista.add(dto);
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao gerar relatorio de encomendas: " + e.getMessage());
        }

        return lista;
    }
}
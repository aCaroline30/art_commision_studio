package DAO;

import Conexao.ConexaoBD;
import DTO.PagamentoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class PagamentoDAO {

    public boolean salvar(PagamentoDTO pagamento) {
        String sql = "INSERT INTO pagamento " +
                "(encomenda_id, valor, tipo, forma_pagamento, status, data_pagamento) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pagamento.getEncomendaId());
            stmt.setDouble(2, pagamento.getValor());
            stmt.setString(3, pagamento.getTipo());
            stmt.setString(4, pagamento.getFormaPagamento());
            stmt.setString(5, pagamento.getStatus());

            if (pagamento.getDataPagamento() != null) {
                stmt.setTimestamp(6, Timestamp.valueOf(pagamento.getDataPagamento()));
            } else {
                stmt.setTimestamp(6, null);
            }

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar pagamento: " + e.getMessage());
            return false;
        }
    }

    public List<PagamentoDTO> listar() {
        List<PagamentoDTO> pagamentos = new ArrayList<>();
        String sql = "SELECT id, encomenda_id, valor, tipo, forma_pagamento, status, data_pagamento " +
                "FROM pagamento";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PagamentoDTO p = new PagamentoDTO();
                p.setId(rs.getInt("id"));
                p.setEncomendaId(rs.getInt("encomenda_id"));
                p.setValor(rs.getDouble("valor"));
                p.setTipo(rs.getString("tipo"));
                p.setFormaPagamento(rs.getString("forma_pagamento"));
                p.setStatus(rs.getString("status"));

                Timestamp ts = rs.getTimestamp("data_pagamento");
                if (ts != null) {
                    p.setDataPagamento(ts.toLocalDateTime());
                }

                pagamentos.add(p);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar pagamentos: " + e.getMessage());
        }

        return pagamentos;
    }
}
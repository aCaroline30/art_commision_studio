package DAO;

import Conexao.ConexaoBD;
import DTO.ClienteDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
	
	public ClienteDTO buscarPorEmail(String email) {
	    String sql = "SELECT id, nome, email FROM cliente WHERE email = ?";

	    try (Connection conn = ConexaoBD.conectar();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setString(1, email);

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                ClienteDTO cliente = new ClienteDTO();
	                cliente.setId(rs.getInt("id"));
	                cliente.setNome(rs.getString("nome"));
	                cliente.setEmail(rs.getString("email"));
	                return cliente;
	            }
	        }

	    } catch (SQLException e) {
	        System.out.println("Erro ao buscar cliente por e-mail: " + e.getMessage());
	    }

	    return null;
	}
	

    public boolean salvar(ClienteDTO cliente) {
        String sql = "INSERT INTO cliente (nome, email) VALUES (?, ?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cliente.getNome());
            stmt.setString(2, cliente.getEmail());
            stmt.executeUpdate();
            conn.close();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
            return false;
        }
    }

    public List<ClienteDTO> listar() {
        List<ClienteDTO> clientes = new ArrayList<>();
        String sql = "SELECT id, nome, email FROM cliente";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ClienteDTO c = new ClienteDTO();
                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));
                c.setEmail(rs.getString("email"));
                clientes.add(c);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar clientes: " + e.getMessage());
        }

        return clientes;
    }
}
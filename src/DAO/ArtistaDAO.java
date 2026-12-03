package DAO;

import Conexao.ConexaoBD;
import DTO.ArtistaDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ArtistaDAO {
	
	public ArtistaDTO autenticar(String email, String senha) {
	    String sql = "SELECT id, nome, email, senha, slots_maximos FROM artista WHERE email = ? AND senha = ?";

	    try (Connection conn = ConexaoBD.conectar();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setString(1, email);
	        stmt.setString(2, senha);

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                ArtistaDTO artista = new ArtistaDTO();
	                artista.setId(rs.getInt("id"));
	                artista.setNome(rs.getString("nome"));
	                artista.setEmail(rs.getString("email"));
	                artista.setSenha(rs.getString("senha"));
	                artista.setSlotsMaximos(rs.getInt("slots_maximos"));
	                return artista;
	            }
	        }

	    } catch (SQLException e) {
	        System.out.println("Erro ao autenticar artista: " + e.getMessage());
	    }

	    return null;
	}

    public boolean salvar(ArtistaDTO artista) {
        String sql = "INSERT INTO artista (nome, email, senha) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, artista.getNome());
            stmt.setString(2, artista.getEmail());
            stmt.setString(3, artista.getSenha());
            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao salvar artista: " + e.getMessage());
            return false;
        }
    }

    public List<ArtistaDTO> listar() {
        List<ArtistaDTO> artistas = new ArrayList<>();
        String sql = "SELECT id, nome, email, senha FROM artista";

        try (Connection conn = ConexaoBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ArtistaDTO a = new ArtistaDTO();
                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setEmail(rs.getString("email"));
                a.setSenha(rs.getString("senha"));
                artistas.add(a);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar artistas: " + e.getMessage());
        }

        return artistas;
        
        
    }
}
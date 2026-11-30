package BO;

import DAO.ArtistaDAO;
import DTO.ArtistaDTO;
import java.util.List;

public class ArtistaBO {

    private ArtistaDAO artistaDAO = new ArtistaDAO();

    public boolean cadastrar(ArtistaDTO artista) {
        if (artista == null) {
            System.out.println("Dados do artista inválidos.");
            return false;
        }

        if (artista.getNome() == null || artista.getNome().trim().isEmpty()) {
            System.out.println("Nome do artista obrigatório.");
            return false;
        }

        if (artista.getEmail() == null || !artista.getEmail().contains("@")) {
            System.out.println("E-mail do artista inválido.");
            return false;
        }

        if (artista.getSenha() == null || artista.getSenha().trim().isEmpty()) {
            System.out.println("Senha do artista obrigatória.");
            return false;
        }

        return artistaDAO.salvar(artista);
    }

    public List<ArtistaDTO> listarArtistas() {
        return artistaDAO.listar();
    }
}
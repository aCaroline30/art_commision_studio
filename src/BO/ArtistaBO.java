package BO;

import DAO.ArtistaDAO;
import DTO.ArtistaDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario.Perfil;
import java.util.ArrayList;
import java.util.List;

public class ArtistaBO {

    private ArtistaDAO artistaDAO = new ArtistaDAO();

    public boolean cadastrar(ArtistaDTO artista) {
    	
        // Apenas ADMIN cadastra novos artistas no estúdio
        if (!Autorizacao.temPerfil(Perfil.ADMIN)) {
            return false;
        }

        if (artista == null || artista.getNome() == null || artista.getNome().trim().isEmpty()) {
            System.out.println("Nome do artista obrigatório.");
            return false;
        }

        if (artista.getEmail() == null || artista.getEmail().trim().isEmpty() || !artista.getEmail().contains("@")) {
            System.out.println("E-mail do artista inválido.");
            return false;
        }

        if (artista.getSenha() == null || artista.getSenha().length() < 6) {
            System.out.println("A senha do artista deve ter pelo menos 6 caracteres.");
            return false;
        }

        artista.setNome(artista.getNome().trim());
        artista.setEmail(artista.getEmail().trim());
        return artistaDAO.salvar(artista);
    }

    public List<ArtistaDTO> listarArtistas() {
        // Qualquer perfil autenticado pode consultar os artistas disponíveis
        if (!Autorizacao.exigirLogin()) {
            return new ArrayList<>();
        }
        return artistaDAO.listar();
    }
}
package BO;

import DAO.ArtistaDAO;
import DAO.ClienteDAO;
import DTO.ArtistaDTO;
import DTO.ClienteDTO;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;

public class AutenticacaoBO {

    private static final String ADMIN_EMAIL = "admin@estudio.com";
    private static final String ADMIN_SENHA = "admin123";

    private ArtistaDAO artistaDAO = new ArtistaDAO();
    private ClienteDAO clienteDAO = new ClienteDAO();

    public boolean loginAdmin(String email, String senha) {
        if (email == null || senha == null) {
            return false;
        }
        if (ADMIN_EMAIL.equalsIgnoreCase(email.trim()) && ADMIN_SENHA.equals(senha)) {
            SessaoUsuario.iniciarSessao(Perfil.ADMIN, 0, "Administrador", ADMIN_EMAIL);
            return true;
        }
        System.out.println("Credenciais de administrador inválidas.");
        return false;
    }

    public boolean loginArtista(String email, String senha) {
        if (email == null || email.trim().isEmpty() || senha == null || senha.isEmpty()) {
            System.out.println("E-mail e senha são obrigatórios.");
            return false;
        }

        ArtistaDTO artista = artistaDAO.autenticar(email.trim(), senha);
        if (artista != null) {
            SessaoUsuario.iniciarSessao(Perfil.ARTISTA, artista.getId(), artista.getNome(), artista.getEmail());
            return true;
        }

        System.out.println("E-mail ou senha de artista inválidos.");
        return false;
    }

    public boolean loginClientePorEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            System.out.println("E-mail do cliente é obrigatório.");
            return false;
        }

        ClienteDTO cliente = clienteDAO.buscarPorEmail(email.trim());
        if (cliente != null) {
            SessaoUsuario.iniciarSessao(Perfil.CLIENTE, cliente.getId(), cliente.getNome(), cliente.getEmail());
            return true;
        }

        System.out.println("Cliente não encontrado com esse e-mail.");
        return false;
    }

    public void logout() {
        SessaoUsuario.encerrarSessao();
    }
}
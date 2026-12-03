package BO;

import DAO.ClienteDAO;
import DTO.ClienteDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;
import java.util.ArrayList;
import java.util.List;

public class ClienteBO {

    private ClienteDAO clienteDAO = new ClienteDAO();

    public boolean cadastrar(ClienteDTO cliente) {
        // Permite cadastro público (novo cliente) ou feito pelo ADMIN
        if (SessaoUsuario.isLogado() && SessaoUsuario.getPerfilAtual() != Perfil.ADMIN) {
            System.out.println("Acesso negado: apenas administradores ou novos usuários podem cadastrar clientes.");
            return false;
        }

        if (cliente == null || cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            System.out.println("Nome do cliente obrigatório.");
            return false;
        }

        if (cliente.getEmail() == null || cliente.getEmail().trim().isEmpty() || !cliente.getEmail().contains("@")) {
            System.out.println("E-mail do cliente inválido.");
            return false;
        }

        cliente.setNome(cliente.getNome().trim());
        cliente.setEmail(cliente.getEmail().trim());
        return clienteDAO.salvar(cliente);
    }

    public List<ClienteDTO> listarClientes() {
        List<ClienteDTO> resultado = new ArrayList<>();

        if (!Autorizacao.exigirLogin()) {
            return resultado;
        }

        List<ClienteDTO> todos = clienteDAO.listar();
        Perfil perfil = SessaoUsuario.getPerfilAtual();

        // ADMIN e ARTISTA podem visualizar a lista de clientes
        if (perfil == Perfil.ADMIN || perfil == Perfil.ARTISTA) {
            return todos;
        }

        // CLIENTE vê apenas o próprio registro
        int usuarioId = SessaoUsuario.getUsuarioId();
        for (ClienteDTO c : todos) {
            if (c.getId() == usuarioId) {
                resultado.add(c);
            }
        }

        return resultado;
    }
}
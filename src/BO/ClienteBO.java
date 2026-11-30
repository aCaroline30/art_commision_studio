package BO;

import DAO.ClienteDAO;
import DTO.ClienteDTO;
import java.util.List;

public class ClienteBO {

    private ClienteDAO clienteDAO = new ClienteDAO();

    public boolean cadastrar(ClienteDTO cliente) {
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            System.out.println("Nome obrigatório.");
            return false;
        }

        if (cliente.getEmail() == null || !cliente.getEmail().contains("@")) {
            System.out.println("E-mail inválido.");
            return false;
        }

        return clienteDAO.salvar(cliente);
    }

    public List<ClienteDTO> listarClientes() {
        return clienteDAO.listar();
    }
}
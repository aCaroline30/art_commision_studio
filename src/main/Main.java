package main;

import BO.ClienteBO;
import BO.ArtistaBO;
import DTO.ClienteDTO;
import DTO.ArtistaDTO;
import java.util.List;

public class Main {

    public static void main(String[] args) {
    	
        // 1. Cria o objeto com os dados do cliente
        ClienteDTO cliente = new ClienteDTO("Lucas Oliveira", "lucas@email.com");

        // 2. Envia para o BO (que valida e chama o DAO)
        ClienteBO clienteBO = new ClienteBO();
        boolean cadastrou = clienteBO.cadastrar(cliente);

        if (cadastrou) {
            System.out.println("Cliente salvo com sucesso!");
        }

        // 3. Busca os clientes salvos no banco e exibe
        List<ClienteDTO> lista = clienteBO.listarClientes();
        for (ClienteDTO c : lista) {
            System.out.println(c.getId() + " - " + c.getNome() + " (" + c.getEmail() + ")");
        }
        
        ArtistaDTO artista = new ArtistaDTO("Carlos Mendes", "carlos@estudio.com", "123456");
        ArtistaBO artistaBO = new ArtistaBO();

        if (artistaBO.cadastrar(artista)) {
            System.out.println("Artista salvo com sucesso!");
        }

        for (ArtistaDTO a : artistaBO.listarArtistas()) {
            System.out.println(a.getId() + " - " + a.getNome() + " (" + a.getEmail() + ")");
        }
    }
}
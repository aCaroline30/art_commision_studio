
package main;
import BO.ArtistaBO;
import BO.ClienteBO;
import BO.EncomendaBO;
import DTO.ArtistaDTO;
import DTO.ClienteDTO;
import DTO.EncomendaDTO;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ClienteBO clienteBO = new ClienteBO();
        ArtistaBO artistaBO = new ArtistaBO();
        EncomendaBO encomendaBO = new EncomendaBO();

        // 1. CLIENTES
        /*
        ClienteDTO novoCliente = new ClienteDTO("Lucas Oliveira", "lucas@email.com");
        if (clienteBO.cadastrar(novoCliente)) {
            System.out.println("Cliente salvo com sucesso!");
        }
        */

        System.out.println("=== CLIENTES ===");
        List<ClienteDTO> clientes = clienteBO.listarClientes();
        for (ClienteDTO c : clientes) {
            System.out.println(c.getId() + " - " + c.getNome() + " (" + c.getEmail() + ")");
        }

        // 2. ARTISTAS
        /*
        ArtistaDTO novoArtista = new ArtistaDTO("Carlos Mendes", "carlos@estudio.com", "123456");
        if (artistaBO.cadastrar(novoArtista)) {
            System.out.println("Artista salvo com sucesso!");
        }
        */

        System.out.println("\n=== ARTISTAS ===");
        List<ArtistaDTO> artistas = artistaBO.listarArtistas();
        for (ArtistaDTO a : artistas) {
            System.out.println(a.getId() + " - " + a.getNome() + " (" + a.getEmail() + ")");
        }

        // 3. ENCOMENDAS
        // Pega automaticamente o ID de um cliente e de um artista já existentes no banco
        if (!clientes.isEmpty() && !artistas.isEmpty()) {
            int clienteId = clientes.get(0).getId();
            int artistaId = artistas.get(0).getId();
            int tipoArteId = 2; 

            EncomendaDTO novaEncomenda = new EncomendaDTO(
                    clienteId,
                    artistaId,
                    tipoArteId,
                    "Retrato estilizado de personagem em alta resolução",
                    new BigDecimal("180.00"),
                    LocalDate.of(2026, 12, 15)
            );

            if (encomendaBO.cadastrar(novaEncomenda)) {
                System.out.println("\nEncomenda salva com sucesso!");
            }
        } else {
            System.out.println("\nCadastre pelo menos um cliente e um artista antes de criar uma encomenda.");
        }

        System.out.println("\n=== ENCOMENDAS ===");
        for (EncomendaDTO e : encomendaBO.listarEncomendas()) {
            System.out.println(e.getId() +
                    " | Cliente ID: " + e.getClienteId() +
                    " | Artista ID: " + e.getArtistaId() +
                    " | TipoArte ID: " + e.getTipoArteId() +
                    " | Valor: R$ " + e.getValorTotal() +
                    " | Status: " + e.getStatus());
        }
    }
}
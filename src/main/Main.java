package main;

import BO.ArtistaBO;
import BO.ClienteBO;
import BO.EncomendaBO;
import BO.EtapaProducaoBO;
import BO.PagamentoBO;
import BO.TagEstiloBO;
import BO.TipoArteBO;
import BO.TipoArteTagBO;
import DTO.ArtistaDTO;
import DTO.ClienteDTO;
import DTO.EncomendaDTO;
import DTO.EtapaProducaoDTO;
import DTO.PagamentoDTO;
import DTO.TagEstiloDTO;
import DTO.TipoArteDTO;
import DTO.TipoArteTagDTO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        ClienteBO clienteBO = new ClienteBO();
        ArtistaBO artistaBO = new ArtistaBO();
        TagEstiloBO tagEstiloBO = new TagEstiloBO();
        TipoArteBO tipoArteBO = new TipoArteBO();
        EncomendaBO encomendaBO = new EncomendaBO();
        EtapaProducaoBO etapaBO = new EtapaProducaoBO();
        PagamentoBO pagamentoBO = new PagamentoBO();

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

        /*
        TagEstiloDTO novaTag = new TagEstiloDTO("Anime");
        if (tagEstiloBO.cadastrar(novaTag)) {
            System.out.println("\nTag de estilo salva com sucesso!");
        }
        */

        System.out.println("\n=== TAGS DE ESTILO ===");
        List<TagEstiloDTO> tags = tagEstiloBO.listarTags();
        for (TagEstiloDTO tag : tags) {
            System.out.println(tag.getId() + " - " + tag.getNome());
        }

        // 4. TIPOS DE ARTE
        if (!artistas.isEmpty()) {
            int artistaId = artistas.get(0).getId();

            /*
            TipoArteDTO novoTipoArte = new TipoArteDTO(
                    artistaId,
                    "Ilustracao Digital Completa",
                    "Personagem",
                    "Arte digital colorida com cenário simples",
                    220.00,
                    10
            );
            if (tipoArteBO.cadastrar(novoTipoArte)) {
                System.out.println("\nTipo de arte salvo com sucesso!");
            }
            */
        }

        System.out.println("\n=== TIPOS DE ARTE ===");
        List<TipoArteDTO> tiposArte = tipoArteBO.listarTiposArte();
        for (TipoArteDTO t : tiposArte) {
            System.out.println(t.getId() + " - " + t.getNome() +
                    " | Categoria: " + t.getCategoriaPrincipal() +
                    " | Preço base: R$ " + t.getPrecoBase() +
                    " | Prazo: " + t.getPrazoEstimadoDias() + " dias" +
                    " | Artista ID: " + t.getArtistaId());
        }

        // 5. ENCOMENDAS
        if (!clientes.isEmpty() && !artistas.isEmpty() && !tiposArte.isEmpty()) {
            int clienteId = clientes.get(0).getId();
            int artistaId = artistas.get(0).getId();
            int tipoArteId = tiposArte.get(0).getId();

            /*
            EncomendaDTO novaEncomenda = new EncomendaDTO(
                    clienteId,
                    artistaId,
                    tipoArteId,
                    "Retrato estilizado de personagem em alta resolução",
                    180.00,
                    LocalDate.of(2026, 12, 15)
            );
            if (encomendaBO.cadastrar(novaEncomenda)) {
                System.out.println("\nEncomenda salva com sucesso!");
            }
            */
        } else {
            System.out.println("\nPara cadastrar encomenda, é preciso ter ao menos 1 cliente, 1 artista e 1 tipo de arte.");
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
        
        TipoArteTagBO tipoArteTagBO = new TipoArteTagBO();

        if (!tiposArte.isEmpty() && !tags.isEmpty()) {
            int tipoArteId = tiposArte.get(0).getId();
            int tagId = tags.get(0).getId();
          
            /*
            TipoArteTagDTO novoVinculo = new TipoArteTagDTO(tipoArteId, tagId);
            if (tipoArteTagBO.vincular(novoVinculo)) {
                System.out.println("\nTag vinculada ao tipo de arte com sucesso!");
            }
            */
        }

        System.out.println("\n=== VÍNCULOS TIPO_ARTE_TAG ===");
        for (TipoArteTagDTO v : tipoArteTagBO.listarTodos()) {
            System.out.println("TipoArte ID: " + v.getTipoArteId() + " <-> Tag ID: " + v.getTagId());
        }

        PagamentoDTO novoPagamento = new PagamentoDTO(
                1, 
                90.00,
                "Sinal",
                "Pix",
                "Pago",
                LocalDateTime.now()
        );

        if (pagamentoBO.cadastrar(novoPagamento)) {
            System.out.println("Pagamento salvo com sucesso!");
        }

        System.out.println("\n=== PAGAMENTOS ===");
        for (PagamentoDTO p : pagamentoBO.listarPagamentos()) {
            System.out.println(p.getId() +
                    " | Encomenda ID: " + p.getEncomendaId() +
                    " | Valor: R$ " + p.getValor() +
                    " | Tipo: " + p.getTipo() +
                    " | Forma: " + p.getFormaPagamento() +
                    " | Status: " + p.getStatus() +
                    " | Data: " + p.getDataPagamento());
        }
        
       

        EtapaProducaoDTO novaEtapa = new EtapaProducaoDTO(
                1,
                "Esboço inicial",
                "Em andamento",
                LocalDateTime.now()
        );

        if (etapaBO.cadastrar(novaEtapa)) {
            System.out.println("Etapa de produção salva com sucesso!");
        }

        System.out.println("\n=== ETAPAS DE PRODUÇÃO ===");
        for (EtapaProducaoDTO ep : etapaBO.listarEtapas()) {
            System.out.println(ep.getId() +
                    " | Encomenda ID: " + ep.getEncomendaId() +
                    " | Etapa: " + ep.getNomeEtapa() +
                    " | Estado: " + ep.getStatusEtapa() +
                    " | Atualizado em: " + ep.getDataAtualizacao());
        }
    }
}
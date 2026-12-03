package main;

import BO.ArtistaBO;
import BO.AutenticacaoBO;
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
import Seguranca.SessaoUsuario;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        AutenticacaoBO authBO = new AutenticacaoBO();
        ClienteBO clienteBO = new ClienteBO();
        ArtistaBO artistaBO = new ArtistaBO();
        TagEstiloBO tagEstiloBO = new TagEstiloBO();
        TipoArteBO tipoArteBO = new TipoArteBO();
        EncomendaBO encomendaBO = new EncomendaBO();
        EtapaProducaoBO etapaBO = new EtapaProducaoBO();
        PagamentoBO pagamentoBO = new PagamentoBO();
        TipoArteTagBO tipoArteTagBO = new TipoArteTagBO();

        // 1. TESTE SEM LOGIN (deve bloquear listagens protegidas e cadastros)
        System.out.println("=== 1. TESTE SEM LOGIN ===");
        authBO.logout();
        System.out.println("Logado? " + SessaoUsuario.isLogado());
        System.out.println("Encomendas visíveis sem login: " + encomendaBO.listarEncomendas().size());
        tipoArteBO.cadastrar(new TipoArteDTO(
                1,
                "Teste Sem Login",
                "Personagem",
                "Tentativa sem autenticação",
                150.00,
                7
        ));

        // 2. TESTE COM PERFIL ADMIN
        System.out.println("\n=== 2. TESTE PERFIL ADMIN ===");
        if (authBO.loginAdmin("admin@estudio.com", "admin123")) {
            System.out.println("Usuário: " + SessaoUsuario.getNome() + " | Perfil: " + SessaoUsuario.getPerfilAtual());

            List<ClienteDTO> clientes = clienteBO.listarClientes();
            System.out.println("Total de clientes (ADMIN): " + clientes.size());
            for (ClienteDTO c : clientes) {
                System.out.println("  - " + c.getId() + ": " + c.getNome() + " (" + c.getEmail() + ")");
            }

            List<ArtistaDTO> artistas = artistaBO.listarArtistas();
            System.out.println("Total de artistas (ADMIN): " + artistas.size());
            for (ArtistaDTO a : artistas) {
                System.out.println("  - " + a.getId() + ": " + a.getNome() + " (" + a.getEmail() + ")");
            }

            System.out.println("Total de encomendas (ADMIN): " + encomendaBO.listarEncomendas().size());
            authBO.logout();
        }

        // 3. TESTE COM PERFIL ARTISTA
        System.out.println("\n=== 3. TESTE PERFIL ARTISTA ===");
        if (authBO.loginArtista("lucas.almeida@studioarte.com.br", "$2y$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi")) {
            System.out.println("Usuário: " + SessaoUsuario.getNome() +
                    " | ID: " + SessaoUsuario.getUsuarioId() +
                    " | Perfil: " + SessaoUsuario.getPerfilAtual());

            System.out.println("Encomendas do artista: " + encomendaBO.listarEncomendas().size());
            System.out.println("Pagamentos visíveis ao artista: " + pagamentoBO.listarPagamentos().size());
            System.out.println("Etapas visíveis ao artista: " + etapaBO.listarEtapas().size());

            // Exemplo de cadastro de tipo de arte (descomente para testar gravação no banco)
            /*
            TipoArteDTO novoTipo = new TipoArteDTO(
                    999, // será substituído pelo ID do artista logado na sessão
                    "Ilustração Digital",
                    "Personagem",
                    "Arte colorida em alta resolução",
                    220.00,
                    10
            );
            tipoArteBO.cadastrar(novoTipo);
            */

            authBO.logout();
        }

        // 4. TESTE COM PERFIL CLIENTE (deve ver só seus dados e falhar em ações restritas)
        System.out.println("\n=== 4. TESTE PERFIL CLIENTE ===");
        if (authBO.loginClientePorEmail("ana.souza@email.com")) {
            System.out.println("Usuário: " + SessaoUsuario.getNome() +
                    " | ID: " + SessaoUsuario.getUsuarioId() +
                    " | Perfil: " + SessaoUsuario.getPerfilAtual());

            System.out.println("Encomendas do cliente: " + encomendaBO.listarEncomendas().size());
            for (EncomendaDTO e : encomendaBO.listarEncomendas()) {
                System.out.println("  - Encomenda #" + e.getId() +
                        " | Cliente ID: " + e.getClienteId() +
                        " | Valor: R$ " + e.getValorTotal() +
                        " | Status: " + e.getStatus());
            }

            System.out.println("Pagamentos do cliente: " + pagamentoBO.listarPagamentos().size());
            System.out.println("Etapas visíveis ao cliente: " + etapaBO.listarEtapas().size());

            // Tentativa bloqueada: cliente não pode cadastrar tipo de arte nem etapa de produção
            tipoArteBO.cadastrar(new TipoArteDTO(
                    1,
                    "Tentativa Cliente",
                    "Personagem",
                    "Deve ser bloqueado",
                    100.00,
                    5
            ));

            etapaBO.cadastrar(new EtapaProducaoDTO(
                    1,
                    "Finalização",
                    "Concluído",
                    LocalDateTime.now()
            ));

            // Exemplo de cadastro de encomenda pelo cliente (descomente para testar gravação no banco)
            /*
            List<TipoArteDTO> tipos = tipoArteBO.listarTiposArte();
            if (!tipos.isEmpty()) {
                TipoArteDTO tipoEscolhido = tipos.get(0);
                EncomendaDTO novaEncomenda = new EncomendaDTO(
                        0, // será substituído pelo ID do cliente logado na sessão
                        tipoEscolhido.getArtistaId(),
                        tipoEscolhido.getId(),
                        "Encomenda de teste do cliente",
                        tipoEscolhido.getPrecoBase(),
                        LocalDate.of(2026, 12, 20)
                );
                encomendaBO.cadastrar(novaEncomenda);
            }
            */

            authBO.logout();
        }

        // 5. CONSULTA GERAL DE APOIO (opcional, com sessão ADMIN)
        System.out.println("\n=== 5. DADOS DE APOIO (SESSÃO ADMIN) ===");
        if (authBO.loginAdmin("admin@estudio.com", "admin123")) {
            List<TagEstiloDTO> tags = tagEstiloBO.listarTags();
            System.out.println("Tags cadastradas: " + tags.size());
            for (TagEstiloDTO tag : tags) {
                System.out.println("  - " + tag.getId() + ": " + tag.getNome());
            }

            List<TipoArteTagDTO> vinculos = tipoArteTagBO.listarTodos();
            System.out.println("Vínculos tipo_arte_tag: " + vinculos.size());
            for (TipoArteTagDTO v : vinculos) {
                System.out.println("  - TipoArte ID " + v.getTipoArteId() + " <-> Tag ID " + v.getTagId());
            }

            authBO.logout();
        }
    }
}
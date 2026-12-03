package main;

import BO.ArtistaBO;
import BO.AutenticacaoBO;
import BO.ClienteBO;
import BO.EncomendaBO;
import BO.EtapaProducaoBO;
import BO.PagamentoBO;
import BO.RelatorioBO;
import BO.TagEstiloBO;
import BO.TipoArteBO;
import BO.TipoArteTagBO;
import DTO.ArtistaDTO;
import DTO.ClienteDTO;
import DTO.EncomendaDTO;
import DTO.EtapaProducaoDTO;
import DTO.PagamentoDTO;
import DTO.RelatorioEncomendaDTO;
import DTO.TagEstiloDTO;
import DTO.TipoArteDTO;
import DTO.TipoArteTagDTO;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final AutenticacaoBO authBO = new AutenticacaoBO();
    private static final ClienteBO clienteBO = new ClienteBO();
    private static final ArtistaBO artistaBO = new ArtistaBO();
    private static final TagEstiloBO tagEstiloBO = new TagEstiloBO();
    private static final TipoArteBO tipoArteBO = new TipoArteBO();
    private static final TipoArteTagBO tipoArteTagBO = new TipoArteTagBO();
    private static final EncomendaBO encomendaBO = new EncomendaBO();
    private static final PagamentoBO pagamentoBO = new PagamentoBO();
    private static final EtapaProducaoBO etapaBO = new EtapaProducaoBO();
    private static final RelatorioBO relatorioBO = new RelatorioBO();

    public static void main(String[] args) {
        boolean executando = true;

        while (executando) {
            if (!SessaoUsuario.isLogado()) {
                executando = menuDeslogado();
            } else {
                executando = menuLogado();
            }
        }

        scanner.close();
    }

    private static boolean menuDeslogado() {
        System.out.println("\n=== SISTEMA DE GESTAO DE ENCOMENDAS ===");
        System.out.println("1 - Login ADMIN");
        System.out.println("2 - Login ARTISTA");
        System.out.println("3 - Login CLIENTE (por e-mail)");
        System.out.println("4 - Cadastrar novo CLIENTE");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");

        int opcao = lerInteiro();

        switch (opcao) {
            case 1:
                System.out.print("E-mail: ");
                String emailAdmin = scanner.nextLine().trim();
                System.out.print("Senha: ");
                String senhaAdmin = scanner.nextLine();
                authBO.loginAdmin(emailAdmin, senhaAdmin);
                return true;

            case 2:
                System.out.print("E-mail: ");
                String emailArtista = scanner.nextLine().trim();
                System.out.print("Senha: ");
                String senhaArtista = scanner.nextLine();
                authBO.loginArtista(emailArtista, senhaArtista);
                return true;

            case 3:
                System.out.print("E-mail do cliente: ");
                String emailCliente = scanner.nextLine().trim();
                authBO.loginClientePorEmail(emailCliente);
                return true;

            case 4:
                cadastrarCliente();
                return true;

            case 0:
                System.out.println("Encerrando o sistema...");
                return false;

            default:
                System.out.println("Opcao invalida.");
                return true;
        }
    }

    private static boolean menuLogado() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("Usuario: " + SessaoUsuario.getNome() + " | Perfil: " + SessaoUsuario.getPerfilAtual());
        System.out.println("1 - Cadastrar encomenda");
        System.out.println("2 - Listar encomendas");
        System.out.println("3 - Registrar pagamento");
        System.out.println("4 - Listar pagamentos");
        System.out.println("5 - Registrar etapa de producao");
        System.out.println("6 - Listar etapas de producao");
        System.out.println("7 - Cadastrar tipo de arte");
        System.out.println("8 - Listar tipos de arte");
        System.out.println("9 - Cadastrar tag de estilo");
        System.out.println("10 - Listar tags de estilo");
        System.out.println("11 - Vincular tag a tipo de arte");
        System.out.println("12 - Listar vinculos tipo de arte / tag");
        System.out.println("13 - Listar clientes");
        System.out.println("14 - Cadastrar artista");
        System.out.println("15 - Listar artistas");
        System.out.println("16 - Relatorio: Resumo de encomendas");
        System.out.println("17 - Logout");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");

        int opcao = lerInteiro();

        switch (opcao) {
            case 1:
                cadastrarEncomenda();
                return true;
            case 2:
                listarEncomendas();
                return true;
            case 3:
                cadastrarPagamento();
                return true;
            case 4:
                listarPagamentos();
                return true;
            case 5:
                cadastrarEtapa();
                return true;
            case 6:
                listarEtapas();
                return true;
            case 7:
                cadastrarTipoArte();
                return true;
            case 8:
                listarTiposArte();
                return true;
            case 9:
                cadastrarTag();
                return true;
            case 10:
                listarTags();
                return true;
            case 11:
                vincularTagTipoArte();
                return true;
            case 12:
                listarVinculos();
                return true;
            case 13:
                listarClientes();
                return true;
            case 14:
                cadastrarArtista();
                return true;
            case 15:
                listarArtistas();
                return true;
            case 16:
                exibirRelatorioEncomendas();
                return true;
            case 17:
                authBO.logout();
                return true;
            case 0:
                authBO.logout();
                System.out.println("Encerrando o sistema...");
                return false;
            default:
                System.out.println("Opcao invalida.");
                return true;
        }
    }

    private static void cadastrarCliente() {
        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail do cliente: ");
        String email = scanner.nextLine();

        ClienteDTO dto = new ClienteDTO(nome, email);
        if (clienteBO.cadastrar(dto)) {
            System.out.println("Cliente cadastrado com sucesso.");
        }
    }

    private static void listarClientes() {
        List<ClienteDTO> lista = clienteBO.listarClientes();
        System.out.println("\n--- CLIENTES ---");
        for (ClienteDTO c : lista) {
            System.out.println("ID: " + c.getId() + " | Nome: " + c.getNome() + " | E-mail: " + c.getEmail());
        }
    }

    private static void cadastrarArtista() {
        System.out.print("Nome do artista: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail do artista: ");
        String email = scanner.nextLine();
        System.out.print("Senha do artista: ");
        String senha = scanner.nextLine();
        System.out.print("Slots maximos: ");
        int slots = lerInteiro();

        ArtistaDTO dto = new ArtistaDTO(nome, email, senha);
        dto.setSlotsMaximos(slots);

        if (artistaBO.cadastrar(dto)) {
            System.out.println("Artista cadastrado com sucesso.");
        }
    }

    private static void listarArtistas() {
        List<ArtistaDTO> lista = artistaBO.listarArtistas();
        System.out.println("\n--- ARTISTAS ---");
        for (ArtistaDTO a : lista) {
            System.out.println("ID: " + a.getId()
                    + " | Nome: " + a.getNome()
                    + " | E-mail: " + a.getEmail()
                    + " | Slots: " + a.getSlotsMaximos());
        }
    }
    
    private static void exibirRelatorioEncomendas() {
        List<RelatorioEncomendaDTO> dados = relatorioBO.gerarResumoEncomendas();

        System.out.println("\n================ RELATORIO: RESUMO DE ENCOMENDAS ================");
        if (dados.isEmpty()) {
            System.out.println("Nenhuma encomenda encontrada para o perfil atual.");
            System.out.println("=================================================================");
            return;
        }

        double valorAcumulado = 0.0;

        for (RelatorioEncomendaDTO item : dados) {
            valorAcumulado += item.getValorTotal();
            System.out.printf("ID: %d | Cliente: %s | Artista: %s | Arte: %s | Prazo: %s | Status: %s | Valor: R$ %.2f%n",
                    item.getEncomendaId(),
                    item.getNomeCliente(),
                    item.getNomeArtista(),
                    item.getNomeTipoArte(),
                    item.getPrazoEntrega(),
                    item.getStatus(),
                    item.getValorTotal());
        }

        System.out.println("-----------------------------------------------------------------");
        System.out.printf("Total de encomendas: %d | Valor total consolidado: R$ %.2f%n",
                dados.size(),
                valorAcumulado);
        System.out.println("=================================================================");
    }

    private static void cadastrarTag() {
        System.out.print("Nome da tag: ");
        String nome = scanner.nextLine();

        TagEstiloDTO dto = new TagEstiloDTO(nome);
        if (tagEstiloBO.cadastrar(dto)) {
            System.out.println("Tag cadastrada com sucesso.");
        }
    }

    private static void listarTags() {
        List<TagEstiloDTO> lista = tagEstiloBO.listarTags();
        System.out.println("\n--- TAGS DE ESTILO ---");
        for (TagEstiloDTO t : lista) {
            System.out.println("ID: " + t.getId() + " | Nome: " + t.getNome());
        }
    }

    private static void cadastrarTipoArte() {
        int artistaId = 0;
        if (SessaoUsuario.getPerfilAtual() == Perfil.ADMIN) {
            System.out.print("ID do artista: ");
            artistaId = lerInteiro();
        }

        System.out.print("Nome do tipo de arte: ");
        String nome = scanner.nextLine();
        System.out.print("Categoria principal: ");
        String categoria = scanner.nextLine();
        System.out.print("Descricao: ");
        String descricao = scanner.nextLine();
        System.out.print("Preco base: ");
        double precoBase = lerDouble();
        System.out.print("Prazo estimado (dias): ");
        int prazoDias = lerInteiro();

        TipoArteDTO dto = new TipoArteDTO(artistaId, nome, categoria, descricao, precoBase, prazoDias);
        if (tipoArteBO.cadastrar(dto)) {
            System.out.println("Tipo de arte cadastrado com sucesso.");
        }
    }

    private static void listarTiposArte() {
        List<TipoArteDTO> lista = tipoArteBO.listarTiposArte();
        System.out.println("\n--- TIPOS DE ARTE ---");
        for (TipoArteDTO t : lista) {
            System.out.println("ID: " + t.getId()
                    + " | Artista ID: " + t.getArtistaId()
                    + " | Nome: " + t.getNome()
                    + " | Categoria: " + t.getCategoriaPrincipal()
                    + " | Preco: R$ " + t.getPrecoBase()
                    + " | Prazo: " + t.getPrazoEstimadoDias() + " dias");
        }
    }

    private static void vincularTagTipoArte() {
        System.out.print("ID do tipo de arte: ");
        int tipoArteId = lerInteiro();
        System.out.print("ID da tag: ");
        int tagId = lerInteiro();

        TipoArteTagDTO dto = new TipoArteTagDTO(tipoArteId, tagId);
        if (tipoArteTagBO.vincular(dto)) {
            System.out.println("Tag vinculada com sucesso.");
        }
    }

    private static void listarVinculos() {
        List<TipoArteTagDTO> lista = tipoArteTagBO.listarTodos();
        System.out.println("\n--- VINCULOS TIPO DE ARTE / TAG ---");
        for (TipoArteTagDTO v : lista) {
            System.out.println("Tipo de Arte ID: " + v.getTipoArteId() + " | Tag ID: " + v.getTagId());
        }
    }

    private static void cadastrarEncomenda() {
        int clienteId = 0;
        if (SessaoUsuario.getPerfilAtual() != Perfil.CLIENTE) {
            System.out.print("ID do cliente: ");
            clienteId = lerInteiro();
        }

        System.out.print("ID do artista: ");
        int artistaId = lerInteiro();
        System.out.print("ID do tipo de arte: ");
        int tipoArteId = lerInteiro();
        System.out.print("Descricao da encomenda: ");
        String descricao = scanner.nextLine();
        System.out.print("Valor total: ");
        double valorTotal = lerDouble();
        LocalDate prazoEntrega = lerData("Prazo de entrega (AAAA-MM-DD): ");
        System.out.print("Status inicial (ou Enter para 'Pendente'): ");
        String status = scanner.nextLine();

        EncomendaDTO dto = new EncomendaDTO(clienteId, artistaId, tipoArteId, descricao, valorTotal, prazoEntrega);
        if (!status.trim().isEmpty()) {
            dto.setStatus(status.trim());
        }

        if (encomendaBO.cadastrar(dto)) {
            System.out.println("Encomenda cadastrada com sucesso.");
        }
    }

    private static void listarEncomendas() {
        List<EncomendaDTO> lista = encomendaBO.listarEncomendas();
        System.out.println("\n--- ENCOMENDAS ---");
        for (EncomendaDTO e : lista) {
            System.out.println("ID: " + e.getId()
                    + " | Cliente ID: " + e.getClienteId()
                    + " | Artista ID: " + e.getArtistaId()
                    + " | Tipo Arte ID: " + e.getTipoArteId()
                    + " | Valor: R$ " + e.getValorTotal()
                    + " | Prazo: " + e.getDataEntregaPrevista()
                    + " | Status: " + e.getStatus()
                    + " | Descricao: " + e.getDescricaoPersonalizada());
        }
    }

    private static void cadastrarPagamento() {
        System.out.print("ID da encomenda: ");
        int encomendaId = lerInteiro();
        System.out.print("Valor do pagamento: ");
        double valor = lerDouble();
        System.out.print("Tipo (ex.: Sinal, Restante, Integral): ");
        String tipo = scanner.nextLine();
        System.out.print("Forma de pagamento (ex.: Pix, Cartao, Transferencia): ");
        String forma = scanner.nextLine();
        System.out.print("Status (ou Enter para 'Pendente'): ");
        String status = scanner.nextLine();

        PagamentoDTO dto = new PagamentoDTO(encomendaId, valor, tipo, forma, status, LocalDateTime.now());
        if (pagamentoBO.cadastrar(dto)) {
            System.out.println("Pagamento registrado com sucesso.");
        }
    }

    private static void listarPagamentos() {
        List<PagamentoDTO> lista = pagamentoBO.listarPagamentos();
        System.out.println("\n--- PAGAMENTOS ---");
        for (PagamentoDTO p : lista) {
            System.out.println("ID: " + p.getId()
                    + " | Encomenda ID: " + p.getEncomendaId()
                    + " | Valor: R$ " + p.getValor()
                    + " | Tipo: " + p.getTipo()
                    + " | Forma: " + p.getFormaPagamento()
                    + " | Status: " + p.getStatus()
                    + " | Data: " + p.getDataPagamento());
        }
    }

    private static void cadastrarEtapa() {
        System.out.print("ID da encomenda: ");
        int encomendaId = lerInteiro();
        System.out.print("Nome da etapa: ");
        String nomeEtapa = scanner.nextLine();
        System.out.print("Status da etapa (ex.: Pendente, Em andamento, Concluido): ");
        String statusEtapa = scanner.nextLine();

        EtapaProducaoDTO dto = new EtapaProducaoDTO(encomendaId, nomeEtapa, statusEtapa, LocalDateTime.now());
        if (etapaBO.cadastrar(dto)) {
            System.out.println("Etapa de producao registrada com sucesso.");
        }
    }

    private static void listarEtapas() {
        List<EtapaProducaoDTO> lista = etapaBO.listarEtapas();
        System.out.println("\n--- ETAPAS DE PRODUCAO ---");
        for (EtapaProducaoDTO ep : lista) {
            System.out.println("ID: " + ep.getId()
                    + " | Encomenda ID: " + ep.getEncomendaId()
                    + " | Etapa: " + ep.getNomeEtapa()
                    + " | Status: " + ep.getStatusEtapa()
                    + " | Atualizacao: " + ep.getDataAtualizacao());
        }
    }

    private static int lerInteiro() {
        while (true) {
            String linha = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.print("Digite um numero inteiro valido: ");
            }
        }
    }

    private static double lerDouble() {
        while (true) {
            String linha = scanner.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(linha);
            } catch (NumberFormatException e) {
                System.out.print("Digite um valor numerico valido: ");
            }
        }
    }

    private static LocalDate lerData(String prompt) {
        while (true) {
            System.out.print(prompt);
            String linha = scanner.nextLine().trim();
            try {
                return LocalDate.parse(linha);
            } catch (DateTimeParseException e) {
                System.out.println("Formato invalido. Use AAAA-MM-DD (ex.: 2026-12-20).");
            }
        }
    }
}
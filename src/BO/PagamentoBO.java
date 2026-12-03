package BO;

import DAO.EncomendaDAO;
import DAO.PagamentoDAO;
import DTO.EncomendaDTO;
import DTO.PagamentoDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PagamentoBO {

    private PagamentoDAO pagamentoDAO = new PagamentoDAO();
    private EncomendaDAO encomendaDAO = new EncomendaDAO();

    public boolean cadastrar(PagamentoDTO pagamento) {
    	
        //Exige usuário autenticado (ADMIN, ARTISTA ou CLIENTE)
        if (!Autorizacao.temPerfil(Perfil.ADMIN, Perfil.ARTISTA, Perfil.CLIENTE)) {
            return false;
        }

        if (pagamento == null) {
            System.out.println("Dados do pagamento inválidos.");
            return false;
        }

        if (pagamento.getEncomendaId() <= 0) {
            System.out.println("Encomenda do pagamento obrigatória.");
            return false;
        }

        //Se for CLIENTE, garante que a encomenda pertence a ele
        if (SessaoUsuario.getPerfilAtual() == Perfil.CLIENTE) {
            if (!encomendaPertenceAoUsuario(pagamento.getEncomendaId(), Perfil.CLIENTE, SessaoUsuario.getUsuarioId())) {
                System.out.println("Acesso negado: você só pode registrar pagamentos das suas próprias encomendas.");
                return false;
            }
        }

        //Validações de negócio
        if (pagamento.getValor() <= 0) {
            System.out.println("Valor do pagamento deve ser maior que zero.");
            return false;
        }

        if (pagamento.getTipo() == null || pagamento.getTipo().trim().isEmpty()) {
            System.out.println("Tipo do pagamento obrigatório (ex.: Sinal, Restante, Integral).");
            return false;
        }

        if (pagamento.getFormaPagamento() == null || pagamento.getFormaPagamento().trim().isEmpty()) {
            System.out.println("Forma de pagamento obrigatória (ex.: Pix, Cartao, Transferencia).");
            return false;
        }

        if (pagamento.getStatus() == null || pagamento.getStatus().trim().isEmpty()) {
            pagamento.setStatus("Pendente");
        } else {
            pagamento.setStatus(pagamento.getStatus().trim());
        }

        if (pagamento.getDataPagamento() == null) {
            pagamento.setDataPagamento(LocalDateTime.now());
        }

        pagamento.setTipo(pagamento.getTipo().trim());
        pagamento.setFormaPagamento(pagamento.getFormaPagamento().trim());

        return pagamentoDAO.salvar(pagamento);
    }

    public List<PagamentoDTO> listarPagamentos() {
        List<PagamentoDTO> resultado = new ArrayList<>();

        if (!Autorizacao.exigirLogin()) {
            return resultado;
        }

        List<PagamentoDTO> todos = pagamentoDAO.listar();
        Perfil perfil = SessaoUsuario.getPerfilAtual();
        int usuarioId = SessaoUsuario.getUsuarioId();

        if (perfil == Perfil.ADMIN) {
            return todos;
        }

        //Coleta os IDs das encomendas vinculadas ao ARTISTA ou CLIENTE logado
        Set<Integer> encomendasPermitidas = new HashSet<>();
        for (EncomendaDTO e : encomendaDAO.listar()) {
            if (perfil == Perfil.ARTISTA && e.getArtistaId() == usuarioId) {
                encomendasPermitidas.add(e.getId());
            } else if (perfil == Perfil.CLIENTE && e.getClienteId() == usuarioId) {
                encomendasPermitidas.add(e.getId());
            }
        }

        for (PagamentoDTO p : todos) {
            if (encomendasPermitidas.contains(p.getEncomendaId())) {
                resultado.add(p);
            }
        }

        return resultado;
    }

    private boolean encomendaPertenceAoUsuario(int encomendaId, Perfil perfil, int usuarioId) {
        for (EncomendaDTO e : encomendaDAO.listar()) {
            if (e.getId() == encomendaId) {
                if (perfil == Perfil.CLIENTE && e.getClienteId() == usuarioId) {
                    return true;
                }
                if (perfil == Perfil.ARTISTA && e.getArtistaId() == usuarioId) {
                    return true;
                }
            }
        }
        return false;
    }
}
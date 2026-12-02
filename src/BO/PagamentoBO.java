package BO;

import DAO.PagamentoDAO;
import DTO.PagamentoDTO;
import java.time.LocalDateTime;
import java.util.List;

public class PagamentoBO {

    private PagamentoDAO pagamentoDAO = new PagamentoDAO();

    public boolean cadastrar(PagamentoDTO pagamento) {
        if (pagamento == null) {
            System.out.println("Dados do pagamento inválidos.");
            return false;
        }

        if (pagamento.getEncomendaId() <= 0) {
            System.out.println("Encomenda do pagamento obrigatória.");
            return false;
        }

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
        return pagamentoDAO.listar();
    }
}
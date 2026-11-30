package BO;

import DAO.EncomendaDAO;
import DTO.EncomendaDTO;
import java.math.BigDecimal;
import java.util.List;

public class EncomendaBO {

    private EncomendaDAO encomendaDAO = new EncomendaDAO();

    public boolean cadastrar(EncomendaDTO encomenda) {
        if (encomenda == null) {
            System.out.println("Dados da encomenda inválidos.");
            return false;
        }

        if (encomenda.getClienteId() <= 0) {
            System.out.println("Cliente da encomenda obrigatório.");
            return false;
        }

        if (encomenda.getArtistaId() <= 0) {
            System.out.println("Artista da encomenda obrigatório.");
            return false;
        }

        if (encomenda.getTipoArteId() <= 0) {
            System.out.println("Tipo de arte da encomenda obrigatório.");
            return false;
        }

        if (encomenda.getValorTotal() == null || encomenda.getValorTotal().compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Valor total da encomenda deve ser maior que zero.");
            return false;
        }

        return encomendaDAO.salvar(encomenda);
    }

    public List<EncomendaDTO> listarEncomendas() {
        return encomendaDAO.listar();
    }
}
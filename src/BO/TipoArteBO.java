package BO;

import DAO.TipoArteDAO;
import DTO.EncomendaDTO;
import DTO.TipoArteDTO;
import java.math.BigDecimal;
import java.util.List;

public class TipoArteBO {

    private TipoArteDAO tipoArteDAO = new TipoArteDAO();

    public boolean cadastrar(TipoArteDTO tipoArte) {
        if (tipoArte == null) {
            System.out.println("Dados do tipo de arte inválidos.");
            return false;
        }

        if (tipoArte.getArtistaId() <= 0) {
            System.out.println("Artista do tipo de arte obrigatório.");
            return false;
        }

        if (tipoArte.getNome() == null || tipoArte.getNome().trim().isEmpty()) {
            System.out.println("Nome do tipo de arte obrigatório.");
            return false;
        }

        if (tipoArte.getCategoriaPrincipal() == null || tipoArte.getCategoriaPrincipal().trim().isEmpty()) {
            System.out.println("Categoria principal obrigatória.");
            return false;
        }

        if (tipoArte.getPrecoBase() <= 0) {
            System.out.println("Preço base deve ser maior que zero.");
            return false;
        }
        if (tipoArte.getPrazoEstimadoDias() <= 0) {
            System.out.println("Prazo estimado em dias deve ser maior que zero.");
            return false;
        }

        tipoArte.setNome(tipoArte.getNome().trim());
        tipoArte.setCategoriaPrincipal(tipoArte.getCategoriaPrincipal().trim());
        return tipoArteDAO.salvar(tipoArte);
    }

    public List<TipoArteDTO> listarTiposArte() {
        return tipoArteDAO.listar();
    }
}
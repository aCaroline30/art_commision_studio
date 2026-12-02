package BO;

import DAO.EtapaProducaoDAO;
import DTO.EtapaProducaoDTO;
import java.time.LocalDateTime;
import java.util.List;

public class EtapaProducaoBO {

    private EtapaProducaoDAO etapaProducaoDAO = new EtapaProducaoDAO();

    public boolean cadastrar(EtapaProducaoDTO etapa) {
        if (etapa == null) {
            System.out.println("Dados da etapa de produção inválidos.");
            return false;
        }

        if (etapa.getEncomendaId() <= 0) {
            System.out.println("Encomenda da etapa obrigatória.");
            return false;
        }

        if (etapa.getNomeEtapa() == null || etapa.getNomeEtapa().trim().isEmpty()) {
            System.out.println("Nome da etapa obrigatório.");
            return false;
        }

        if (etapa.getNomeEtapa().trim().length() > 50) {
            System.out.println("Nome da etapa deve ter no máximo 50 caracteres.");
            return false;
        }

        if (etapa.getStatusEtapa() == null || etapa.getStatusEtapa().trim().isEmpty()) {
            etapa.setStatusEtapa("Pendente");
        } else {
            etapa.setStatusEtapa(etapa.getStatusEtapa().trim());
        }

        if (etapa.getDataAtualizacao() == null) {
            etapa.setDataAtualizacao(LocalDateTime.now());
        }

        etapa.setNomeEtapa(etapa.getNomeEtapa().trim());
        return etapaProducaoDAO.salvar(etapa);
    }

    public List<EtapaProducaoDTO> listarEtapas() {
        return etapaProducaoDAO.listar();
    }
}
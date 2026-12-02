package BO;

import DAO.TipoArteTagDAO;
import DTO.TipoArteTagDTO;
import java.util.List;

public class TipoArteTagBO {

    private TipoArteTagDAO tipoArteTagDAO = new TipoArteTagDAO();

    public boolean vincular(TipoArteTagDTO vinculo) {
        if (vinculo == null) {
            System.out.println("Dados do vínculo inválidos.");
            return false;
        }

        if (vinculo.getTipoArteId() <= 0) {
            System.out.println("ID do tipo de arte obrigatório.");
            return false;
        }

        if (vinculo.getTagId() <= 0) {
            System.out.println("ID da tag de estilo obrigatório.");
            return false;
        }

        return tipoArteTagDAO.salvar(vinculo);
    }

    public List<TipoArteTagDTO> listarTodos() {
        return tipoArteTagDAO.listar();
    }

    public List<TipoArteTagDTO> listarPorTipoArte(int tipoArteId) {
        return tipoArteTagDAO.listarPorTipoArte(tipoArteId);
    }

    public boolean desvincular(int tipoArteId, int tagId) {
        if (tipoArteId <= 0 || tagId <= 0) {
            System.out.println("IDs inválidos para desvincular.");
            return false;
        }
        return tipoArteTagDAO.remover(tipoArteId, tagId);
    }
}
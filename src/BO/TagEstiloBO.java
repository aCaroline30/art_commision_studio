package BO;

import DAO.TagEstiloDAO;
import DTO.TagEstiloDTO;
import java.util.List;

public class TagEstiloBO {

    private TagEstiloDAO tagEstiloDAO = new TagEstiloDAO();

    public boolean cadastrar(TagEstiloDTO tagEstilo) {
        if (tagEstilo == null) {
            System.out.println("Dados da tag de estilo inválidos.");
            return false;
        }

        if (tagEstilo.getNome() == null || tagEstilo.getNome().trim().isEmpty()) {
            System.out.println("Nome da tag de estilo obrigatório.");
            return false;
        }

        if (tagEstilo.getNome().trim().length() > 50) {
            System.out.println("Nome da tag de estilo deve ter no máximo 50 caracteres.");
            return false;
        }

        tagEstilo.setNome(tagEstilo.getNome().trim());
        return tagEstiloDAO.salvar(tagEstilo);
    }

    public List<TagEstiloDTO> listarTags() {
        return tagEstiloDAO.listar();
    }
}
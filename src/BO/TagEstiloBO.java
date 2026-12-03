package BO;

import DAO.TagEstiloDAO;
import DTO.TagEstiloDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario.Perfil;
import java.util.ArrayList;
import java.util.List;

public class TagEstiloBO {

    private TagEstiloDAO tagEstiloDAO = new TagEstiloDAO();

    public boolean cadastrar(TagEstiloDTO tag) {
    	
        //Apenas ADMIN ou ARTISTA podem criar tags de estilo
        if (!Autorizacao.temPerfil(Perfil.ADMIN, Perfil.ARTISTA)) {
            return false;
        }

        if (tag == null || tag.getNome() == null || tag.getNome().trim().isEmpty()) {
            System.out.println("Nome da tag de estilo obrigatório.");
            return false;
        }

        tag.setNome(tag.getNome().trim());
        return tagEstiloDAO.salvar(tag);
    }

    public List<TagEstiloDTO> listarTags() {
        if (!Autorizacao.exigirLogin()) {
            return new ArrayList<>();
        }
        return tagEstiloDAO.listar();
    }
}
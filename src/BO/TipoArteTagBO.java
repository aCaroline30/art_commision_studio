package BO;

import DAO.TipoArteDAO;
import DAO.TipoArteTagDAO;
import DTO.TipoArteDTO;
import DTO.TipoArteTagDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;
import java.util.ArrayList;
import java.util.List;

public class TipoArteTagBO {

    private TipoArteTagDAO tipoArteTagDAO = new TipoArteTagDAO();
    private TipoArteDAO tipoArteDAO = new TipoArteDAO();

    public boolean vincular(TipoArteTagDTO vinculo) {
        // Apenas ADMIN ou ARTISTA podem vincular tags a tipos de arte
        if (!Autorizacao.temPerfil(Perfil.ADMIN, Perfil.ARTISTA)) {
            return false;
        }

        if (vinculo == null || vinculo.getTipoArteId() <= 0 || vinculo.getTagId() <= 0) {
            System.out.println("IDs de tipo de arte e tag são obrigatórios.");
            return false;
        }

        // Se for ARTISTA, garante que o tipo de arte pertence a ele
        if (SessaoUsuario.getPerfilAtual() == Perfil.ARTISTA) {
            if (!tipoArtePertenceAoArtista(vinculo.getTipoArteId(), SessaoUsuario.getUsuarioId())) {
                System.out.println("Acesso negado: você só pode vincular tags aos seus próprios tipos de arte.");
                return false;
            }
        }

        return tipoArteTagDAO.salvar(vinculo);
    }

    public List<TipoArteTagDTO> listarTodos() {
        if (!Autorizacao.exigirLogin()) {
            return new ArrayList<>();
        }
        return tipoArteTagDAO.listar();
    }

    private boolean tipoArtePertenceAoArtista(int tipoArteId, int artistaId) {
        for (TipoArteDTO t : tipoArteDAO.listar()) {
            if (t.getId() == tipoArteId && t.getArtistaId() == artistaId) {
                return true;
            }
        }
        return false;
    }
}
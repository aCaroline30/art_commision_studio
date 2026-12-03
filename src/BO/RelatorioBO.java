package BO;

import DAO.RelatorioDAO;
import DTO.RelatorioEncomendaDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;

import java.util.Collections;
import java.util.List;

public class RelatorioBO {

    private RelatorioDAO relatorioDAO = new RelatorioDAO();

    public List<RelatorioEncomendaDTO> gerarResumoEncomendas() {
        if (!Autorizacao.exigirLogin()) {
            return Collections.emptyList();
        }

        Perfil perfil = SessaoUsuario.getPerfilAtual();
        int usuarioId = SessaoUsuario.getUsuarioId();

        if (perfil == Perfil.ADMIN) {
            return relatorioDAO.listarResumoEncomendas(null, null);
        } else if (perfil == Perfil.ARTISTA) {
            return relatorioDAO.listarResumoEncomendas(null, usuarioId);
        } else if (perfil == Perfil.CLIENTE) {
            return relatorioDAO.listarResumoEncomendas(usuarioId, null);
        }

        return Collections.emptyList();
    }
}
package BO;

import DAO.TipoArteDAO;
import DTO.TipoArteDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;
import java.util.List;

public class TipoArteBO {

    private TipoArteDAO tipoArteDAO = new TipoArteDAO();

    public boolean cadastrar(TipoArteDTO tipoArte) {
    	
        //Apenas ADMIN ou ARTISTA podem cadastrar tipos de arte
        if (!Autorizacao.temPerfil(Perfil.ADMIN, Perfil.ARTISTA)) {
            return false;
        }

        if (tipoArte == null) {
            System.out.println("Dados do tipo de arte inválidos.");
            return false;
        }

        // Se for ARTISTA, força o vínculo ao próprio ID da sessão
        if (SessaoUsuario.getPerfilAtual() == Perfil.ARTISTA) {
            tipoArte.setArtistaId(SessaoUsuario.getUsuarioId());
        } else if (tipoArte.getArtistaId() <= 0) {
            System.out.println("ID do artista obrigatório.");
            return false;
        }

        // Validações de negócio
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
        if (tipoArte.getDescricao() != null) {
            tipoArte.setDescricao(tipoArte.getDescricao().trim());
        }

        return tipoArteDAO.salvar(tipoArte);
    }

    public List<TipoArteDTO> listarTiposArte() {
        return tipoArteDAO.listar();
    }
}
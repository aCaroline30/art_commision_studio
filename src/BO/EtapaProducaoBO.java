package BO;

import DAO.EncomendaDAO;
import DAO.EtapaProducaoDAO;
import DTO.EncomendaDTO;
import DTO.EtapaProducaoDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class EtapaProducaoBO {

    private EtapaProducaoDAO etapaProducaoDAO = new EtapaProducaoDAO();
    private EncomendaDAO encomendaDAO = new EncomendaDAO();

    public boolean cadastrar(EtapaProducaoDTO etapa) {
    	
        //Apenas ADMIN ou ARTISTA podem registrar etapas de produção
        if (!Autorizacao.temPerfil(Perfil.ADMIN, Perfil.ARTISTA)) {
            return false;
        }

        if (etapa == null) {
            System.out.println("Dados da etapa de produção inválidos.");
            return false;
        }

        if (etapa.getEncomendaId() <= 0) {
            System.out.println("Encomenda da etapa obrigatória.");
            return false;
        }

        //Se for ARTISTA, garante que a encomenda está atribuída a ele
        if (SessaoUsuario.getPerfilAtual() == Perfil.ARTISTA) {
            if (!encomendaPertenceAoArtista(etapa.getEncomendaId(), SessaoUsuario.getUsuarioId())) {
                System.out.println("Acesso negado: você só pode registrar etapas das suas próprias encomendas.");
                return false;
            }
        }

        //Validações de negócio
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
        List<EtapaProducaoDTO> resultado = new ArrayList<>();

        if (!Autorizacao.exigirLogin()) {
            return resultado;
        }

        List<EtapaProducaoDTO> todas = etapaProducaoDAO.listar();
        Perfil perfil = SessaoUsuario.getPerfilAtual();
        int usuarioId = SessaoUsuario.getUsuarioId();

        if (perfil == Perfil.ADMIN) {
            return todas;
        }

        //Coleta os IDs das encomendas vinculadas ao ARTISTA ou CLIENTE logado
        Set<Integer> encomendasPermitidas = new HashSet<>();
        for (EncomendaDTO e : encomendaDAO.listar()) {
            if (perfil == Perfil.ARTISTA && e.getArtistaId() == usuarioId) {
                encomendasPermitidas.add(e.getId());
            } else if (perfil == Perfil.CLIENTE && e.getClienteId() == usuarioId) {
                encomendasPermitidas.add(e.getId());
            }
        }

        for (EtapaProducaoDTO ep : todas) {
            if (encomendasPermitidas.contains(ep.getEncomendaId())) {
                resultado.add(ep);
            }
        }

        return resultado;
    }

    private boolean encomendaPertenceAoArtista(int encomendaId, int artistaId) {
        for (EncomendaDTO e : encomendaDAO.listar()) {
            if (e.getId() == encomendaId && e.getArtistaId() == artistaId) {
                return true;
            }
        }
        return false;
    }
}
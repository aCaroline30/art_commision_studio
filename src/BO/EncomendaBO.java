package BO;

import DAO.EncomendaDAO;
import DTO.EncomendaDTO;
import Seguranca.Autorizacao;
import Seguranca.SessaoUsuario;
import Seguranca.SessaoUsuario.Perfil;
import java.util.ArrayList;
import java.util.List;

public class EncomendaBO {

    private EncomendaDAO encomendaDAO = new EncomendaDAO();

    public boolean cadastrar(EncomendaDTO encomenda) {
    	
        //Exige usuário autenticado (ADMIN, ARTISTA ou CLIENTE)
        if (!Autorizacao.temPerfil(Perfil.ADMIN, Perfil.ARTISTA, Perfil.CLIENTE)) {
            return false;
        }

        if (encomenda == null) {
            System.out.println("Dados da encomenda inválidos.");
            return false;
        }

        //Se for CLIENTE, força o próprio ID da sessão
        if (SessaoUsuario.getPerfilAtual() == Perfil.CLIENTE) {
            encomenda.setClienteId(SessaoUsuario.getUsuarioId());
        } else if (encomenda.getClienteId() <= 0) {
            System.out.println("ID do cliente obrigatório.");
            return false;
        }

        //Se for ARTISTA e não informou artistaId, usa o próprio ID da sessão
        if (SessaoUsuario.getPerfilAtual() == Perfil.ARTISTA && encomenda.getArtistaId() <= 0) {
            encomenda.setArtistaId(SessaoUsuario.getUsuarioId());
        }

        if (encomenda.getArtistaId() <= 0) {
            System.out.println("ID do artista obrigatório.");
            return false;
        }

        if (encomenda.getTipoArteId() <= 0) {
            System.out.println("ID do tipo de arte obrigatório.");
            return false;
        }

        if (encomenda.getDescricaoPersonalizada() == null || encomenda.getDescricaoPersonalizada().trim().isEmpty()) {
            System.out.println("Descrição da encomenda obrigatória.");
            return false;
        }

        if (encomenda.getValorTotal() <= 0) {
            System.out.println("Valor total da encomenda deve ser maior que zero.");
            return false;
        }

        if (encomenda.getDataEntregaPrevista() == null) {
            System.out.println("Prazo de entrega obrigatório.");
            return false;
        }

        if (encomenda.getStatus() == null || encomenda.getStatus().trim().isEmpty()) {
            encomenda.setStatus("Pendente");
        } else {
            encomenda.setStatus(encomenda.getStatus().trim());
        }

        encomenda.setDescricaoPersonalizada(encomenda.getDescricaoPersonalizada().trim());
        return encomendaDAO.salvar(encomenda);
    }

    public List<EncomendaDTO> listarEncomendas() {
        List<EncomendaDTO> resultado = new ArrayList<>();

        if (!Autorizacao.exigirLogin()) {
            return resultado;
        }

        List<EncomendaDTO> todas = encomendaDAO.listar();
        Perfil perfil = SessaoUsuario.getPerfilAtual();
        int usuarioId = SessaoUsuario.getUsuarioId();

        if (perfil == Perfil.ADMIN) {
            return todas;
        }

        for (EncomendaDTO e : todas) {
            if (perfil == Perfil.ARTISTA && e.getArtistaId() == usuarioId) {
                resultado.add(e);
            } else if (perfil == Perfil.CLIENTE && e.getClienteId() == usuarioId) {
                resultado.add(e);
            }
        }

        return resultado;
    }
}
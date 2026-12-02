package DTO;

import java.time.LocalDateTime;

public class EtapaProducaoDTO {
    private int id;
    private int encomendaId;
    private String nomeEtapa;
    private String statusEtapa;
    private LocalDateTime dataAtualizacao;

    public EtapaProducaoDTO() {
    }

    public EtapaProducaoDTO(int encomendaId, String nomeEtapa, String statusEtapa,
                            LocalDateTime dataAtualizacao) {
        this.encomendaId = encomendaId;
        this.nomeEtapa = nomeEtapa;
        this.statusEtapa = statusEtapa;
        this.dataAtualizacao = dataAtualizacao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEncomendaId() {
        return encomendaId;
    }

    public void setEncomendaId(int encomendaId) {
        this.encomendaId = encomendaId;
    }

    public String getNomeEtapa() {
        return nomeEtapa;
    }

    public void setNomeEtapa(String nomeEtapa) {
        this.nomeEtapa = nomeEtapa;
    }

    public String getStatusEtapa() {
        return statusEtapa;
    }

    public void setStatusEtapa(String statusEtapa) {
        this.statusEtapa = statusEtapa;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
}
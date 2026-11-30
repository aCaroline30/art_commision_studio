package DTO;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EncomendaDTO {
    private int id;
    private int clienteId;
    private int artistaId;
    private int tipoArteId;
    private String descricaoPersonalizada;
    private BigDecimal valorTotal;
    private String status;
    private Timestamp dataSolicitacao;
    private LocalDate dataEntregaPrevista;
    private LocalDateTime dataConclusao;

    public EncomendaDTO() {
    }

    public EncomendaDTO(int clienteId, int artistaId, int tipoArteId,
                        String descricaoPersonalizada, BigDecimal valorTotal,
                        LocalDate dataEntregaPrevista) {
        this.clienteId = clienteId;
        this.artistaId = artistaId;
        this.tipoArteId = tipoArteId;
        this.descricaoPersonalizada = descricaoPersonalizada;
        this.valorTotal = valorTotal;
        this.dataEntregaPrevista = dataEntregaPrevista;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public int getArtistaId() {
        return artistaId;
    }

    public void setArtistaId(int artistaId) {
        this.artistaId = artistaId;
    }

    public int getTipoArteId() {
        return tipoArteId;
    }

    public void setTipoArteId(int tipoArteId) {
        this.tipoArteId = tipoArteId;
    }

    public String getDescricaoPersonalizada() {
        return descricaoPersonalizada;
    }

    public void setDescricaoPersonalizada(String descricaoPersonalizada) {
        this.descricaoPersonalizada = descricaoPersonalizada;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getDataSolicitacao() {
        return dataSolicitacao;
    }

    public void setDataSolicitacao(Timestamp dataSolicitacao) {
        this.dataSolicitacao = dataSolicitacao;
    }

    public LocalDate getDataEntregaPrevista() {
        return dataEntregaPrevista;
    }

    public void setDataEntregaPrevista(LocalDate dataEntregaPrevista) {
        this.dataEntregaPrevista = dataEntregaPrevista;
    }

    public LocalDateTime getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDateTime dataConclusao) {
        this.dataConclusao = dataConclusao;
    }
}
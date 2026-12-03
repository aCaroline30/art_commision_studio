package DTO;

import java.time.LocalDate;

public class RelatorioEncomendaDTO {

    private int encomendaId;
    private String nomeCliente;
    private String nomeArtista;
    private String nomeTipoArte;
    private LocalDate prazoEntrega;
    private String status;
    private double valorTotal;

    public RelatorioEncomendaDTO() {
    }

    public int getEncomendaId() {
        return encomendaId;
    }

    public void setEncomendaId(int encomendaId) {
        this.encomendaId = encomendaId;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getNomeArtista() {
        return nomeArtista;
    }

    public void setNomeArtista(String nomeArtista) {
        this.nomeArtista = nomeArtista;
    }

    public String getNomeTipoArte() {
        return nomeTipoArte;
    }

    public void setNomeTipoArte(String nomeTipoArte) {
        this.nomeTipoArte = nomeTipoArte;
    }

    public LocalDate getPrazoEntrega() {
        return prazoEntrega;
    }

    public void setPrazoEntrega(LocalDate prazoEntrega) {
        this.prazoEntrega = prazoEntrega;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
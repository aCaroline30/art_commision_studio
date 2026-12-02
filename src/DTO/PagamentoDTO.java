package DTO;

import java.time.LocalDateTime;

public class PagamentoDTO {
    private int id;
    private int encomendaId;
    private double valor;
    private String tipo;
    private String formaPagamento;
    private String status;
    private LocalDateTime dataPagamento;

    public PagamentoDTO() {
    }

    public PagamentoDTO(int encomendaId, double valor, String tipo,
                        String formaPagamento, String status, LocalDateTime dataPagamento) {
        this.encomendaId = encomendaId;
        this.valor = valor;
        this.tipo = tipo;
        this.formaPagamento = formaPagamento;
        this.status = status;
        this.dataPagamento = dataPagamento;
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

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(LocalDateTime dataPagamento) {
        this.dataPagamento = dataPagamento;
    }
}
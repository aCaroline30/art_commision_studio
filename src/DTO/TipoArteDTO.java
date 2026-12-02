package DTO;

public class TipoArteDTO {
    private int id;
    private int artistaId;
    private String nome;
    private String categoriaPrincipal;
    private String descricao;
    private double precoBase;
    private int prazoEstimadoDias;

    public TipoArteDTO() {
    }

    public TipoArteDTO(int artistaId, String nome, String categoriaPrincipal,
                       String descricao, double precoBase, int prazoEstimadoDias) {
        this.artistaId = artistaId;
        this.nome = nome;
        this.categoriaPrincipal = categoriaPrincipal;
        this.descricao = descricao;
        this.precoBase = precoBase;
        this.prazoEstimadoDias = prazoEstimadoDias;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getArtistaId() {
        return artistaId;
    }

    public void setArtistaId(int artistaId) {
        this.artistaId = artistaId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoriaPrincipal() {
        return categoriaPrincipal;
    }

    public void setCategoriaPrincipal(String categoriaPrincipal) {
        this.categoriaPrincipal = categoriaPrincipal;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public void setPrecoBase(double precoBase) {
        this.precoBase = precoBase;
    }

    public int getPrazoEstimadoDias() {
        return prazoEstimadoDias;
    }

    public void setPrazoEstimadoDias(int prazoEstimadoDias) {
        this.prazoEstimadoDias = prazoEstimadoDias;
    }
}
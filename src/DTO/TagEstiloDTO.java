package DTO;

public class TagEstiloDTO {
    private int id;
    private String nome;

    public TagEstiloDTO() {
    }

    public TagEstiloDTO(String nome) {
        this.nome = nome;
    }

    public TagEstiloDTO(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
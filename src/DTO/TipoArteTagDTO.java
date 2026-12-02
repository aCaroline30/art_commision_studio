package DTO;

public class TipoArteTagDTO {
    private int tipoArteId;
    private int tagId;

    public TipoArteTagDTO() {
    }

    public TipoArteTagDTO(int tipoArteId, int tagId) {
        this.tipoArteId = tipoArteId;
        this.tagId = tagId;
    }

    public int getTipoArteId() {
        return tipoArteId;
    }

    public void setTipoArteId(int tipoArteId) {
        this.tipoArteId = tipoArteId;
    }

    public int getTagId() {
        return tagId;
    }

    public void setTagId(int tagId) {
        this.tagId = tagId;
    }
}
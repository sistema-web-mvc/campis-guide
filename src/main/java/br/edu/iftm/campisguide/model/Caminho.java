package br.edu.iftm.campisguide.model;

public class Caminho {
    private Long id;
    private Long origem;
    private Long destino;
    private Integer distancia;

    public Caminho() {}
    public Caminho(Long id, Long origem, Long destino, Integer distancia) {
        this.id = id;
        this.origem = origem;
        this.destino = destino;
        this.distancia = distancia;
    }
    public Long getId() { return id; }
    public Long getOrigem() { return origem; }
    public Long getDestino() { return destino; }
    public Integer getDistancia() { return distancia; }
    public void setId(Long id) { this.id = id; }
    public void setOrigem(Long origem) { this.origem = origem; }
    public void setDestino(Long destino) { this.destino = destino; }
    public void setDistancia(Integer distancia) { this.distancia = distancia; }
}

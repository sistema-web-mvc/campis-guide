package br.edu.iftm.campisguide.model;

public class Local {
    private Long id;
    private String nome;
    private String tipo;
    private Integer andar;
    private Double coordenadaX;
    private Double coordenadaY;

    public Local() {}

    public Local(Long id, String nome, String tipo, Integer andar) {
        this.id = id;
        this.nome = nome;
        this.tipo = tipo;
        this.andar = andar;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Integer getAndar() { return andar; }
    public void setAndar(Integer andar) { this.andar = andar; }
    public Double getCoordenadaX() { return coordenadaX; }
    public void setCoordenadaX(Double coordenadaX) { this.coordenadaX = coordenadaX; }
    public Double getCoordenadaY() { return coordenadaY; }
    public void setCoordenadaY(Double coordenadaY) { this.coordenadaY = coordenadaY; }
}

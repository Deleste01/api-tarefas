package br.edu.api.model;

public class Tarefa {
    private Long id;
    private String descricao;
    private String responsavel;
    private String dataEntrega;

    public Tarefa() {}

    public Tarefa(Long id, String descricao, String responsavel, String dataEntrega) {
        this.id = id;
        this.descricao = descricao;
        this.responsavel = responsavel;
        this.dataEntrega = dataEntrega;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public String getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(String dataEntrega) { this.dataEntrega = dataEntrega; }
}

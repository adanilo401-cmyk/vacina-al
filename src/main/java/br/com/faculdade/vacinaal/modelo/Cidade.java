package br.com.faculdade.vacinaal.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "cidades")
public class Cidade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    @Column(nullable = false, length = 2)
    private String estado = "AL";

    public Cidade() {}

    public Cidade(String nome, String estado) {
        this.nome = nome;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEstado() { return estado; }
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEstado(String estado) { this.estado = estado; }
}

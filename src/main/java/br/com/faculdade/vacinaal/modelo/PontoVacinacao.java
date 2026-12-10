package br.com.faculdade.vacinaal.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "pontos_vacinacao")
public class PontoVacinacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(nullable = false, length = 250)
    private String endereco;

    @Column(length = 30)
    private String telefone;

    @Column(name = "horario_atendimento", length = 150)
    private String horarioAtendimento;

    @Column(length = 500)
    private String vacinas;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cidade_id", nullable = false)
    private Cidade cidade;

    public PontoVacinacao() {}

    public PontoVacinacao(String nome, String endereco, String telefone,
                          String horarioAtendimento, String vacinas, Cidade cidade) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.horarioAtendimento = horarioAtendimento;
        this.vacinas = vacinas;
        this.cidade = cidade;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getTelefone() { return telefone; }
    public String getHorarioAtendimento() { return horarioAtendimento; }
    public String getVacinas() { return vacinas; }
    public Cidade getCidade() { return cidade; }
    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setHorarioAtendimento(String horarioAtendimento) { this.horarioAtendimento = horarioAtendimento; }
    public void setVacinas(String vacinas) { this.vacinas = vacinas; }
    public void setCidade(Cidade cidade) { this.cidade = cidade; }
}

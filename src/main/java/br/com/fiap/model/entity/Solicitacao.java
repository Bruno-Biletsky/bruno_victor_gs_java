package br.com.fiap.model.entity;

import br.com.fiap.model.dto.SolicitacaoDTO;
import jakarta.persistence.*;

@Entity(name = "Solicitacao")
@Table(name = "dddj_solicitacoes")
public class Solicitacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    private String titulo;
    private String descricao;
    private String prazo;
    private String autor;
    private String setor;
    private String responsavel;
    private String status;
    private String prioridade;

    public Solicitacao() {}

    public Solicitacao(SolicitacaoDTO dto) {
        this.titulo = dto.titulo();
        this.descricao = dto.descricao();
        this.prazo = dto.prazo();
        this.autor = dto.autor();
        this.setor = dto.setor();
        this.responsavel = dto.responsavel();
        this.status = dto.status();
        this.prioridade = dto.prioridade();
    }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getPrazo() { return prazo; }
    public void setPrazo(String prazo) { this.prazo = prazo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }
}

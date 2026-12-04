package br.com.mecaniQA.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_servico")
public class Servico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "servico_id")
    private Long idServico;

    @Column(name = "nome_servico", length = 30)
    private String nomeServico;

    @Column(name = "tempo_estimado")
    private Integer tempoEstimado;

    @Column(name = "custo_tabelado", precision = 10, scale = 2)
    private BigDecimal custoTabelado;

    @Column(name = "data_criacao", insertable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "data_ultima_atualizacao", insertable = false, updatable = false)
    private LocalDateTime dataUltimaAtualizacao;

    public Servico() {
    }

    // GET & SET [ idServico ]
    public Long getIdServico() {
        return idServico;
    }
    public void setIdServico(Long idServico) {
        this.idServico = idServico;
    }

    // GET & SET [ nomeServico ]
    public String getNomeServico() {
        return nomeServico;
    }
    public void setNomeServico(String nomeServico) {
        this.nomeServico = nomeServico;
    }

    // GET & SET [ tempoEstimado ]
    public Integer getTempoEstimado() {
        return tempoEstimado;
    }
    public void setTempoEstimado(Integer tempoEstimado) {
        this.tempoEstimado = tempoEstimado;
    }

    // GET & SET [ custoTabelado ]
    public BigDecimal getCustoTabelado() {
        return custoTabelado;
    }
    public void setCustoTabelado(BigDecimal custoTabelado) {
        this.custoTabelado = custoTabelado;
    }

    // GET & SET [ dataCriacao ]
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    //GET & SET [ DataUltimaAtualizacao ]
    public LocalDateTime getDataUltimaAtualizacao() { return dataUltimaAtualizacao;}
    public void setDataUltimaAtualizacao(LocalDateTime dataUltimaAtualizacao) { this.dataUltimaAtualizacao = dataUltimaAtualizacao;}
}

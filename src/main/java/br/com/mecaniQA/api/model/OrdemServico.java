package br.com.mecaniQA.api.model;

import br.com.mecaniQA.api.model.enums.StatusOrdemServico;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// US01
@Entity
@Table(name = "tb_ordem_servico")
public class OrdemServico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ordem_servico")
    private Long ordemServicoId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_ordem_servico", nullable = false)
    private StatusOrdemServico status;

    protected OrdemServico() {
    }

    // Builder
    private OrdemServico(Builder builder) {
        this.ordemServicoId = builder.ordemServicoId;
        this.status = builder.status;
    }

    // Getters e Setters
    public StatusOrdemServico getStatus() {
        return status;
    }
    public void setStatus(StatusOrdemServico status) {
        this.status = status;
    }
    public Long getId() { return ordemServicoId; }
    public void setId(Long id) { this.ordemServicoId = id ;}

    // Método estático
    public static Builder builder() {
        return new Builder();
    }

    // Classe estática do Builder
    public static class Builder { //BUILDER
        // Atributos
        private Long ordemServicoId;
        private StatusOrdemServico status;

        // Métodos setter-like
        public Builder id(Long id) { this.ordemServicoId = id; return this; }
        public Builder status(StatusOrdemServico status) { this.status = status; return this;}

        public OrdemServico build(){
            return new OrdemServico(this);
        }
    }
}

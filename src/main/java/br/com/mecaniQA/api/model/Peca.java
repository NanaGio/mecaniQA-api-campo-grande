package br.com.mecaniQA.api.model;

import br.com.mecaniQA.api.model.enums.CategoriaPeca;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_peca")
public class Peca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "peca_id")
    private Long idPeca;

    @Column(name = "cod_barras", length = 13)
    private String codigoDeBarras;

    @Column(name = "fornecedor", length = 30)
    private String fornecedor;

    @Column(name = "quant_estoque")
    private Integer quantidadeEstoque;

    @Column(name = "preco_custo", precision = 10, scale = 2)
    private BigDecimal precoCusto;

    @Column(name = "preco_venda", precision = 10, scale = 2)
    private BigDecimal precoVenda;

    @Column(name = "data_cadastro", insertable = false, updatable = false)
    private LocalDateTime dataCadastro;

    @Column(name = "tamanho")
    private Float tamanho;

    @Column(name = "cor", length = 15)
    private String cor;

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_peca")
    private CategoriaPeca categoriaPeca;

    @Column(name = "data_ultima_atualizacao", insertable = false, updatable = false)
    private LocalDateTime dataUltimaAtualizacao;

    @OneToMany(mappedBy = "peca")
    private List<PedidoPecas> pedidos = new ArrayList<>();

    @OneToMany(mappedBy = "peca")
    private List<ItemPedido> itensPedido = new ArrayList<>();

    public Peca() {
    }

    // GET & SET [ idPeca ]
    public Long getIdPeca() {
        return idPeca;
    }
    public void setIdPeca(Long idPeca) {
        this.idPeca = idPeca;
    }

    //GET & SET [ codigoDeBarras ]
    public String getCodigoDeBarras() {
        return codigoDeBarras;
    }
    public void setCodigoDeBarras(String codigoDeBarras) {
        this.codigoDeBarras = codigoDeBarras;
    }

    //GET & SET [ fornecedor ]
    public String getFornecedor() {
        return fornecedor;
    }
    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    //GET & SET [ quantidadeEstoque ]
    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    //GET & SET [ precoCusto ]
    public BigDecimal getPrecoCusto() {
        return precoCusto;
    }
    public void setPrecoCusto(BigDecimal precoCusto) {
        this.precoCusto = precoCusto;
    }

    //GET & SET [ precoVenda ]
    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }
    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    //GET & SET [ dataCadastro ]
    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }
    public void setDataCadastro(LocalDateTime dataCadastro) { // <- dataAtualizacaoPeca
        this.dataCadastro = dataCadastro;
    }

    //GET & SET [ tamanho ]
    public Float getTamanho() {
        return tamanho;
    }
    public void setTamanho(Float tamanho) {
        this.tamanho = tamanho;
    }

    //GET & SET [ cor ]
    public String getCor() {
        return cor;
    }
    public void setCor(String cor) {
        this.cor = cor;
    }

    //GET & SET [ categoriaPeca ]
    public CategoriaPeca getCategoriaPeca() {
        return categoriaPeca;
    }
    public void setCategoriaPeca(CategoriaPeca categoriaPeca) {
        this.categoriaPeca = categoriaPeca;
    }

    //GET & SET [ DataUltimaAtualizacao ]
    public LocalDateTime getDataUltimaAtualizacao() { return dataUltimaAtualizacao;}
    public void setDataUltimaAtualizacao(LocalDateTime dataUltimaAtualizacao) {this.dataUltimaAtualizacao = dataUltimaAtualizacao;}

    public List<PedidoPecas> getPedidos() {
        return pedidos;
    }

    public List<ItemPedido> getItensPedido() {
        return itensPedido;
    }

}

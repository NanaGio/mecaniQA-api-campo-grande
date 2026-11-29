package br.com.mecaniQA.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

// Entidade associativa entre Peça e Pedido
@Entity
@Table(name = "tb_item_pedido")
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item_pedido")
    private Long idPedido;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "peca_id", nullable = false)
    private Peca peca;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_pedido_pecas", nullable = false)
    private PedidoPecas pedido;

    @Column(name = "quantidade", nullable = false)
    private int quantidade;

    public ItemPedido() {
    }

    public Long getId() {
        return idPedido;
    }

    public void setId(Long id) {
        this.idPedido = id;
    }

    public Peca getPeca() {
        return peca;
    }

    public void setPeca(Peca peca) {
        if (this.peca == peca) {
            return;
        }
        if (this.peca != null) {
            this.peca.getItensPedido().remove(this);
        }
        this.peca = peca;
        if (peca != null && !peca.getItensPedido().contains(this)) {
            peca.getItensPedido().add(this);
        }
    }

    public PedidoPecas getPedido() {
        return pedido;
    }

    public void setPedido(PedidoPecas pedido) {
        this.pedido = pedido;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}

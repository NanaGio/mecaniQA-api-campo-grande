package br.com.mecaniQA.api.model;

import br.com.mecaniQA.api.model.enums.StatusPedidoPecas;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_pedido_pecas")
public class PedidoPecas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido_pecas")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "status_pedido_pecas", nullable = false)
    private StatusPedidoPecas status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "peca_id")
    private Peca peca;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> itens = new ArrayList<>();

    public PedidoPecas() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatusPedidoPecas getStatus() {
        return status;
    }

    public void setStatus(StatusPedidoPecas status) {
        this.status = status;
    }

    public Peca getPeca() {
        return peca;
    }

    public void setPeca(Peca peca) {
        if (this.peca == peca) {
            return;
        }
        if (this.peca != null) {
            this.peca.getPedidos().remove(this);
        }
        this.peca = peca;
        if (peca != null && !peca.getPedidos().contains(this)) {
            peca.getPedidos().add(this);
        }
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        List<ItemPedido> novosItens = itens == null ? new ArrayList<>() : new ArrayList<>(itens);
        for (ItemPedido item : this.itens) {
            item.setPedido(null);
        }
        this.itens.clear();
        for (ItemPedido item : novosItens) {
            addItem(item);
        }
    }

    public void addItem(ItemPedido item) {
        if (item == null) {
            return;
        }
        if (item.getPedido() != null && item.getPedido() != this) {
            item.getPedido().removeItem(item);
        }
        itens.add(item);
        item.setPedido(this);
    }

    public void removeItem(ItemPedido item) {
        if (itens.remove(item)) {
            item.setPedido(null);
        }
    }
}

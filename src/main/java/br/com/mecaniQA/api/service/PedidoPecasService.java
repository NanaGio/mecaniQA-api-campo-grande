package br.com.mecaniQA.api.service;

import br.com.mecaniQA.api.model.ItemPedido;
import br.com.mecaniQA.api.model.PedidoPecas;
import br.com.mecaniQA.api.exception.DadosInvalidosException;
import br.com.mecaniQA.api.exception.RecursoNaoEncontradoException;
import br.com.mecaniQA.api.model.enums.StatusPedidoPecas;
import br.com.mecaniQA.api.repository.PedidoPecaRepository;
import br.com.mecaniQA.api.repository.PecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoPecasService {
    private final PedidoPecaRepository repository;
    private final PecaRepository pecaRepository;

    public PedidoPecasService(PedidoPecaRepository repository, PecaRepository pecaRepository) {
        this.repository = repository;
        this.pecaRepository = pecaRepository;
    }


    // GET ALL
    public List<PedidoPecas> getAllPedidoPecas() {
        List<PedidoPecas> lista = repository.findAll();

        if(lista.isEmpty()) {
            System.out.println("A lista está vazia.");
        }
        return lista;
    }

    // GET BY ID
    public PedidoPecas getPedidoPecasById(Long id) {
        validarId(id);
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado: " + id));
    }

    // US03 Criar um Pedido [POST /api/pedidos].
    @Transactional
    public PedidoPecas adicionarPedido(PedidoPecas pedidoPecas) {
        if (pedidoPecas == null) {
            throw new DadosInvalidosException("Os dados do pedido são obrigatórios.");
        }
        if (pedidoPecas.getStatus() == null) {
            pedidoPecas.setStatus(StatusPedidoPecas.ORCANDO);
        }
        if (pedidoPecas.getItens() != null) {
            for (ItemPedido item : pedidoPecas.getItens()) {
                validarItem(item);
                item.setPeca(pecaRepository.findById(item.getPeca().getIdPeca())
                        .orElseThrow(() -> new RecursoNaoEncontradoException(
                                "Peça não encontrada: " + item.getPeca().getIdPeca())));
            }
        }
        return repository.save(pedidoPecas);
    }

    // US04 - Adicionar peças a um pedido existente. [POST /api/pedidos/{idPedido}/item]
    @Transactional
    public PedidoPecas addItemAoPedido(Long idPedido, ItemPedido itemPedido) {
        validarId(idPedido);
        validarItem(itemPedido);

        PedidoPecas pedido = repository.findById(idPedido)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado: " + idPedido));
        itemPedido.setPeca(pecaRepository.findById(itemPedido.getPeca().getIdPeca())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Peça não encontrada: " + itemPedido.getPeca().getIdPeca())));
        pedido.addItem(itemPedido);
        return repository.save(pedido);
    }

    // US05 - Modificar o status do Pedido. [PUT /api/pedidos/{idPedido}/status]
    @Transactional
    public PedidoPecas modificarStatus(Long idPedido, StatusPedidoPecas novoStatus) {
        validarId(idPedido);
        if (novoStatus == null) {
            throw new DadosInvalidosException("O novo status do pedido é obrigatório.");
        }
        PedidoPecas pedido = repository.findById(idPedido)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado: " + idPedido));
        pedido.setStatus(novoStatus);
        return repository.save(pedido);
    }

    @Transactional
    public boolean deletarPedido(Long idPedido){
        validarId(idPedido);
        if (!repository.existsById(idPedido)){
            throw new RecursoNaoEncontradoException("Pedido não encontrado: " + idPedido);
        }
        repository.deleteById(idPedido);
        return true;
    }

    // -- VALIDAÇÕES CUSTOMIZADAS --

    private void validarId(Long id) {
        if (id == null || id <= 0) {
            throw new DadosInvalidosException("O ID do pedido deve ser maior que zero.");
        }
    }

    private void validarItem(ItemPedido item) {
        if (item == null) {
            throw new DadosInvalidosException("Os dados do item são obrigatórios.");
        }
        if (item.getQuantidade() <= 0) {
            throw new DadosInvalidosException("A quantidade da peça deve ser maior que zero.");
        }
        if (item.getPeca() == null || item.getPeca().getIdPeca() == null) {
            throw new DadosInvalidosException("O item deve informar a peça (idPeca).");
        }
    }

}

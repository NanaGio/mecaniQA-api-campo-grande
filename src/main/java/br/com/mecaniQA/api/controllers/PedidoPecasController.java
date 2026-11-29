package br.com.mecaniQA.api.controllers;

import br.com.mecaniQA.api.DTO.ItemPedidoDTO;
import br.com.mecaniQA.api.DTO.PedidoPecasDTO;
import br.com.mecaniQA.api.mappers.ItemPedidoMapper;
import br.com.mecaniQA.api.mappers.PedidoPecasMapper;
import br.com.mecaniQA.api.model.ItemPedido;
import br.com.mecaniQA.api.model.PedidoPecas;
import br.com.mecaniQA.api.model.enums.StatusPedidoPecas;
import br.com.mecaniQA.api.service.PedidoPecasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoPecasController {
    private final PedidoPecasService pedidoPecasService;
    private final PedidoPecasMapper pedidoPecasMapper;
    private final ItemPedidoMapper itemPedidoMapper;

    // Declarando Controller
    public PedidoPecasController(PedidoPecasService pedidoPecasService,
                                 PedidoPecasMapper pedidoPecasMapper,
                                 ItemPedidoMapper itemPedidoMapper) {
        this.pedidoPecasService = pedidoPecasService;
        this.pedidoPecasMapper = pedidoPecasMapper;
        this.itemPedidoMapper = itemPedidoMapper;
    }

    // GET ALL
    @GetMapping("/pedidos")
    public ResponseEntity<List<PedidoPecasDTO>> getAllPedidos(){
        List<PedidoPecas> lista = pedidoPecasService.getAllPedidoPecas();
        List<PedidoPecasDTO> dtoList = new ArrayList<>();
        for (PedidoPecas p : lista) {
            dtoList.add(pedidoPecasMapper.toDTO(p));
        }
        return ResponseEntity.ok(dtoList);
    }

    // GET BY ID
    @GetMapping("/{idPedido}")
    public ResponseEntity<PedidoPecasDTO> getPedidoById(@PathVariable("idPedido") Long idPedido) {
        PedidoPecas pedido = pedidoPecasService.getPedidoPecasById(idPedido);
        return ResponseEntity.ok(pedidoPecasMapper.toDTO(pedido));
    }

    // [POST] US03 - Criar um novo Pedido de Peças
    @PostMapping("/salvarPedido")
    public ResponseEntity<PedidoPecasDTO> criarPedido(@RequestBody PedidoPecasDTO dto) {
        // Converte DTO para Model
        PedidoPecas novoPedido = pedidoPecasMapper.toEntity(dto);
        // Chama a regra de negócio do Service
        PedidoPecas pedidoSalvo = pedidoPecasService.adicionarPedido(novoPedido);
        // Retorna 201 Created com o DTO do pedido criado
        return ResponseEntity.status(201).body(pedidoPecasMapper.toDTO(pedidoSalvo));
    }

    // [POST] US04 - Adicionar peças e quantidades a um pedido existente
    @PostMapping("/{idPedido}/item")
    public ResponseEntity<PedidoPecasDTO> adicionarItemAoPedido(
            @PathVariable("idPedido") Long idPedido,
            @RequestBody ItemPedidoDTO itemDto) {

        // 1. Converte o DTO do item para o Model
        ItemPedido item = itemPedidoMapper.toEntity(itemDto);

        // 2. Chama o Service para anexar o item ao pedido
        PedidoPecas pedidoAtualizado = pedidoPecasService.addItemAoPedido(idPedido, item);

        // 4. Retorna 200 OK com o Pedido completo e a lista de itens atualizada
        return ResponseEntity.ok(pedidoPecasMapper.toDTO(pedidoAtualizado));
    }

    // [PUT] US05 - Modificar o status do Pedido (Orçando, Entregue, Pago/Faturado)
    @PutMapping("/{idPedido}/status")
    public ResponseEntity<PedidoPecasDTO> modificarStatus(
            @PathVariable("idPedido") Long idPedido,
            @RequestBody StatusPedidoPecas novoStatus) {

        PedidoPecas pedidoAtualizado = pedidoPecasService.modificarStatus(idPedido, novoStatus);

        return ResponseEntity.ok(pedidoPecasMapper.toDTO(pedidoAtualizado));
    }

    @DeleteMapping("/deletarPedido/{idPedido}")
    public ResponseEntity<Void> deletarPedido(@PathVariable("idPedido") Long idPedido){
        pedidoPecasService.deletarPedido(idPedido);
        return ResponseEntity.noContent().build();
    }
}

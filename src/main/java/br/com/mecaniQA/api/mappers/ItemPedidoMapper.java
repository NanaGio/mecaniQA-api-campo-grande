package br.com.mecaniQA.api.mappers;

import br.com.mecaniQA.api.DTO.ItemPedidoDTO;
import br.com.mecaniQA.api.model.ItemPedido;
import org.springframework.stereotype.Component;

@Component
public class ItemPedidoMapper {
    private final PecaMapper pecaMapper;

    public ItemPedidoMapper(PecaMapper pecaMapper) {
        this.pecaMapper = pecaMapper;
    }

    // DTO -> Model
    public ItemPedido toEntity(ItemPedidoDTO dto){
        if (dto == null) return null;

        ItemPedido itemPedido = new ItemPedido();
        itemPedido.setId(dto.getId());
        itemPedido.setPeca(pecaMapper.toEntity(dto.getPeca()));
        itemPedido.setQuantidade(dto.getQuantidade());
        return itemPedido;
    }

    // Model -> DTO
    public ItemPedidoDTO toDTO(ItemPedido entity){
        if (entity == null) return null;

        ItemPedidoDTO dto = new ItemPedidoDTO();
        dto.setId(entity.getId());
        dto.setPeca(pecaMapper.toDTO(entity.getPeca()));
        dto.setQuantidade(entity.getQuantidade());
        return dto;
    }
}

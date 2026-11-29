package br.com.mecaniQA.api.mappers;

//Lista aqui também?

import br.com.mecaniQA.api.DTO.OrdemServicoDTO;
import br.com.mecaniQA.api.model.OrdemServico;
import org.springframework.stereotype.Component;

@Component
public class OrdemServicoMapper {
    public OrdemServico toEntity(OrdemServicoDTO dto){

        if (dto == null) return null;
        return OrdemServico.builder()
                 .id(dto.getId())
                 .status(dto.getStatus())
                 .build();
    }

    public OrdemServicoDTO toDTO(OrdemServico entity) {

        if (entity == null) return null;

        return new OrdemServicoDTO(
                entity.getId(),
                entity.getStatus()
        );
    }
}

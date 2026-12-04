package br.com.mecaniQA.api.mappers;

import br.com.mecaniQA.api.DTO.ServicoDTO;
import br.com.mecaniQA.api.model.Servico;
import org.springframework.stereotype.Component;

@Component
public class ServicoMapper {
    public Servico toEntity(ServicoDTO dto){
        if (dto == null) return null;

        Servico servico = new Servico();
        servico.setIdServico(dto.getIdServico());
        servico.setNomeServico(dto.getNomeServico());
        servico.setTempoEstimado(dto.getTempoEstimado());
        servico.setCustoTabelado(dto.getCustoTabelado());
        return servico;
    }

    public ServicoDTO toDTO(Servico entity){
        if (entity == null) return null;

        ServicoDTO dto = new ServicoDTO();
        dto.setIdServico(entity.getIdServico());
        dto.setNomeServico(entity.getNomeServico());
        dto.setTempoEstimado(entity.getTempoEstimado());
        dto.setCustoTabelado(entity.getCustoTabelado());
        return dto;
    }
}

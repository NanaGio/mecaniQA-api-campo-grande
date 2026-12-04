package br.com.mecaniQA.api.controllers;

import br.com.mecaniQA.api.DTO.ServicoDTO;
import br.com.mecaniQA.api.mappers.ServicoMapper;
import br.com.mecaniQA.api.model.Servico;
import br.com.mecaniQA.api.service.ServicoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/servico")
public class ServicoController {

    private final ServicoService servicoService;
    private final ServicoMapper servicoMapper;

    public ServicoController(ServicoService servicoService, ServicoMapper servicoMapper) {
        this.servicoService = servicoService;
        this.servicoMapper = servicoMapper;
    }


    // GET ALL
    @GetMapping("/servicos")
    public ResponseEntity<List<ServicoDTO>> getAllServicos(){
        List<Servico> lista = servicoService.GetAllServicos();
        List<ServicoDTO> dtoList = new ArrayList<>();
        for (Servico s : lista) {
            dtoList.add(servicoMapper.toDTO(s));
        }
        return ResponseEntity.ok(dtoList);
    }

    // GET BY ID
    @GetMapping("/{idServico}")
    public ResponseEntity<ServicoDTO> getServicoById(@PathVariable("idServico") Long idServico){
        Servico servico = servicoService.getServicoById(idServico);
        return ResponseEntity.ok(servicoMapper.toDTO(servico));
    }

    // POST
    @PostMapping("/salvarServico")
    public ResponseEntity<ServicoDTO> salvarServico(@RequestBody ServicoDTO dto){
        Servico servico = servicoMapper.toEntity(dto);
        Servico servicoSalvo = servicoService.salvarServico(servico);
        return ResponseEntity.status(201).body(servicoMapper.toDTO(servicoSalvo));
    }

    // PUT - TEMPO ESTIMADO
    @PutMapping("/updateTempoEstimado/{idServico}")
    public ResponseEntity<ServicoDTO> updateTempoEstimado(@PathVariable("idServico") Long idServico, @RequestBody Integer novoTempoEstimado){
        Servico servicoAtualizado = servicoService.updateTempoEstimado(idServico, novoTempoEstimado);
        return ResponseEntity.ok(servicoMapper.toDTO(servicoAtualizado));
    }

    // PUT - CUSTO TABELADO
    @PutMapping("/updateCustoTabelado/{idServico}")
    public ResponseEntity<ServicoDTO> updateCustoTabelado(@PathVariable("idServico") Long idServico, @RequestBody BigDecimal novoCustoTabelado){
        Servico servicoAtualizado = servicoService.updateCustoTabelado(idServico, novoCustoTabelado);
        return ResponseEntity.ok(servicoMapper.toDTO(servicoAtualizado));
    }

    // DELETE
    @DeleteMapping("/deletarServico/{idServico}")
    public ResponseEntity<Void> deleteServico(@PathVariable("idServico") Long idServico){
        servicoService.deletarServico(idServico);
        return ResponseEntity.noContent().build();
    }
}

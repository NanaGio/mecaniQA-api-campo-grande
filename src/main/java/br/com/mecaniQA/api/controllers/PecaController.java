package br.com.mecaniQA.api.controllers;
import br.com.mecaniQA.api.DTO.PecaDTO;
import br.com.mecaniQA.api.mappers.PecaMapper;
import br.com.mecaniQA.api.model.Peca;
import br.com.mecaniQA.api.service.PecaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/peca")
public class PecaController {

    // Isso aqui conta como injeção de dependência? Acho que não já que não é @Autowired
    private final PecaService pecaService;
    private final PecaMapper pecaMapper;

    public PecaController(PecaService service, PecaMapper pecaMapper){
        this.pecaService = service;
        this.pecaMapper = pecaMapper;
    }

    //GET ALL
    @GetMapping("/pecas")
    public ResponseEntity<List<PecaDTO>> getAllPecas(){
        List<Peca> lista = pecaService.GetAllPecas();
        List<PecaDTO> dtoList = new ArrayList<>();
        for (Peca p : lista) {
            dtoList.add(pecaMapper.toDTO(p));
        }
        return ResponseEntity.ok(dtoList);
    }

    // GET BY ID
    @GetMapping("/{idPeca}")
    public ResponseEntity<PecaDTO> GetPecaById(@PathVariable("idPeca") Long idPeca){
        Peca peca = pecaService.getById(idPeca);
        return ResponseEntity.ok(pecaMapper.toDTO(peca));
    }

    //POST
    @PostMapping("/salvarPeca")
    public ResponseEntity<PecaDTO> SalvarPeca(@RequestBody PecaDTO dto){
        Peca peca = pecaMapper.toEntity(dto);
        Peca pecaSalva = pecaService.salvarPeca(peca);
        return ResponseEntity.status(201).body(pecaMapper.toDTO(pecaSalva));
    }

    //PUT -- EU QUERO atualizar os preços de custo/venda e a quantidade de uma Peça existente
    // PUT - PREÇO CUSTO
    @PutMapping("/updatePrecoCusto/{idPeca}")
    public ResponseEntity<PecaDTO> updatePecaCusto(@PathVariable("idPeca") Long idPeca,
                                                 @RequestBody BigDecimal novoPrecoCusto){
        Peca pecaAtualizada = pecaService.updatePrecoCusto(idPeca, novoPrecoCusto);
        return ResponseEntity.ok(pecaMapper.toDTO(pecaAtualizada));
    }

    // PUT - PREÇO VENDA
    @PutMapping("/updatePrecoVenda/{idPeca}")
    public ResponseEntity<PecaDTO> updatePecaVenda(@PathVariable("idPeca") Long idPeca,
                                                 @RequestBody BigDecimal novoPrecoVenda){
        Peca pecaAtualizada = pecaService.updatePrecoVenda(idPeca, novoPrecoVenda);
        return ResponseEntity.ok(pecaMapper.toDTO(pecaAtualizada));
    }

    // PUT - QUANTIDADE
    @PutMapping("/updateQuantidade/{idPeca}")
    public ResponseEntity<PecaDTO> updateQuantidadeEstoque(@PathVariable("idPeca") Long idPeca,
                                                         @RequestBody Integer novaQuantidadeEstoque){
        Peca pecaAtualizada = pecaService.updateQuantidade(idPeca, novaQuantidadeEstoque);
        return ResponseEntity.ok(pecaMapper.toDTO(pecaAtualizada));
    }
    //DELETE
    @DeleteMapping("/deletarPeca/{idPeca}")
    public ResponseEntity<Void> deletePeca(@PathVariable("idPeca") Long idPeca){
        pecaService.deletarPeca(idPeca);
        return ResponseEntity.noContent().build();
    }
}

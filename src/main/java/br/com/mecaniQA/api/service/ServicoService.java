package br.com.mecaniQA.api.service;

import br.com.mecaniQA.api.model.Servico;
import br.com.mecaniQA.api.repository.ServicoRepository;
import br.com.mecaniQA.api.exception.DadosInvalidosException;
import br.com.mecaniQA.api.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ServicoService {
   private final ServicoRepository repository;

    public ServicoService(ServicoRepository repository) {
        this.repository = repository;
    }


    //GET ALL
    public List<Servico> GetAllServicos(){
        return repository.findAll();
    }
    //GET BY ID
    public Servico getServicoById(Long idServico){
        return repository.findById(idServico)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Serviço não encontrado."));
    }
    //POST
    @Transactional
    public Servico salvarServico(Servico servico){
        validarServico(servico);
        return repository.save(servico);
    }
    //PUT - tempoEstimado
    @Transactional
    public Servico updateTempoEstimado(Long idServico, Integer novoTempoEstimado){
        validarTempoEstimado(novoTempoEstimado);
        Servico servico = getServicoById(idServico);
        servico.setTempoEstimado(novoTempoEstimado);
        validarServico(servico);
        return repository.save(servico);
    }
    //PUT - custoTabelado
    @Transactional
    public Servico updateCustoTabelado(Long idServico, BigDecimal novoCustoTabelado){
        validarCustoTabelado(novoCustoTabelado);
        Servico servico = getServicoById(idServico);
        servico.setCustoTabelado(novoCustoTabelado);
        validarServico(servico);
        return repository.save(servico);
    }
    //DELETE
    @Transactional
    public boolean deletarServico(Long idServico){
        if (!repository.existsById(idServico)){
            throw new RecursoNaoEncontradoException("Serviço não econtrado.");
        }
        repository.deleteById(idServico);
        return true;
    }

    // -- VALIDAÇÕES CUSTOMIZADAS --
    private void validarServico(Servico servico) {
        if (servico == null) {
            throw new DadosInvalidosException("Dados do serviço não informados.");
        }
        if (servico.getNomeServico() == null || servico.getNomeServico().isBlank()
                || servico.getNomeServico().length() > 30) {
            throw new DadosInvalidosException("Nome do serviço obrigatório, com até 30 caracteres.");
        }
        validarTempoEstimado(servico.getTempoEstimado());
        validarCustoTabelado(servico.getCustoTabelado());
    }

    private void validarTempoEstimado(Integer tempoEstimado) {
        if (tempoEstimado == null || tempoEstimado <= 0) {
            throw new DadosInvalidosException("O tempo estimado deve ser maior que zero.");
        }
    }

    private void validarCustoTabelado(BigDecimal custoTabelado) {
        if (custoTabelado == null || custoTabelado.compareTo(BigDecimal.ZERO) < 0) {
            throw new DadosInvalidosException("O custo tabelado deve ser maior ou igual a zero.");
        }
    }
}

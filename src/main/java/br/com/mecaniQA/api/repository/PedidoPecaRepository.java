package br.com.mecaniQA.api.repository;

import br.com.mecaniQA.api.model.PedidoPecas;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoPecaRepository extends JpaRepository<PedidoPecas, Long> {
    @Override
    @EntityGraph(attributePaths = {"itens", "itens.peca"})
    List<PedidoPecas> findAll();

    @Override
    @EntityGraph(attributePaths = {"itens", "itens.peca"})
    Optional<PedidoPecas> findById(Long id);
}

package br.com.fiap.model.repository;

import br.com.fiap.model.entity.Solicitacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {
    Solicitacao findByCodigo(Long codigo);
}

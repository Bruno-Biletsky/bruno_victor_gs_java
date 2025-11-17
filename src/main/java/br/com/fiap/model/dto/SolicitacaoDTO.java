package br.com.fiap.model.dto;

import jakarta.validation.constraints.*;

public record SolicitacaoDTO(
        @NotBlank String titulo,
        @NotBlank String descricao,
        @NotBlank String prazo,
        @NotBlank String autor,
        @NotBlank String setor,
        @NotBlank String responsavel,
        @NotBlank String status,
        @NotBlank String prioridade
) {}

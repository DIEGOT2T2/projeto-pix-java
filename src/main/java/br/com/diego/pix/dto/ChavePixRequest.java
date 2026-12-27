package br.com.diego.pix.dto;

import br.com.diego.pix.model.TipoChave;
import br.com.diego.pix.model.TipoConta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChavePixRequest(
        @NotNull(message = "O tipo da chave é obrigatório.") TipoChave tipoChave,
        @NotBlank(message = "O valor da chave é obrigatório.") String valorChave,
        @NotNull(message = "O tipo da conta é obrigatório.") TipoConta tipoConta,
        @NotBlank(message = "A agência é obrigatória.") String agencia,
        @NotBlank(message = "O número da conta é obrigatório.") String numeroConta,
        @NotBlank(message = "O nome do correntista é obrigatório.") String nomeCorrentista,
        String sobrenomeCorrentista
) {
}

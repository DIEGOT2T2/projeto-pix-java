package br.com.diego.pix.dto;

import br.com.diego.pix.model.ChavePix;
import br.com.diego.pix.model.TipoChave;
import br.com.diego.pix.model.TipoConta;

import java.time.LocalDateTime;
import java.util.UUID;

public record ChavePixResponse(
        UUID id,
        TipoChave tipoChave,
        String valorChave,
        TipoConta tipoConta,
        String agencia,
        String numeroConta,
        String nomeCorrentista,
        String sobrenomeCorrentista,
        LocalDateTime dataInclusao,
        LocalDateTime dataInativacao
) {
    public static ChavePixResponse de(ChavePix chave) {
        return new ChavePixResponse(
                chave.getId(), chave.getTipoChave(), chave.getValorChave(),
                chave.getTipoConta(), chave.getAgencia(), chave.getNumeroConta(),
                chave.getNomeCorrentista(), chave.getSobrenomeCorrentista(),
                chave.getDataInclusao(), chave.getDataInativacao());
    }
}

package br.com.diego.pix.service;

import br.com.diego.pix.exception.RegraDeNegocioException;
import br.com.diego.pix.model.TipoChave;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ValidadorChavePix {

    public void validar(TipoChave tipo, String valor) {
        boolean valido = switch (tipo) {
            case CPF -> valor.matches("\\d{11}");
            case CNPJ -> valor.matches("\\d{14}");
            case EMAIL -> valor.contains("@") && valor.length() <= 77;
            case CELULAR -> valor.matches("\\+\\d{1,3}\\d{2}\\d{9}");
            case ALEATORIA -> ehUuid(valor);
        };
        if (!valido) {
            throw new RegraDeNegocioException(
                    "Valor da chave inválido para o tipo " + tipo + ".", HttpStatus.BAD_REQUEST);
        }
    }

    private boolean ehUuid(String valor) {
        try {
            UUID.fromString(valor);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}

package br.com.diego.pix.service;

import br.com.diego.pix.dto.ChavePixRequest;
import br.com.diego.pix.exception.RegraDeNegocioException;
import br.com.diego.pix.model.TipoChave;
import br.com.diego.pix.model.TipoConta;
import br.com.diego.pix.repository.ChavePixRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChavePixServiceTest {

    @Mock
    private ChavePixRepository repository;

    @Spy
    private ValidadorChavePix validador;

    @InjectMocks
    private ChavePixService service;

    private ChavePixRequest requisicao(String valorChave) {
        return new ChavePixRequest(TipoChave.EMAIL, valorChave, TipoConta.CORRENTE,
                "0001", "12345-6", "Diego", "Cardoso");
    }

    @Test
    void deveRecusarEmailInvalido() {
        assertThrows(RegraDeNegocioException.class,
                () -> service.cadastrar(requisicao("sem-arroba")));
    }

    @Test
    void deveRecusarChaveDuplicada() {
        when(repository.findByValorChave("diego@email.com"))
                .thenReturn(Optional.of(new br.com.diego.pix.model.ChavePix()));
        assertThrows(RegraDeNegocioException.class,
                () -> service.cadastrar(requisicao("diego@email.com")));
    }

    @Test
    void deveRecusarAcimaDoLimitePorConta() {
        when(repository.findByValorChave("diego@email.com")).thenReturn(Optional.empty());
        when(repository.countByAgenciaAndNumeroContaAndTipoContaAndDataInativacaoIsNull(
                "0001", "12345-6", TipoConta.CORRENTE)).thenReturn(5L);
        assertThrows(RegraDeNegocioException.class,
                () -> service.cadastrar(requisicao("diego@email.com")));
    }
}

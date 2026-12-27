package br.com.diego.pix.service;

import br.com.diego.pix.dto.ChavePixRequest;
import br.com.diego.pix.dto.ChavePixResponse;
import br.com.diego.pix.exception.RegraDeNegocioException;
import br.com.diego.pix.model.ChavePix;
import br.com.diego.pix.repository.ChavePixRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ChavePixService {

    private static final int LIMITE_CHAVES_POR_CONTA = 5;

    private final ChavePixRepository repository;
    private final ValidadorChavePix validador;

    public ChavePixService(ChavePixRepository repository, ValidadorChavePix validador) {
        this.repository = repository;
        this.validador = validador;
    }

    public ChavePixResponse cadastrar(ChavePixRequest request) {
        validador.validar(request.tipoChave(), request.valorChave());

        repository.findByValorChave(request.valorChave()).ifPresent(existente -> {
            throw new RegraDeNegocioException("Chave já cadastrada.", HttpStatus.UNPROCESSABLE_ENTITY);
        });

        long totalAtivas = repository.countByAgenciaAndNumeroContaAndTipoContaAndDataInativacaoIsNull(
                request.agencia(), request.numeroConta(), request.tipoConta());
        if (totalAtivas >= LIMITE_CHAVES_POR_CONTA) {
            throw new RegraDeNegocioException(
                    "Limite de " + LIMITE_CHAVES_POR_CONTA + " chaves por conta atingido.",
                    HttpStatus.UNPROCESSABLE_ENTITY);
        }

        ChavePix chave = ChavePix.builder()
                .tipoChave(request.tipoChave())
                .valorChave(request.valorChave())
                .tipoConta(request.tipoConta())
                .agencia(request.agencia())
                .numeroConta(request.numeroConta())
                .nomeCorrentista(request.nomeCorrentista())
                .sobrenomeCorrentista(request.sobrenomeCorrentista())
                .dataInclusao(LocalDateTime.now())
                .build();

        return ChavePixResponse.de(repository.save(chave));
    }

    public ChavePixResponse consultar(UUID id) {
        return ChavePixResponse.de(buscar(id));
    }

    public List<ChavePixResponse> consultarPorConta(String agencia, String numeroConta) {
        return repository.findByAgenciaAndNumeroConta(agencia, numeroConta).stream()
                .map(ChavePixResponse::de)
                .toList();
    }

    public ChavePixResponse alterar(UUID id, ChavePixRequest request) {
        ChavePix chave = buscar(id);
        if (chave.getDataInativacao() != null) {
            throw new RegraDeNegocioException(
                    "Chave inativada não pode ser alterada.", HttpStatus.UNPROCESSABLE_ENTITY);
        }
        chave.setTipoConta(request.tipoConta());
        chave.setAgencia(request.agencia());
        chave.setNumeroConta(request.numeroConta());
        chave.setNomeCorrentista(request.nomeCorrentista());
        chave.setSobrenomeCorrentista(request.sobrenomeCorrentista());
        return ChavePixResponse.de(repository.save(chave));
    }

    public ChavePixResponse inativar(UUID id) {
        ChavePix chave = buscar(id);
        if (chave.getDataInativacao() != null) {
            throw new RegraDeNegocioException(
                    "Chave já está inativada.", HttpStatus.UNPROCESSABLE_ENTITY);
        }
        chave.setDataInativacao(LocalDateTime.now());
        return ChavePixResponse.de(repository.save(chave));
    }

    private ChavePix buscar(UUID id) {
        return repository.findById(id).orElseThrow(() ->
                new RegraDeNegocioException("Chave não encontrada.", HttpStatus.NOT_FOUND));
    }
}

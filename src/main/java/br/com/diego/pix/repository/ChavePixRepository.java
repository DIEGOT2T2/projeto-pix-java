package br.com.diego.pix.repository;

import br.com.diego.pix.model.ChavePix;
import br.com.diego.pix.model.TipoConta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ChavePixRepository extends JpaRepository<ChavePix, UUID> {

    Optional<ChavePix> findByValorChave(String valorChave);

    List<ChavePix> findByAgenciaAndNumeroConta(String agencia, String numeroConta);

    long countByAgenciaAndNumeroContaAndTipoContaAndDataInativacaoIsNull(
            String agencia, String numeroConta, TipoConta tipoConta);
}

package br.com.diego.pix.controller;

import br.com.diego.pix.dto.ChavePixRequest;
import br.com.diego.pix.dto.ChavePixResponse;
import br.com.diego.pix.service.ChavePixService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/chaves-pix")
public class ChavePixController {

    private final ChavePixService service;

    public ChavePixController(ChavePixService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ChavePixResponse> cadastrar(@Valid @RequestBody ChavePixRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(request));
    }

    @GetMapping("/{id}")
    public ChavePixResponse consultar(@PathVariable UUID id) {
        return service.consultar(id);
    }

    @GetMapping
    public List<ChavePixResponse> consultarPorConta(
            @RequestParam String agencia, @RequestParam String numeroConta) {
        return service.consultarPorConta(agencia, numeroConta);
    }

    @PutMapping("/{id}")
    public ChavePixResponse alterar(@PathVariable UUID id, @Valid @RequestBody ChavePixRequest request) {
        return service.alterar(id, request);
    }

    @DeleteMapping("/{id}")
    public ChavePixResponse inativar(@PathVariable UUID id) {
        return service.inativar(id);
    }
}

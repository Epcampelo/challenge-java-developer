package br.com.neurotech.challenge.controller;

import br.com.neurotech.challenge.mapper.ClientMapper;
import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.ClientCreateRequest;
import br.com.neurotech.challenge.model.ClientResponse;
import br.com.neurotech.challenge.service.interfaces.ClientI;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
@Tag(name = "Clientes", description = "Cadastro e consulta de clientes")
public class ClientController {

    private final ClientI service;
    private final ClientMapper mapper;

    @Operation(
            summary = "Cadastrar cliente",
            description = "Cria um novo cliente e retorna o header Location com o ID gerado"
    )
    @ApiResponse(responseCode = "201", description = "Cliente criado com sucesso")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @PostMapping
    public ResponseEntity<Void> create(
            @Parameter(description = "Dados do cliente")
            @RequestBody @Valid ClientCreateRequest client) {
        Client saved = service.create(mapper.toEntity(client));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();

        return ResponseEntity
                .created(location)
                .header(HttpHeaders.LOCATION, location.toString())
                .build();
    }

    @Operation(
            summary = "Buscar cliente por ID",
            description = "Retorna os dados de um cliente pelo ID"
    )
    @ApiResponse(responseCode = "200", description = "Cliente encontrado")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> getById(@PathVariable Long id) {
        var clientResponse = mapper.toResponse(service.findById(id));
        return ResponseEntity.ok(clientResponse);
    }
}

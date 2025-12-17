package br.com.neurotech.challenge.controller;

import br.com.neurotech.challenge.model.PersonalCreditResponse;
import br.com.neurotech.challenge.model.PersonalCreditType;
import br.com.neurotech.challenge.service.ClientService;
import br.com.neurotech.challenge.service.PersonalCreditEvaluationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
@Tag(name = "Crédito Pessoal", description = "Avaliação de crédito pessoal")
public class PersonalCreditController {

    private final PersonalCreditEvaluationService service;
    private final ClientService clientService;

    @Operation(
            summary = "Avaliar crédito pessoal",
            description = "Avalia as modalidades de crédito pessoal disponíveis para um cliente"
    )
    @ApiResponse(responseCode = "200", description = "Avaliação realizada com sucesso")
    @ApiResponse(responseCode = "404", description = "Cliente não encontrado")
    @GetMapping("/{clientId}/credit/personal")
    public ResponseEntity<PersonalCreditResponse> checkPersonalCredits(
            @PathVariable Long clientId,
            @RequestParam PersonalCreditType type) {

        return ResponseEntity.ok(
                service.evaluate(clientId, type)
        );
    }
}
package br.com.neurotech.challenge.controller;

import br.com.neurotech.challenge.model.AutomotiveCreditResponse;
import br.com.neurotech.challenge.model.VehicleModel;
import br.com.neurotech.challenge.service.AutomotiveCreditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clients")
@AllArgsConstructor
@Tag(name = "Crédito Automotivo", description = "Avaliação de crédito para veículos")
public class AutomotiveCreditController {

    private final AutomotiveCreditService automotiveCreditService;

    @Operation(
            summary = "Avaliar crédito automotivo",
            description = "Avalia se um cliente é elegível para crédito automotivo com base no tipo de veículo"
    )
    @ApiResponse(responseCode = "200", description = "Avaliação realizada com sucesso")
    @GetMapping("/{clientId}/credit/automotive")
    public ResponseEntity<AutomotiveCreditResponse> checkAutomotiveCredit(
            @Parameter(description = "ID do cliente", example = "1")
            @PathVariable Long clientId,
            @Parameter(description = "Modelo do veículo", example = "HATCH")
            @RequestParam VehicleModel vehicleType) {

        boolean eligible = automotiveCreditService.isEligible(clientId, vehicleType);

        return ResponseEntity.ok(
                new AutomotiveCreditResponse(clientId, vehicleType, eligible)
        );
    }
}


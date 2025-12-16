package br.com.neurotech.challenge.controller;

import br.com.neurotech.challenge.entity.AutomotiveCreditResponse;
import br.com.neurotech.challenge.entity.NeurotechClient;
import br.com.neurotech.challenge.entity.VehicleModel;
import br.com.neurotech.challenge.service.AutomotiveCreditService;
import br.com.neurotech.challenge.service.NeurotechClientI;
import br.com.neurotech.challenge.service.NeurotechClientService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/clients")
public class AutomotiveCreditController {

    private final NeurotechClientService clientService;
    private final AutomotiveCreditService automotiveCreditService;

    public AutomotiveCreditController(
            NeurotechClientService clientService,
            AutomotiveCreditService automotiveCreditService) {
        this.clientService = clientService;
        this.automotiveCreditService = automotiveCreditService;
    }

    @GetMapping("/{clientId}/automotive-credit")
    public AutomotiveCreditResponse checkAutomotiveCredit(
            @PathVariable Long clientId,
            @RequestParam VehicleModel vehicleType) {

        NeurotechClient client = clientService.findById(clientId);

        boolean eligible = automotiveCreditService.isEligible(client, vehicleType);

        return new AutomotiveCreditResponse(clientId, vehicleType, eligible);
    }
}


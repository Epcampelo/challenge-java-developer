package br.com.neurotech.challenge.controller;

import br.com.neurotech.challenge.entity.NeurotechClient;
import br.com.neurotech.challenge.service.NeurotechClientI;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/clients")
public class NeurotechClientController {

    private final NeurotechClientI service;

    public NeurotechClientController(NeurotechClientI service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody NeurotechClient client) {
        NeurotechClient saved = service.create(client);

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

    @GetMapping("/{id}")
    public NeurotechClient getById(@PathVariable Long id) {
        return service.findById(id);
    }
}

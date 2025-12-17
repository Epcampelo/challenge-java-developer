package br.com.neurotech.challenge.service;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.repository.ClientRepository;
import br.com.neurotech.challenge.service.interfaces.ClientI;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ClientService implements ClientI {

    private final ClientRepository repository;

    @Override
    public Client create(Client client) {
        return repository.save(client);
    }

    @Override
    public Client findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client not found"));
    }
}
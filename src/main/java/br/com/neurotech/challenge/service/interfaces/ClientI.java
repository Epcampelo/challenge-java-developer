package br.com.neurotech.challenge.service.interfaces;

import br.com.neurotech.challenge.model.Client;
import org.springframework.stereotype.Service;

@Service
public interface ClientI {

    Client create(Client client);

    Client findById(Long id);
}

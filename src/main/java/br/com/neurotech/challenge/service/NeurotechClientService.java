package br.com.neurotech.challenge.service;

import br.com.neurotech.challenge.entity.NeurotechClient;
import br.com.neurotech.challenge.repository.NeurotechClientRepository;
import org.springframework.stereotype.Service;

@Service
public class NeurotechClientService implements NeurotechClientI {

//	/**
//	 * Salva um novo cliente
//	 *
//	 * @return ID do cliente recém-salvo
//	 */
//	String save(NeurotechClient client);
//
//	/**
//	 * Recupera um cliente baseado no seu ID
//	 */
//	NeurotechClient get(String id);


    private final NeurotechClientRepository repository;

    public NeurotechClientService(NeurotechClientRepository repository) {
        this.repository = repository;
    }

    @Override
    public NeurotechClient create(NeurotechClient client) {
        return repository.save(client);
    }

    @Override
    public NeurotechClient findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Client not found"));
    }

}

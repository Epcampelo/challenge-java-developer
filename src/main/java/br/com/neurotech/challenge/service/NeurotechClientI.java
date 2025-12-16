package br.com.neurotech.challenge.service;

import br.com.neurotech.challenge.entity.NeurotechClient;
import org.springframework.stereotype.Service;

@Service
public interface NeurotechClientI {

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

    NeurotechClient create(NeurotechClient client);

    NeurotechClient findById(Long id);

}

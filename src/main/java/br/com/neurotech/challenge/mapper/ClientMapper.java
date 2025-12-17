package br.com.neurotech.challenge.mapper;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.ClientCreateRequest;
import br.com.neurotech.challenge.model.ClientResponse;
import org.springframework.stereotype.Service;

@Service
public class ClientMapper {

    public Client toEntity(ClientCreateRequest request) {
        Client client = new Client();
        client.setName(request.name());
        client.setAge(request.age());
        client.setIncome(request.income());
        return client;
    }


    public ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getName(),
                client.getAge(),
                client.getIncome()
        );
    }

    public Client toEntity(ClientResponse request) {
        Client client = new Client();
        client.setName(request.name());
        client.setAge(request.age());
        client.setIncome(request.income());
        return client;
    }

}
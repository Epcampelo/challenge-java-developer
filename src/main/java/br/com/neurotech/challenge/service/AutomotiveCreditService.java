package br.com.neurotech.challenge.service;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.VehicleModel;
import br.com.neurotech.challenge.service.interfaces.AutomotiveCreditI;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AutomotiveCreditService implements AutomotiveCreditI {

    private final ClientService clientService;

    @Override
    public boolean isEligible(Long clientId, VehicleModel vehicleType) {

        var client = clientService.findById(clientId);

        return switch (vehicleType) {
            case HATCH -> isHatchEligible(client);
            case SUV -> isSuvEligible(client);
        };
    }

    private boolean isHatchEligible(Client client) {
        return client.getIncome() >= 5000
                && client.getIncome() <= 15000;
    }

    private boolean isSuvEligible(Client client) {
        return client.getIncome() > 8000
                && client.getAge() > 20;
    }
}

package br.com.neurotech.challenge.service;

import br.com.neurotech.challenge.entity.NeurotechClient;
import br.com.neurotech.challenge.entity.VehicleModel;
import org.springframework.stereotype.Service;

@Service
public class AutomotiveCreditService {

    public boolean isEligible(NeurotechClient client, VehicleModel vehicleType) {

        return switch (vehicleType) {
            case HATCH -> isHatchEligible(client);
            case SUV -> isSuvEligible(client);
        };
    }

    private boolean isHatchEligible(NeurotechClient client) {
        return client.getIncome() >= 5000
                && client.getIncome() <= 15000;
    }

    private boolean isSuvEligible(NeurotechClient client) {
        return client.getIncome() > 8000
                && client.getAge() > 20;
    }
}

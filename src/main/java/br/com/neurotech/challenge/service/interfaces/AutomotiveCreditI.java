package br.com.neurotech.challenge.service.interfaces;

import br.com.neurotech.challenge.model.VehicleModel;
import org.springframework.stereotype.Service;

@Service
public interface AutomotiveCreditI {
    boolean isEligible(Long clientId, VehicleModel vehicleType);
}

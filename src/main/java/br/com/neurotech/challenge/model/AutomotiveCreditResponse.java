package br.com.neurotech.challenge.model;

public record AutomotiveCreditResponse(
        Long clientId,
        VehicleModel vehicleType,
        boolean eligible
) {
}
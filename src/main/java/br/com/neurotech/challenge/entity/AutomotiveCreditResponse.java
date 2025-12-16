package br.com.neurotech.challenge.entity;

public record AutomotiveCreditResponse(
        Long clientId,
        VehicleModel vehicleType,
        boolean eligible
) {
}
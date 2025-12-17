package br.com.neurotech.challenge.model;

public record ClientResponse(
        String name,
        Integer age,
        Double income
) {
}
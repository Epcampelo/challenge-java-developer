package br.com.neurotech.challenge.model;

public record PersonalCreditResponse(
        PersonalCreditType type,
        boolean eligible,
        Double interestRate
) {}
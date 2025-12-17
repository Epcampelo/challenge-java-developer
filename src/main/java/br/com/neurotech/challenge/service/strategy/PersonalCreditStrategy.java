package br.com.neurotech.challenge.service.strategy;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.PersonalCreditType;

public interface PersonalCreditStrategy {

    boolean isEligible(Client client);

    PersonalCreditType getType();

    Double getInterestRate();
}
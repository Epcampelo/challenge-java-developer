package br.com.neurotech.challenge.service.strategy;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.PersonalCreditType;
import org.springframework.stereotype.Component;

@Component
public class ConsignedStrategy implements PersonalCreditStrategy {

    public boolean isEligible(Client client) {
        return client.getAge() > 65;
    }

    public PersonalCreditType getType() {
        return PersonalCreditType.CONSIGNED;
    }

    public Double getInterestRate() {
        return null;
    }
}


package br.com.neurotech.challenge.service.strategy;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.PersonalCreditType;
import org.springframework.stereotype.Component;

@Component
public class FixedInterestStrategy implements PersonalCreditStrategy {

    public boolean isEligible(Client client) {
        return client.getAge() >= 18 && client.getAge() <= 25;
    }

    public PersonalCreditType getType() {
        return PersonalCreditType.FIXED_INTEREST;
    }

    public Double getInterestRate() {
        return 5.0;
    }
}
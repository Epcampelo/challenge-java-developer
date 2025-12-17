package br.com.neurotech.challenge.service.strategy;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.PersonalCreditType;
import org.springframework.stereotype.Component;

@Component
public class VariableInterestStrategy implements PersonalCreditStrategy {

    public boolean isEligible(Client client) {
        return client.getAge() >= 21 && client.getAge() <= 65
                && client.getIncome() >= 5000
                && client.getIncome() <= 15000;
    }

    public PersonalCreditType getType() {
        return PersonalCreditType.VARIABLE_INTEREST;
    }

    public Double getInterestRate() {
        return null;
    }
}

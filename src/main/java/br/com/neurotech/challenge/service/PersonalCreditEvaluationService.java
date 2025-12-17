package br.com.neurotech.challenge.service;

import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.PersonalCreditResponse;
import br.com.neurotech.challenge.model.PersonalCreditType;
import br.com.neurotech.challenge.service.interfaces.PersonalCreditI;
import br.com.neurotech.challenge.service.strategy.PersonalCreditStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PersonalCreditEvaluationService implements PersonalCreditI {

    private final ClientService clientService;
    private final List<PersonalCreditStrategy> strategies;

    @Override
    public PersonalCreditResponse evaluate(Long clientId, PersonalCreditType type) {

        Client client = clientService.findById(clientId);

        PersonalCreditStrategy strategy = strategies.stream()
                .filter(s -> s.getType() == type)
                .findFirst()
                .orElseThrow();

        return new PersonalCreditResponse(
                type,
                strategy.isEligible(client),
                strategy.getInterestRate()
        );
    }
}
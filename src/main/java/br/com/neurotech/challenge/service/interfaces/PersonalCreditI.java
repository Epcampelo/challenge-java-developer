package br.com.neurotech.challenge.service.interfaces;

import br.com.neurotech.challenge.model.PersonalCreditResponse;
import br.com.neurotech.challenge.model.PersonalCreditType;
import org.springframework.stereotype.Service;

@Service
public interface PersonalCreditI {
    PersonalCreditResponse evaluate(Long clientId, PersonalCreditType type);
}

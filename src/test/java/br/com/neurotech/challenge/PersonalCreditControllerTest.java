package br.com.neurotech.challenge;

import br.com.neurotech.challenge.controller.PersonalCreditController;
import br.com.neurotech.challenge.model.PersonalCreditResponse;
import br.com.neurotech.challenge.model.PersonalCreditType;
import br.com.neurotech.challenge.service.ClientService;
import br.com.neurotech.challenge.service.PersonalCreditEvaluationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PersonalCreditController.class)
class PersonalCreditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PersonalCreditEvaluationService service;

    @MockBean
    private ClientService clientService;

    @Test
    void shouldReturnEligiblePersonalCredit() throws Exception {
        Long clientId = 1L;
        PersonalCreditType creditType = PersonalCreditType.FIXED_INTEREST;

        PersonalCreditResponse response =
                new PersonalCreditResponse(creditType, true, 2.5);

        when(service.evaluate(clientId, creditType))
                .thenReturn(response);

        mockMvc.perform(
                        get("/api/clients/{clientId}/credit/personal", clientId)
                                .param("type", creditType.name())
                )
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.type").value("FIXED_INTEREST"))
                .andExpect(jsonPath("$.eligible").value(true))
                .andExpect(jsonPath("$.interestRate").value(2.5));
    }
}
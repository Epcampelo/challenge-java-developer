package br.com.neurotech.challenge;

import br.com.neurotech.challenge.controller.AutomotiveCreditController;
import br.com.neurotech.challenge.model.VehicleModel;
import br.com.neurotech.challenge.service.AutomotiveCreditService;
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

@WebMvcTest(AutomotiveCreditController.class)
class AutomotiveCreditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AutomotiveCreditService automotiveCreditService;

    @Test
    void shouldReturnEligibleAutomotiveCredit() throws Exception {
        Long clientId = 1L;
        VehicleModel vehicleType = VehicleModel.SUV;

        when(automotiveCreditService.isEligible(clientId, vehicleType))
                .thenReturn(true);

        mockMvc.perform(
                        get("/api/clients/{clientId}/credit/automotive", clientId)
                                .param("vehicleType", vehicleType.name())
                )
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.clientId").value(1L))
                .andExpect(jsonPath("$.vehicleType").value("SUV"))
                .andExpect(jsonPath("$.eligible").value(true));
    }
}



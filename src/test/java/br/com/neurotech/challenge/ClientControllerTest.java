package br.com.neurotech.challenge;

import br.com.neurotech.challenge.controller.ClientController;
import br.com.neurotech.challenge.mapper.ClientMapper;
import br.com.neurotech.challenge.model.Client;
import br.com.neurotech.challenge.model.ClientCreateRequest;
import br.com.neurotech.challenge.model.ClientResponse;
import br.com.neurotech.challenge.service.interfaces.ClientI;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClientController.class)
class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ClientI service;

    @MockBean
    private ClientMapper mapper;

    @Test
    void shouldCreateClientAndReturn201WithLocationHeader() throws Exception {
        ClientCreateRequest request =
                new ClientCreateRequest("John Doe", 30, 5000.0);

        Client entity = new Client();
        entity.setId(1L);

        when(mapper.toEntity(request)).thenReturn(entity);
        when(service.create(entity)).thenReturn(entity);

        mockMvc.perform(
                        post("/api/clients")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().exists(HttpHeaders.LOCATION));
    }

    @Test
    void shouldReturnClientById() throws Exception {
        // arrange
        Long clientId = 1L;

        Client entity = new Client();
        entity.setName("John Doe");
        entity.setAge(30);
        entity.setIncome(5000.0);

        ClientResponse response =
                new ClientResponse("John Doe", 30, 5000.0);

        when(service.findById(clientId)).thenReturn(entity);
        when(mapper.toResponse(entity)).thenReturn(response);

        mockMvc.perform(get("/api/clients/{id}", clientId))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.age").value(30))
                .andExpect(jsonPath("$.income").value(5000.0));
    }
}




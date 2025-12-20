package com.example.BlueScope_Task;

import com.example.BlueScope_Task.Controller.BeneController;
import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Service.BeneService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import java.util.List;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BeneController.class)
public class BeneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BeneService beneService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testAddBeneficiary() throws Exception {


        Bene bene = new Bene();
        bene.setCorpCrn("100012028");
        bene.setUserCrn("640012915");

        Mockito.when(beneService.addBene(Mockito.any(Bene.class)))
                .thenReturn("Beneficiary added successfully");

        mockMvc.perform(post("/add")
                        .contentType(org.springframework.http.MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(bene)))
                .andExpect(status().isOk());
    }

    @Test
    void testGetBeneficiary() throws Exception {

        Mockito.when(beneService.getBene())
                .thenReturn(List.of());

        mockMvc.perform(get("/get"))
                .andExpect(status().isOk());
    }
}

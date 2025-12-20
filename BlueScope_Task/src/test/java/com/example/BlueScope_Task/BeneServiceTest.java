package com.example.BlueScope_Task;

import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Repository.BeneficiaryRepo;
import com.example.BlueScope_Task.Service.BeneService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.List;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@ExtendWith(MockitoExtension.class)
public class BeneServiceTest {

    @Mock
    private BeneficiaryRepo beneficiaryRepo;

    @InjectMocks
    private BeneService beneService;


    @Test
    void testAddBene() throws Exception {


        Bene bene = new Bene();
        bene.setCorpCrn("100012028");
        bene.setUserCrn("640012915");

        Mockito.when(beneficiaryRepo.insertBeneficiary(Mockito.any(Bene.class)))
                .thenReturn("Beneficiary added successfully");


        String result = beneService.addBene(bene);


        assertEquals("Beneficiary added successfully", result);
        Mockito.verify(beneficiaryRepo, Mockito.times(1))
                .insertBeneficiary(Mockito.any(Bene.class));}


    @Test
    void testGetBene() throws Exception {
        Mockito.when(beneficiaryRepo.getBene())
                .thenReturn(List.of());


        List<Object> result = beneService.getBene();


        assertNotNull(result);
        assertEquals(0, result.size());
        Mockito.verify(beneficiaryRepo, Mockito.times(1)).getBene();
    }
}

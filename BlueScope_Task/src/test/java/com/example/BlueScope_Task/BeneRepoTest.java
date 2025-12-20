package com.example.BlueScope_Task;

import com.example.BlueScope_Task.Model.Accounts;
import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Repository.BeneficiaryRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class BeneRepoTest {

    @Autowired
    private BeneficiaryRepo beneficiaryRepo;


    @Test
    void testInsertBeneficiary_success() throws SQLException {

        Bene bene = new Bene();
        bene.setCorpCrn("100012028");
        bene.setUserCrn("640012915");
        bene.setFavFlag("Y");
        bene.setMobile(9876543210L);
        bene.setEmailId("test@gmail.com");
        bene.setSelfAccountFlag(true);

        Accounts acc = new Accounts();
        acc.setAccountNumber("1234567890");
        acc.setAccountName("Test");
        acc.setBankName("HDFC");
        acc.setIfsc("HDFC0001");
        acc.setDefaultAccountFlag("Y");
        acc.setPerTxnAmountLimit(1000);
        acc.setDailyTxnAmountLimit(5000);
        acc.setDailyTxnCountAllowed(5);

        bene.setAccounts(List.of(acc));


        String result = beneficiaryRepo.insertBeneficiary(bene);


        assertEquals("Beni Added Successfully", result);
    }

    @Test
    void testGetBene() throws Exception {

        List<Object> result = beneficiaryRepo.getBene();

        assertNotNull(result);
    }
}


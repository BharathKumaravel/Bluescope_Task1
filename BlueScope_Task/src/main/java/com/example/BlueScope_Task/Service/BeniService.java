package com.example.BlueScope_Task.Service;

import com.example.BlueScope_Task.Model.Accounts;
import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Repository.AccountRepo;
import com.example.BlueScope_Task.Repository.BeneficiaryRepo;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


@Service
public class BeniService {

    @Autowired
    private BeneficiaryRepo beneficiaryRepo;

    @Autowired
    private AccountRepo accountRepo;

    @Transactional
    public String addBene(Bene request) throws SQLException{
        return beneficiaryRepo.insertBeneficiary(request);


    }
}

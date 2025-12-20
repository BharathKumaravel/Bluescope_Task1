package com.example.BlueScope_Task.Service;
import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Repository.BeneficiaryRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.SQLException;


@Service
public class BeniService {

    @Autowired
    private BeneficiaryRepo beneficiaryRepo;



    @Transactional
    public String addBene(Bene request) throws SQLException{
        return beneficiaryRepo.insertBeneficiary(request);


    }
}

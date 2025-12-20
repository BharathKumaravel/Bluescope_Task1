package com.example.BlueScope_Task.Service;
import com.example.BlueScope_Task.Model.Bene;
import com.example.BlueScope_Task.Repository.BeneficiaryRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.sql.SQLException;
import java.util.List;


@Service
public class BeneService {

    @Autowired
    private BeneficiaryRepo beneficiaryRepo;




    public String addBene(Bene request) throws SQLException{
        return beneficiaryRepo.insertBeneficiary(request);
    }

    public List<Object>  getBene() throws Exception{
       return beneficiaryRepo.getBene();
    }
}

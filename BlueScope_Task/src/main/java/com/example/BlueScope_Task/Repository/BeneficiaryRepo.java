package com.example.BlueScope_Task.Repository;

import com.example.BlueScope_Task.Model.Accounts;
import com.example.BlueScope_Task.Model.Bene;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import java.sql.*;

@Repository
public class BeneficiaryRepo
{

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Value("${spring.datasource.url}")
    String url;
    @Value("${spring.datasource.username}")
    String userName;
    @Value("${spring.datasource.password}")
    String password;
@Transactional
    public String insertBeneficiary(Bene req) throws SQLException
    {


        Connection con = DriverManager.getConnection(url,userName,password);
        con.setAutoCommit(false);

      try{


        String queryToAddValue = "insert into Beneficiary(corpCrn ,userCrn ,favFlag,mobile ,emailId ,selfAccountFlag) values(?,?,?,?,?,?)";
        PreparedStatement ps1 = con.prepareStatement(queryToAddValue);

        ps1.setString(1, req.getCorpCrn());
        ps1.setString(2, req.getUserCrn());
        ps1.setString(3, req.getFavFlag());
        ps1.setLong(4, req.getMobile());
        ps1.setString(5, req.getEmailId());
        ps1.setBoolean(6, req.isSelfAccountFlag());
        int rowsAffected = ps1.executeUpdate();


        String queryToGetLastInsertedBeniId =  "select beni_id from Beneficiary order by beni_id desc limit 1";
        int total = jdbcTemplate.queryForObject(queryToGetLastInsertedBeniId, Integer.class);



        for (Accounts acc : req.getAccounts()) {


            String queryToInsertValue = " INSERT INTO account(beni_id,accountNumber,accountName,bankName,ifsc,defaultAccountFlag,perTxnAmountLimit,dailyTxnAmountLimit,dailyTxnCountAllowed)  VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = con.prepareStatement(queryToInsertValue);
            preparedStatement.setInt(1, total );
            preparedStatement.setString(2, acc.getAccountNumber());
            preparedStatement.setString(3, acc.getAccountName());
            preparedStatement.setString(4, acc.getBankName());
            preparedStatement.setString(5, acc.getIfsc());
            preparedStatement.setString(6, acc.getDefaultAccountFlag());
            preparedStatement.setDouble(7, acc.getPerTxnAmountLimit());
            preparedStatement.setDouble(8, acc.getDailyTxnAmountLimit());
            preparedStatement.setInt(9, acc.getDailyTxnCountAllowed());



            int rowsAffect = preparedStatement.executeUpdate();


        }
         con.commit();
         return "Beni Added Successfully";
      }
      catch(Exception e)
      {
          System.out.println(e);
        con.rollback();
        return "Give the Fields correctly";
      }
    }


}


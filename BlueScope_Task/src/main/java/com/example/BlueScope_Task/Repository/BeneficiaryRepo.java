package com.example.BlueScope_Task.Repository;

import com.example.BlueScope_Task.Model.Accounts;
import com.example.BlueScope_Task.Model.Bene;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

        final Logger log= LoggerFactory.getLogger(BeneficiaryRepo.class);
        Connection con = DriverManager.getConnection(url,userName,password);
        con.setAutoCommit(false);

      try{
        String queryToAddValue = "insert into Beneficiary(corpCrn ,userCrn ,favFlag,mobile ,emailId ,selfAccountFlag) values(?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(queryToAddValue,Statement.RETURN_GENERATED_KEYS);

        ps.setString(1, req.getCorpCrn());
        ps.setString(2, req.getUserCrn());
        ps.setString(3, req.getFavFlag());
        ps.setLong(4, req.getMobile());
        ps.setString(5, req.getEmailId());
        ps.setBoolean(6, req.isSelfAccountFlag());
        int rowsAffected = ps.executeUpdate();

        ResultSet re= ps.getGeneratedKeys();
        re.next();
        int total=re.getInt(1);
        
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
          log.error(String.valueOf(e));
          con.rollback();
          return "Give the Fields correctly";
      }
    }


}


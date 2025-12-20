package com.example.BlueScope_Task.Repository;

import com.example.BlueScope_Task.Model.Accounts;
import com.example.BlueScope_Task.Model.Bene;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
    final Logger log= LoggerFactory.getLogger(BeneficiaryRepo.class);

@Transactional
    public String insertBeneficiary(Bene req) throws SQLException
    {


        Connection con = DriverManager.getConnection(url,userName,password);
        con.setAutoCommit(false);

      try{
        String queryToAddValue = "insert into Beneficiary(corpCrn ,userCrn ,favFlag,mobile ,emailId ,selfAccountFlag) values(?,?,?,?,?,?)";
        PreparedStatement ps1 = con.prepareStatement(queryToAddValue,Statement.RETURN_GENERATED_KEYS);

        ps1.setString(1, req.getCorpCrn());
        ps1.setString(2, req.getUserCrn());
        ps1.setString(3, req.getFavFlag());
        ps1.setLong(4, req.getMobile());
        ps1.setString(5, req.getEmailId());
        ps1.setBoolean(6, req.isSelfAccountFlag());
        int rowsAffected = ps1.executeUpdate();

        ResultSet re= ps1.getGeneratedKeys();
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
      finally {
          con.close();
      }
    }

    public List<Object>  getBene() throws SQLException {
           Connection con =DriverManager.getConnection(url,userName,password);
           String queryToGetAccount ="select * from account";
           Statement s = con.createStatement();
           ResultSet r = s.executeQuery(queryToGetAccount);
           List<Accounts> accList = new ArrayList<>();
           while(r.next())
           {
               Accounts acc =new Accounts();
               acc.setBeni_id(r.getInt("beni_id"));
               acc.setAccountNumber(r.getString("accountNumber"));
               acc.setAccountName(r.getString("accountName"));
               acc.setBankName(r.getString("bankName"));
               acc.setIfsc(r.getString("ifsc"));
               acc.setDefaultAccountFlag(r.getString("defaultAccountFlag"));
               acc.setPerTxnAmountLimit(r.getDouble("perTxnAmountLimit"));
               acc.setDailyTxnAmountLimit(r.getDouble("dailyTxnAmountLimit"));
               acc.setDailyTxnCountAllowed(r.getInt("dailyTxnCountAllowed"));
               accList.add(acc);
           }

           //return accList;

           String queryToGetBene ="select * from Beneficiary";

           Statement statement = con.createStatement();
           ResultSet rs= statement.executeQuery(queryToGetBene);
           List<Object> beneList =new ArrayList<>();
           while(rs.next())
        {   int id=rs.getInt("beni_id");
            Bene bene = new Bene();
            bene.setId(rs.getInt("beni_id"));
            bene.setUserCrn(rs.getString("userCrn"));
            bene.setMobile(rs.getLong("mobile"));
            bene.setEmailId(rs.getString("emailId"));
            bene.setCorpCrn(rs.getString("corpCrn"));
            bene.setFavFlag(rs.getString("favFlag"));
            bene.setSelfAccountFlag(rs.getBoolean("selfAccountFlag"));
            List<Accounts> l=new ArrayList<>();
            for(Accounts ac : accList)
            {

                if(ac.getBeni_id()==id)
                {
                   l.add(ac);
                }
            }
            bene.setAccounts(l);
            beneList.add(bene);

        }


            return beneList;





    }

}


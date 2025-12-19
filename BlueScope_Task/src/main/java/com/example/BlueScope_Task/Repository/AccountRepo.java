package com.example.BlueScope_Task.Repository;

import com.example.BlueScope_Task.Model.Accounts;
import com.example.BlueScope_Task.Model.Bene;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;



@Repository
public class AccountRepo {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Value("${spring.datasource.url}")
    String url;
    @Value("${spring.datasource.username}")
    String userName;
    @Value("${spring.datasource.password}")
    String password;

    public void insertAccount(int beneficiaryId, Accounts acc) throws SQLException {


        Connection con = DriverManager.getConnection(url, userName, password);
        String queryToInsertValue = " INSERT INTO account  VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement preparedStatement = con.prepareStatement(queryToInsertValue);
        preparedStatement.setInt(1, beneficiaryId);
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
}

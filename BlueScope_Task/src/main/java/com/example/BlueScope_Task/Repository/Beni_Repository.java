package com.example.BlueScope_Task.Repository;

import com.example.BlueScope_Task.Model.Beni;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class Beni_Repository {
    @Autowired
    JdbcTemplate jdbcTemplate;
    public String add(Beni beni){
        return "ha";


        
    }
}

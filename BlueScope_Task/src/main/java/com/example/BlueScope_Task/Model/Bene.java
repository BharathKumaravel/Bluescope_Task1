package com.example.BlueScope_Task.Model;

import lombok.Data;
import java.util.List;

@Data
public class Bene {
    private int id;
    private String corpCrn;
    private String userCrn;
    private String favFlag;
    private Long mobile;
    private String emailId;
    private boolean selfAccountFlag;
    private List<Accounts> accounts;

}





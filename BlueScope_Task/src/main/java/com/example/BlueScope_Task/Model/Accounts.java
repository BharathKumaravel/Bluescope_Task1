package com.example.BlueScope_Task.Model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class Accounts {

    private String accountNumber;
    private String accountName;
    private String bankName;
    private String ifsc;
    private String defaultAccountFlag;
    private double perTxnAmountLimit;
    private double dailyTxnAmountLimit;
    private int dailyTxnCountAllowed;


}


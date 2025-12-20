package com.example.BlueScope_Task.Model;

import lombok.Data;

@Data
public class Accounts {
    private int beni_id;
    private String accountNumber;
    private String accountName;
    private String bankName;
    private String ifsc;
    private String defaultAccountFlag;
    private double perTxnAmountLimit;
    private double dailyTxnAmountLimit;
    private int dailyTxnCountAllowed;


}


package com.example.BlueScope_Task.Model;

import jakarta.persistence.GeneratedValue;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
public class Beni {
    @Id
    @GeneratedValue
    private Long userId;
    private String corpCrn;
    private String userCrn;
    private String favFlag;
    private long mobile;
    private String emailId;
    private boolean selfAccountFlag;
    private Accounts accounts;

}

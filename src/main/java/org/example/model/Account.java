package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account
{
    private  String accNo;
    private String accHolderName;
    private long pin;
    private BigDecimal balance;
    private  boolean blocked;


}

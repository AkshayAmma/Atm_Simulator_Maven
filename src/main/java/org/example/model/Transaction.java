package org.example.model;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction
{
    private String transactionId;
    private String accNo;
    private TransactionType transactionType;
    private BigDecimal amount;
    private LocalDateTime dateTime;
}

package org.example.services;

import org.example.model.ATM;
import org.example.repository.ATMRepository;

import java.math.BigDecimal;

public class ATMService {

    private final ATMRepository atmRepository;

    public ATMService(ATMRepository atmRepository) {
        this.atmRepository = atmRepository;
    }

    public void addATM(ATM atm)
    {
        atmRepository.createATM(atm);
    }

    public ATM getATM(String atmId) {
        ATM atm = atmRepository.getATMDetails(atmId);

        if (atm == null) throw new RuntimeException("Atm Not Found");
        return atmRepository.getATMDetails(atmId);

    }

    public Boolean validateAtmActive(String atmId) {
        ATM atm = atmRepository.getATMDetails(atmId);
        if (atm == null) throw new RuntimeException("ATM Not Found");
        return atm.isActive();
    }

    public Boolean validateSufficientCash(String atmId, BigDecimal amount) {
        ATM atm = atmRepository.getATMDetails(atmId);

        if (atm == null) {
            throw new RuntimeException("ATM Not Found");
        }

        return atm.getAvailableCash().compareTo(amount) >= 0;
    }

    public void deductCash(String amtId, BigDecimal amount) {
        ATM atm = atmRepository.getATMDetails(amtId);

        if (atm == null) {
            throw new RuntimeException("ATM Not Found");
        }

        atmRepository.updateAvailableCash(amtId, atm.getAvailableCash().subtract(amount));
    }

    public void refillCash(String atmId,BigDecimal amount)
    {
        ATM atm=atmRepository.getATMDetails(atmId);

        if(atm==null)
        {
            throw new RuntimeException("ATM Not Found");
        }

        if(amount.compareTo(BigDecimal.ZERO) <=0)
        {
            throw new RuntimeException("Refill Amount Must Be Positive");
        }

        atmRepository.updateAvailableCash(atmId,atm.getAvailableCash().add(amount));
    }

}

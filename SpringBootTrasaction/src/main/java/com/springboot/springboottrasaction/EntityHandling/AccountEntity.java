package com.springboot.springboottrasaction.EntityHandling;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
@Entity
public class AccountEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String name;
    private String email;
    private BigDecimal balance;


    public void FromAmmount(BigDecimal ammount) {
        if(ammount==null||ammount.signum()<=0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if(balance.compareTo(ammount)<0) {
            throw new IllegalArgumentException("Insufficient ammout");
        }
         balance=balance.subtract(ammount);
    }

    public void ToAmmount(BigDecimal ammount) {
        if(ammount==null||ammount.signum()<=0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        balance=balance.add(ammount);
    }


}

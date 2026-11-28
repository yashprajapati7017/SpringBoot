
package com.springboot.springboottrasaction.ServiceHandliing;

import com.springboot.springboottrasaction.EntityHandling.AccountEntity;
import com.springboot.springboottrasaction.EntityHandling.TransferEntity;
import com.springboot.springboottrasaction.RepoHandling.AccountRepo;
import com.springboot.springboottrasaction.RepoHandling.TransferRepo;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;

@Service
public class TransferService {

    private final TransferRepo transferRepo;
    private final AccountRepo accountRepo;

    public TransferService(TransferRepo transferRepo,
                           AccountRepo accountRepo) {
        this.transferRepo = transferRepo;
        this.accountRepo = accountRepo;
    }

    @Transactional
    public TransferEntity save(TransferEntity transferEntity) {

        AccountEntity fromAccount = accountRepo.findById(
                (long) transferEntity.getFromAccountId()
        ).orElseThrow(() ->
                new RuntimeException("Sender account not found"));

        AccountEntity toAccount = accountRepo.findById(
                (long) transferEntity.getToAccountId()
        ).orElseThrow(() ->
                new RuntimeException("Receiver account not found"));

        BigDecimal amount = transferEntity.getAmount();

        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        if (fromAccount.getId() == toAccount.getId()) {
            throw new IllegalArgumentException(
                    "Cannot transfer to the same account");
        }

        // Debit sender
        fromAccount.FromAmmount(amount);

        // Credit receiver
        toAccount.ToAmmount(amount);

        // Save both accounts
        accountRepo.save(fromAccount);
        accountRepo.save(toAccount);

        // Save transfer history
        transferEntity.setDate(new Date());

        return transferRepo.save(transferEntity);
    }
}

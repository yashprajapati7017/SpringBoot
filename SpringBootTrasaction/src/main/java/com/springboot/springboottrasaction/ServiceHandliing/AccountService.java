package com.springboot.springboottrasaction.ServiceHandliing;

import com.springboot.springboottrasaction.EntityHandling.AccountEntity;
import com.springboot.springboottrasaction.RepoHandling.AccountRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class AccountService {

    private AccountRepo accountRepo;

    public AccountService(AccountRepo accountRepo) {
        this.accountRepo = accountRepo;
    }

    public AccountEntity CreateAccount(AccountEntity accountEntity) {
        return accountRepo.save(accountEntity);
    }

}

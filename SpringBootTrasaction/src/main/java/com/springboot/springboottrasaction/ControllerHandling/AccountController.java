package com.springboot.springboottrasaction.ControllerHandling;

import com.springboot.springboottrasaction.EntityHandling.AccountEntity;
import com.springboot.springboottrasaction.ServiceHandliing.AccountService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/account")
    public ResponseEntity<AccountEntity>CreateAccount(@RequestBody AccountEntity accountEntity) {

        accountService.CreateAccount(accountEntity);

        return ResponseEntity.status(HttpStatus.CREATED).body(accountEntity);
    }

}

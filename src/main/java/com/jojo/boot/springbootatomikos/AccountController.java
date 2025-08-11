package com.jojo.boot.springbootatomikos;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    private final AccountService accountService;

    @GetMapping("1")
    public void createAccount() {
        accountService.createAccounts();
    }

}

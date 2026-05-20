package nextoo.academy.mymovies.controller;

import nextoo.academy.mymovies.controller.dto.in.AccountInDTO;
import nextoo.academy.mymovies.model.Account;
import nextoo.academy.mymovies.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/account")
public class AccountController {
    AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/login")
    public ResponseEntity<Account> loginExistingAccount() {
        return ResponseEntity.of(Optional.of(AccountService.getAccount()));
    }

    @PostMapping("/register")
    public ResponseEntity<Account> registerNewAccount(@RequestBody AccountInDTO account) {
        return ResponseEntity.of(Optional.of(accountService.createAccount(account.username(), account.password())));
    }

    @PutMapping("/update")
    public ResponseEntity<Account> updateAccountProfile(@RequestBody AccountInDTO account) {
        return ResponseEntity.of(Optional.of(accountService.updateAccount(account)));
    }
}

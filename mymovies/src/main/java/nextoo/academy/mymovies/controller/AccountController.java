package nextoo.academy.mymovies.controller;

import nextoo.academy.mymovies.controller.dto.in.AccountInDTO;
import nextoo.academy.mymovies.controller.dto.out.AccountOutDTO;
import nextoo.academy.mymovies.controller.dto.out.PreferencesOutDTO;
import nextoo.academy.mymovies.model.Account;
import nextoo.academy.mymovies.service.AccountService;
import nextoo.academy.mymovies.service.external.MoviesApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/account")
public class AccountController {
    AccountService accountService;
    MoviesApiService moviesApiService;

    public AccountController(AccountService accountService, MoviesApiService moviesApiService) {
        this.accountService = accountService;
        this.moviesApiService = moviesApiService;
    }

    @GetMapping("/login")
    public ResponseEntity<AccountOutDTO> loginExistingAccount() {
        return ResponseEntity.of(Optional.of(getAccountOut(AccountService.getAccount())));
    }

    @PostMapping("/register")
    public ResponseEntity<AccountOutDTO> registerNewAccount(@RequestBody AccountInDTO account) {
        return ResponseEntity.of(Optional.of(getAccountOut(accountService.createAccount(account.username(), account.password()))));
    }

    @PutMapping("/update")
    public ResponseEntity<AccountOutDTO> updateAccountProfile(@RequestBody AccountInDTO account) {
        return ResponseEntity.of(Optional.of(getAccountOut(accountService.updateAccount(account))));
    }

    private AccountOutDTO getAccountOut(Account account) {
        return new AccountOutDTO(
                account.getUsername(),
                account.getPassword(),
                account.getPreferences() == null ? null :
                new PreferencesOutDTO(
                        account.getPreferences().genre(),
                        moviesApiService.getKeywordsByIdList(account.getPreferences().keyWords()),
                        moviesApiService.getPersonsByIdList(account.getPreferences().persons()),
                        account.getPreferences().adultOnly()
                )
        );
    }
}

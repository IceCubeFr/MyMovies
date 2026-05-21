package nextoo.academy.mymovies.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(name = "Gestion des comptes", description = "Récupération des données liées aux comptes")
public class AccountController {
    final AccountService accountService;
    final MoviesApiService moviesApiService;

    public AccountController(AccountService accountService, MoviesApiService moviesApiService) {
        this.accountService = accountService;
        this.moviesApiService = moviesApiService;
    }

    @GetMapping("/login")
    @Operation(summary = "Récupération des données liées à l'utilisateur connecté via BASIC AUTH HTTP")
    @ApiResponse(responseCode = "200" ,description = "Utilisateur connecté")
    @ApiResponse(responseCode = "401" ,description = "L'utilisateur n'existe pas ou des données ne sont pas valides")
    public ResponseEntity<AccountOutDTO> loginExistingAccount() {
        return ResponseEntity.of(Optional.of(getAccountOut(AccountService.getAccount())));
    }

    @PostMapping("/register")
    @Operation(summary = "Création d'un compte avec username, password et préférences (facultatif)")
    @ApiResponse(responseCode = "200", description = "L'utilisateur a été créé")
    @ApiResponse(responseCode = "409", description = "Nom d'utilisateur déjà utilisé")
    public ResponseEntity<AccountOutDTO> registerNewAccount(@RequestBody AccountInDTO account) {
        return ResponseEntity.of(Optional.of(getAccountOut(accountService.createAccount(account.username(), account.password()))));
    }

    @PutMapping("/update")
    @Operation(summary = "Modification des préférences d'un compte")
    @ApiResponse(responseCode = "200", description = "Les données ont été modifiées")
    @ApiResponse(responseCode = "401", description = "Utilisateur non authentifié")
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

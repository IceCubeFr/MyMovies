package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.data.repositories.AccountRepository;
import nextoo.academy.mymovies.exceptions.UserNotAuthenticatedException;
import nextoo.academy.mymovies.model.Account;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
    AccountRepository accountRepository;
    AccountManagerService accountManagerService;

    public AccountService(AccountRepository accountRepository, AccountManagerService accountManagerService) {
        this.accountRepository = accountRepository;
        this.accountManagerService = accountManagerService;
    }

    public Account createAccount(String username, String password) {
        return accountManagerService.createAccount(username, password);
    }

    public Account getAccount() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();

            if (principal instanceof Account currentUser) {
                return currentUser;
            }
        }
        throw new UserNotAuthenticatedException("User not authenticated");
    }
}

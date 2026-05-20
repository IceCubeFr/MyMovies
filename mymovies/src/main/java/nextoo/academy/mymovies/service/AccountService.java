package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.controller.dto.in.AccountInDTO;
import nextoo.academy.mymovies.data.entities.AccountEntity;
import nextoo.academy.mymovies.data.entities.PreferencesEntity;
import nextoo.academy.mymovies.data.repositories.AccountRepository;
import nextoo.academy.mymovies.exceptions.UserAlreadyExistsException;
import nextoo.academy.mymovies.exceptions.UserNotAuthenticatedException;
import nextoo.academy.mymovies.model.Account;
import nextoo.academy.mymovies.model.KeyWord;
import nextoo.academy.mymovies.model.Person;
import nextoo.academy.mymovies.utils.AccountMapper;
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
        if(accountRepository.findByUsername(username).isPresent()) {
            throw new UserAlreadyExistsException("Account with this username already exists!");
        }
        return accountManagerService.createAccount(username, password);
    }

    public Account updateAccount(AccountInDTO account) {
        Account loggedAccount = getAccount();
        AccountEntity entity = accountRepository.findByUsername(loggedAccount.getUsername()).orElse(null);
        if(entity == null) {
            throw new UserNotAuthenticatedException("User not authenticated!");
        }
        if(entity.getPreferences() != null) {
            entity.getPreferences().setGenre(account.preferences().genre());
            entity.getPreferences().setPeople(account.preferences().persons().stream().mapToLong(Person::id).boxed().toList());
            entity.getPreferences().setKeyWords(account.preferences().keyWords().stream().mapToLong(KeyWord::id).boxed().toList());
            entity.getPreferences().setAdultOnly(account.preferences().adultOnly());
        } else {
            PreferencesEntity preferencesEntity = new PreferencesEntity();
            preferencesEntity.setGenre(account.preferences().genre());
            preferencesEntity.setPeople(account.preferences().persons().stream().mapToLong(Person::id).boxed().toList());
            preferencesEntity.setKeyWords(account.preferences().keyWords().stream().mapToLong(KeyWord::id).boxed().toList());
            preferencesEntity.setAdultOnly(account.preferences().adultOnly());
            entity.setPreferences(preferencesEntity);
        }
        accountRepository.save(entity);
        return AccountMapper.entityToModel(accountRepository.save(entity));
    }

    public static Account getAccount() {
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

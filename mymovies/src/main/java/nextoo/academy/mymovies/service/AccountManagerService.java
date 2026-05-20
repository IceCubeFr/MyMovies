package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.data.entities.AccountEntity;
import nextoo.academy.mymovies.data.repositories.AccountRepository;
import nextoo.academy.mymovies.exceptions.UserNotFoundException;
import nextoo.academy.mymovies.model.Account;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static nextoo.academy.mymovies.utils.PreferencesMapper.mapPreferences;

@Service
public class AccountManagerService implements UserDetailsService {
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    public AccountManagerService(AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.accountRepository = accountRepository;
    }

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String username) throws UserNotFoundException {
        Optional<AccountEntity> entity = accountRepository.findByUsername(username);
        if(entity.isEmpty()) {
            throw new UserNotFoundException("The user " + username + " was not found");
        }
        AccountEntity account = entity.get();
        return new Account(account.getId(), account.getUsername(), account.getPassword(), mapPreferences(account.getPreferences()), List.of(new SimpleGrantedAuthority("ROLE_USER")));
    }

    public Account createAccount(String username, String password) {
        AccountEntity accountEntity = new AccountEntity();
        accountEntity.setUsername(username);
        accountEntity.setPassword(passwordEncoder.encode(password));
        accountRepository.save(accountEntity);
        return new Account(accountEntity.getId(), accountEntity.getUsername(), accountEntity.getPassword(), null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
    }
}

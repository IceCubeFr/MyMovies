package nextoo.academy.mymovies.utils;

import nextoo.academy.mymovies.data.entities.AccountEntity;
import nextoo.academy.mymovies.model.Account;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;

public class AccountMapper {
    private AccountMapper() {}

    public static Account entityToModel(AccountEntity accountEntity) {
        return new Account(accountEntity.getId(),
                accountEntity.getUsername(),
                accountEntity.getPassword(),
                PreferencesMapper.mapPreferences(accountEntity.getPreferences()),
                List.of(new SimpleGrantedAuthority("ROLE_USER")));
    }
}

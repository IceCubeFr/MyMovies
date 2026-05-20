package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.data.entities.AccountEntity;
import nextoo.academy.mymovies.data.repositories.AccountRepository;
import nextoo.academy.mymovies.exceptions.UserNotFoundException;
import nextoo.academy.mymovies.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class AccountManagerServiceTest {
    @Mock
    private AccountRepository accountRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private AccountManagerService accountManagerService;

    @Test
    void shouldLoadExistingAccount() {
        // GIVEN
        AccountEntity entity = new AccountEntity(1L, "Marvel Studios", "US", null);
        Mockito.when(accountRepository.findByUsername(Mockito.anyString())).thenReturn(Optional.of(entity));
        // WHEN
        UserDetails result = accountManagerService.loadUserByUsername("Marvel Studios");
        // THEN
        UserDetails expected = new Account(1L, "Marvel Studios", "US", null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
        assertEquals(expected, result);
    }

    @Test
    void shouldNotLoadNonExistingAccount() {
        assertThrows(UserNotFoundException.class, () -> accountManagerService.loadUserByUsername("Marvel Studios"));
    }

    @Test
    void shouldCreateAccount() {
        // GIVEN
        Mockito.when(passwordEncoder.encode(Mockito.anyString())).thenReturn("password");
        // WHEN
        Account result = accountManagerService.createAccount("Marvel Studios", "US");
        // THEN
        Account expected = new Account(null, "Marvel Studios", "password", null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
        assertEquals(expected, result);
    }
}

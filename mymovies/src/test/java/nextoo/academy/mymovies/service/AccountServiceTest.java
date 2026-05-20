package nextoo.academy.mymovies.service;

import nextoo.academy.mymovies.data.entities.AccountEntity;
import nextoo.academy.mymovies.data.repositories.AccountRepository;
import nextoo.academy.mymovies.exceptions.UserAlreadyExistsException;
import nextoo.academy.mymovies.exceptions.UserNotAuthenticatedException;
import nextoo.academy.mymovies.model.Account;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {
    @Mock
    private AccountManagerService accountManagerService;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void shouldReturnAccountWhenConnected() {
        // GIVEN
        SecurityContext securityContext = Mockito.mock(SecurityContext.class);
        SecurityContextHolder.setContext(securityContext);
        Authentication authentication = Mockito.mock(Authentication.class);
        Mockito.when(securityContext.getAuthentication()).thenReturn(authentication);
        Mockito.when(authentication.isAuthenticated()).thenReturn(true);
        Account account = new Account(1L, "Marvel Studios", "US", null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
        Mockito.when(authentication.getPrincipal()).thenReturn(account);

        // WHEN
        Account result = AccountService.getAccount();

        // THEN
        Account expected = new Account(1L, "Marvel Studios", "US", null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfNotAuthenticated() {
        assertThrows(UserNotAuthenticatedException.class, AccountService::getAccount);
    }

    @Test
    void shouldReturnNewAccount() {
        // GIVEN
        Account account = new Account(1L, "Marvel Studios", "US", null, List.of(new  SimpleGrantedAuthority("ROLE_USER")));
        Mockito.when(accountManagerService.createAccount(Mockito.anyString(), Mockito.anyString())).thenReturn(account);
        Mockito.when(accountRepository.findByUsername(Mockito.anyString())).thenReturn(Optional.empty());

        // WHEN
        Account result = accountService.createAccount("Marvel Studios", "US");

        // THEN
        Account expected = new Account(1L, "Marvel Studios", "US", null, List.of(new SimpleGrantedAuthority("ROLE_USER")));
        assertEquals(expected, result);
    }

    @Test
    void shouldNotCreateAccountWithExistingUsername() {
        // GIVEN
        Mockito.when(accountRepository.findByUsername(Mockito.anyString())).thenReturn(Optional.of(new AccountEntity()));

        // WHEN
        assertThrows(UserAlreadyExistsException.class, () -> accountService.createAccount("Marvel Studios", "US"));
    }
}

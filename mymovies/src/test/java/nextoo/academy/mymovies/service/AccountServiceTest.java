package nextoo.academy.mymovies.service;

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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {
    @Mock
    private AccountManagerService accountManagerService;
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
        Account account = new Account(1L, "Marvel Studios", "US", List.of(new SimpleGrantedAuthority("ROLE_USER")));
        Mockito.when(authentication.getPrincipal()).thenReturn(account);

        // WHEN
        Account result = accountService.getAccount();

        // THEN
        Account expected = new Account(1L, "Marvel Studios", "US", List.of(new SimpleGrantedAuthority("ROLE_USER")));
        assertEquals(expected, result);
    }

    @Test
    void shouldThrowErrorIfNotAuthenticated() {
        assertThrows(UserNotAuthenticatedException.class, () -> accountService.getAccount());
    }

    @Test
    void shouldReturnNewAccount() {
        // GIVEN
        Account account = new Account(1L, "Marvel Studios", "US", List.of(new  SimpleGrantedAuthority("ROLE_USER")));
        Mockito.when(accountManagerService.createAccount(Mockito.anyString(), Mockito.anyString())).thenReturn(account);

        // WHEN
        Account result = accountService.createAccount("Marvel Studios", "US");

        // THEN
        Account expected = new Account(1L, "Marvel Studios", "US", List.of(new SimpleGrantedAuthority("ROLE_USER")));
        assertEquals(expected, result);
    }
}

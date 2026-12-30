package com.skillme.bankpulse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    @Mock
    AccountRepository accounts;

    @Mock
    TransactionRepository transactions;

    @InjectMocks
    AccountService service;

    private Account account(String balance) {
        return new Account("Thurein", "SAVINGS", new BigDecimal(balance));
    }

    private void stubSave() {
        when(accounts.save(any(Account.class))).thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    void depositIncreasesBalance() {
        when(accounts.findById(1L)).thenReturn(Optional.of(account("100")));
        stubSave();
        Account result = service.deposit(1L, new BigDecimal("50"));
        assertEquals(0, new BigDecimal("150").compareTo(result.getBalance()));
    }

    @Test
    void withdrawDecreasesBalance() {
        when(accounts.findById(1L)).thenReturn(Optional.of(account("200")));
        stubSave();
        Account result = service.withdraw(1L, new BigDecimal("50"));
        assertEquals(0, new BigDecimal("150").compareTo(result.getBalance()));
    }

    @Test
    void withdrawWithInsufficientFundsThrows() {
        when(accounts.findById(1L)).thenReturn(Optional.of(account("50")));
        assertThrows(IllegalArgumentException.class,
                () -> service.withdraw(1L, new BigDecimal("100")));
    }

    @Test
    void transferMovesMoneyBetweenAccounts() {
        Account from = account("500");
        Account to = new Account("Aye", "SAVINGS", new BigDecimal("200"));
        when(accounts.findById(1L)).thenReturn(Optional.of(from));
        when(accounts.findById(2L)).thenReturn(Optional.of(to));
        stubSave();
        service.transfer(1L, 2L, new BigDecimal("100"));
        assertEquals(0, new BigDecimal("400").compareTo(from.getBalance()));
        assertEquals(0, new BigDecimal("300").compareTo(to.getBalance()));
    }

    @Test
    void unknownIdThrowsAccountNotFound() {
        when(accounts.findById(99L)).thenReturn(Optional.empty());
        assertThrows(AccountNotFoundException.class, () -> service.get(99L));
    }
}

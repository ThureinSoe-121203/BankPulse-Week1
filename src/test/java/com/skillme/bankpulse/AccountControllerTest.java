package com.skillme.bankpulse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockBean
    AccountRepository accounts;

    @MockBean
    AccountService service;

    @Test
    void createValidAccountReturns201() throws Exception {
        when(accounts.save(any(Account.class))).thenAnswer(inv -> inv.getArgument(0));
        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ownerName\":\"Thurein\",\"accountType\":\"SAVINGS\",\"balance\":1000}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.ownerName").value("Thurein"))
                .andExpect(jsonPath("$.accountType").value("SAVINGS"));
    }

    @Test
    void createWithBlankOwnerNameReturns400WithFieldError() throws Exception {
        mockMvc.perform(post("/api/accounts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"ownerName\":\"\",\"accountType\":\"SAVINGS\",\"balance\":1000}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.ownerName").exists());
    }

    @Test
    void depositNegativeAmountReturns400WithFieldError() throws Exception {
        mockMvc.perform(post("/api/accounts/1/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"amount\":-5}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors.amount").exists());
    }

    @Test
    void getUnknownAccountReturns404() throws Exception {
        when(service.get(99L)).thenThrow(new AccountNotFoundException("Account not found: 99"));
        mockMvc.perform(get("/api/accounts/99"))
                .andExpect(status().isNotFound());
    }
}

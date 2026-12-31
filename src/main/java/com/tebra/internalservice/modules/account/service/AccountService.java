package com.tebra.internalservice.modules.account.service;

import com.tebra.internalservice.modules.account.dto.AccountCreateRequest;
import com.tebra.internalservice.modules.account.dto.AccountUpdateRequest;
import com.tebra.internalservice.modules.account.entity.Account;
import com.tebra.internalservice.modules.account.exception.AccountDuplicateException;
import com.tebra.internalservice.modules.account.exception.AccountNotFoundException;
import com.tebra.internalservice.modules.account.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public void create(AccountCreateRequest request) {
        Optional<Account> optional = accountRepository.findByUserDiscordId(request.getUserDiscordId());

        if (optional.isPresent()) {
            throw new AccountDuplicateException();
        }

        Account account = new Account();
        account.setUserDiscordId(request.getUserDiscordId());
        account.setNickname(request.getNickname());
        account.setCreateDate(LocalDateTime.now());
        account.setLastUpdate(LocalDateTime.now());
        accountRepository.save(account);
    }

    public void update(AccountUpdateRequest request) {
        Account account = accountRepository.findByUserDiscordId(request.getUserDiscordId()).orElseThrow(() -> new AccountNotFoundException(request.getUserDiscordId()));
        account.setNickname(request.getNickname());
        account.setLastUpdate(LocalDateTime.now());
        accountRepository.save(account);
    }

    public void delete(String userDiscordId) {
        Account account = accountRepository.findByUserDiscordId(userDiscordId).orElseThrow(() -> new AccountNotFoundException(userDiscordId));
        accountRepository.delete(account);
    }

    public Account getAccount(String userDiscordId) {
        return accountRepository.findByUserDiscordId(userDiscordId).orElseThrow(() -> new AccountNotFoundException(userDiscordId));
    }
}

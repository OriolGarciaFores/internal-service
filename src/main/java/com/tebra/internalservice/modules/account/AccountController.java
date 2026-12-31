package com.tebra.internalservice.modules.account;

import com.tebra.internalservice.modules.account.dto.AccountCreateRequest;
import com.tebra.internalservice.modules.account.dto.AccountUpdateRequest;
import com.tebra.internalservice.modules.account.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<Void> register(@RequestBody AccountCreateRequest request) {
        accountService.create(request);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody AccountUpdateRequest request) {
        accountService.update(request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String userDiscordId) {
        accountService.delete(userDiscordId);
        return ResponseEntity.noContent().build();
    }

}

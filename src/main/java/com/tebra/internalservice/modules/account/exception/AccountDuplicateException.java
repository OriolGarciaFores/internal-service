package com.tebra.internalservice.modules.account.exception;

public class AccountDuplicateException extends RuntimeException {
    public AccountDuplicateException() {
        super("Account already exists");
    }
}

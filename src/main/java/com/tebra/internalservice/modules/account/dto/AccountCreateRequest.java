package com.tebra.internalservice.modules.account.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountCreateRequest {
    private String userDiscordId;
    private String nickname;
}

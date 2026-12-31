package com.tebra.internalservice.modules.account.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AccountUpdateRequest {
    private String userDiscordId;
    private String nickname;
}

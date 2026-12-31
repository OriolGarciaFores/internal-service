package com.tebra.internalservice.modules.gif.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GifDeleteRequest {
    private String title;
    private String userDiscordId;
}

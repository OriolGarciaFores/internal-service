package com.tebra.internalservice.modules.gif.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GifCreateRequest {
    private String title;
    private String url;
    private String userDiscordId;
}

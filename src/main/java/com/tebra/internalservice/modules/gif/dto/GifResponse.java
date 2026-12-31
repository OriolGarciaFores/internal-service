package com.tebra.internalservice.modules.gif.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GifResponse {
    private Long id;
    private String url;
    private String title;
}

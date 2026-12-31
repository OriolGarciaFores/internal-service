package com.tebra.internalservice.modules.gif.exception;

public class GifNotFoundException extends RuntimeException {
    public GifNotFoundException(String title) {
        super("Gif " + title + " not found");
    }

    public GifNotFoundException(Long id) {
        super("Gif " + id + " not found");
    }
}

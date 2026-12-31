package com.tebra.internalservice.modules.gif.exception;

public class GifDuplicateException extends RuntimeException {
    public GifDuplicateException(String title) {
        super("Gif with title: " + title + " already exists");
    }
}

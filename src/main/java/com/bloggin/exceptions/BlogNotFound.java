package com.bloggin.exceptions;

public class BlogNotFound extends RuntimeException {
    public BlogNotFound(String message) {
        super(message);
    }
}

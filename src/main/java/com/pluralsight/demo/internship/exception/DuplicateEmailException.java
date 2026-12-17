package com.pluralsight.demo.internship.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email) {
        super("There is already an account associated with " + email);
    }
}

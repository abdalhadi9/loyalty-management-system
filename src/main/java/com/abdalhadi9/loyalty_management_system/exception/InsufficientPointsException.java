package com.abdalhadi9.loyalty_management_system.exception;

public class InsufficientPointsException extends RuntimeException{
    public InsufficientPointsException(String message) {
        super(message);
    }
}
